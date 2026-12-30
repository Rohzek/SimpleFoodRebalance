package com.rohzek.simplefoods.event;

import com.rohzek.simplefoods.spoilage.Spoilage;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Stamping hooks. Spoilage state is derived from a timestamp, so the only
 * work ever done is writing that timestamp once, when a stack first appears:
 * crafted, smelted, picked up, dropped into the world, or found during a
 * slow inventory sweep (about once a minute per player) that covers /give,
 * trades and other paths with no event of their own. No per-tick handlers.
 */
public final class CommonEvents {
    private CommonEvents() {
    }

    @SubscribeEvent
    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        Spoilage.stamp(event.getCrafting(), event.getEntity().level());
    }

    @SubscribeEvent
    public static void onItemSmelted(PlayerEvent.ItemSmeltedEvent event) {
        Spoilage.stamp(event.getSmelting(), event.getEntity().level());
    }

    @SubscribeEvent
    public static void onItemPickup(ItemEntityPickupEvent.Post event) {
        Spoilage.stamp(event.getItemEntity().getItem(), event.getPlayer().level());
    }

    @SubscribeEvent
    public static void onItemEntityJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) {
            return;
        }
        if (event.getEntity() instanceof ItemEntity itemEntity) {
            Spoilage.stamp(itemEntity.getItem(), event.getLevel());
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        // Staggered, roughly once a minute per player; stamp() no-ops on
        // anything already aging, so this is a cheap catch-all.
        if ((player.tickCount + player.getId()) % 1200 != 0) {
            return;
        }
        var inventory = player.getInventory();
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            Spoilage.stamp(inventory.getItem(i), player.level());
        }
    }

    @SubscribeEvent
    public static void onEatFinish(LivingEntityUseItemEvent.Finish event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        if (event.getEntity() instanceof Player player) {
            SpoilEffects.onEaten(player, event.getItem());
        }
    }
}
