package com.rohzek.simplefoods.compat;

import com.rohzek.simplefoods.SFConfig;
import com.rohzek.simplefoods.spoilage.ModComponents;
import com.rohzek.simplefoods.spoilage.Spoilage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.items.IItemHandler;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Soft compat with Cooking for Blockheads: food inside its fridge does not
 * age. The other mod is never imported or required; its fridge block entity
 * is recognised by class/block id and read through the standard NeoForge
 * item-handler capability it registers (with a reflective
 * {@code getContainer()} fallback for other Balm versions).
 *
 * <p>Tracking mirrors the player-inventory sweep in CommonEvents: fridge
 * positions are learned on chunk load, placement, break, and right-click,
 * and about once a second each tracked fridge has every spoilable stack's
 * start time pushed forward by the time elapsed since the last sweep.
 * Nothing runs per tick and nothing at all runs when the mod is absent or
 * the config toggle is off. Stacks are de-duplicated by identity within a
 * sweep so a stacked double fridge (whose halves may expose a combined
 * inventory) never shifts a stack twice.
 */
public final class FridgeCompat {
    public static final String CFB_MOD_ID = "cookingforblockheads";
    private static final String FRIDGE_BLOCK_ENTITY_CLASS =
            "net.blay09.mods.cookingforblockheads.block.entity.FridgeBlockEntity";
    private static final long SWEEP_INTERVAL_TICKS = 20L;

    /** level -> fridge position -> game time of the last shift for it. */
    private static final Map<Level, Map<BlockPos, Long>> TRACKED = new HashMap<>();

    private FridgeCompat() {
    }

    public static boolean active() {
        return SFConfig.FRIDGE_PAUSES_SPOILAGE.get()
                && ModList.get().isLoaded(CFB_MOD_ID);
    }

    static boolean isFridge(BlockEntity blockEntity) {
        if (blockEntity.getClass().getName().equals(FRIDGE_BLOCK_ENTITY_CLASS)) {
            return true;
        }
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(blockEntity.getBlockState().getBlock());
        return id.getNamespace().equals(CFB_MOD_ID) && id.getPath().contains("fridge")
                && blockEntity.getClass().getName().startsWith("net.blay09.mods.cookingforblockheads.");
    }

    /** Starts pausing food in the fridge at {@code pos}, if there is one. */
    public static void track(ServerLevel level, BlockPos pos) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity != null && isFridge(blockEntity)) {
            TRACKED.computeIfAbsent(level, k -> new HashMap<>())
                    .putIfAbsent(pos.immutable(), level.getGameTime());
        }
    }

    private static void untrack(LevelAccessor level, BlockPos pos) {
        Map<BlockPos, Long> fridges = TRACKED.get(level);
        if (fridges != null) {
            fridges.remove(pos);
        }
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (!active() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        for (BlockPos pos : event.getChunk().getBlockEntitiesPos()) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity != null && isFridge(blockEntity)) {
                track(level, pos);
            }
        }
    }

    @SubscribeEvent
    public static void onChunkUnload(ChunkEvent.Unload event) {
        Map<BlockPos, Long> fridges = TRACKED.get(event.getLevel());
        if (fridges == null) {
            return;
        }
        // Only this chunk's fridges are forgotten; they are re-learned (with
        // a fresh clock) if the chunk reloads, so time spent unloaded is
        // never retroactively paused.
        var chunkPos = event.getChunk().getPos();
        fridges.keySet().removeIf(pos ->
                (pos.getX() >> 4) == chunkPos.x && (pos.getZ() >> 4) == chunkPos.z);
    }

    @SubscribeEvent
    public static void onBlockPlaced(BlockEvent.EntityPlaceEvent event) {
        if (active() && event.getLevel() instanceof ServerLevel level) {
            track(level, event.getPos());
        }
    }

    @SubscribeEvent
    public static void onBlockBroken(BlockEvent.BreakEvent event) {
        untrack(event.getLevel(), event.getPos());
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (active() && event.getLevel() instanceof ServerLevel level) {
            track(level, event.getPos());
        }
    }

    @SubscribeEvent
    public static void onLevelUnload(LevelEvent.Unload event) {
        TRACKED.remove(event.getLevel());
    }

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!active() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (level.getGameTime() % SWEEP_INTERVAL_TICKS != 0) {
            return;
        }
        Map<BlockPos, Long> fridges = TRACKED.get(level);
        if (fridges == null || fridges.isEmpty()) {
            return;
        }
        long now = level.getGameTime();
        Set<ItemStack> shiftedThisSweep = Collections.newSetFromMap(new IdentityHashMap<>());
        Iterator<Map.Entry<BlockPos, Long>> it = fridges.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<BlockPos, Long> entry = it.next();
            BlockPos pos = entry.getKey();
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity == null || !isFridge(blockEntity) || blockEntity.isRemoved()) {
                it.remove();
                continue;
            }
            long delta = now - entry.getValue();
            entry.setValue(now);
            if (delta <= 0) {
                continue;
            }
            if (refrigerateContents(level, blockEntity, delta, shiftedThisSweep)) {
                blockEntity.setChanged();
            }
        }
    }

    private static boolean refrigerateContents(ServerLevel level, BlockEntity blockEntity,
                                               long delta, Set<ItemStack> shiftedThisSweep) {
        boolean changed = false;
        IItemHandler handler = level.getCapability(Capabilities.ItemHandler.BLOCK,
                blockEntity.getBlockPos(), null);
        if (handler != null) {
            for (int i = 0; i < handler.getSlots(); i++) {
                changed |= refrigerateStack(level, handler.getStackInSlot(i), delta, shiftedThisSweep);
            }
            return changed;
        }
        Container container = containerByReflection(blockEntity);
        if (container != null) {
            for (int i = 0; i < container.getContainerSize(); i++) {
                changed |= refrigerateStack(level, container.getItem(i), delta, shiftedThisSweep);
            }
        }
        return changed;
    }

    private static boolean refrigerateStack(ServerLevel level, ItemStack stack,
                                            long delta, Set<ItemStack> shiftedThisSweep) {
        if (stack == null || stack.isEmpty() || !shiftedThisSweep.add(stack)) {
            return false;
        }
        var before = stack.get(ModComponents.SPOILAGE);
        Spoilage.refrigerate(stack, level, delta);
        var after = stack.get(ModComponents.SPOILAGE);
        return !Objects.equals(before, after);
    }

    /** Balm's container accessor, used only if the item-handler capability is absent. */
    private static Container containerByReflection(BlockEntity blockEntity) {
        try {
            Method method = blockEntity.getClass().getMethod("getContainer");
            Object result = method.invoke(blockEntity);
            return result instanceof Container container ? container : null;
        } catch (ReflectiveOperationException | RuntimeException e) {
            return null;
        }
    }
}
