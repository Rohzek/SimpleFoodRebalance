package com.rohzek.simplefoods.gametest;

import com.mojang.authlib.GameProfile;
import com.rohzek.simplefoods.SimpleFoods;
import com.rohzek.simplefoods.compat.FridgeCompat;
import com.rohzek.simplefoods.content.ModItems;
import com.rohzek.simplefoods.event.SpoilEffects;
import com.rohzek.simplefoods.spoilage.ModComponents;
import com.rohzek.simplefoods.spoilage.Spoilage;
import com.rohzek.simplefoods.spoilage.SpoilageData;
import com.rohzek.simplefoods.spoilage.SpoilageState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.UUID;

@GameTestHolder(SimpleFoods.MOD_ID)
@PrefixGameTestTemplate(false)
public class SpoilageGameTests {

    @GameTest(template = "empty", timeoutTicks = 100)
    public static void stampStartsAgingAndConditionProgresses(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        long now = level.getGameTime();
        ItemStack stack = new ItemStack(Items.BEEF);

        helper.assertTrue(!stack.has(ModComponents.SPOILAGE), "new stack must be unstamped");
        Spoilage.stamp(stack, level);
        helper.assertTrue(stack.has(ModComponents.SPOILAGE), "stamp must attach the component");

        long shelf = Spoilage.shelfLife(stack);
        helper.assertTrue(shelf > 0, "beef must have a shelf life");
        helper.assertTrue(Spoilage.condition(stack, now) == Spoilage.Condition.FRESH,
                "freshly stamped beef must be FRESH");
        helper.assertTrue(Spoilage.condition(stack, now + shelf / 2) == Spoilage.Condition.STALE,
                "beef at half its shelf life must be STALE");
        helper.assertTrue(Spoilage.condition(stack, now + shelf) == Spoilage.Condition.MOLDY,
                "beef at its shelf life must be MOLDY");
        helper.succeed();
    }

    @GameTest(template = "empty", timeoutTicks = 100)
    public static void preservedFoodNeverSpoils(GameTestHelper helper) {
        ItemStack salted = new ItemStack(ModItems.SALTED_BEEF.get());
        helper.assertTrue(!SpoilageData.isSpoilable(salted.getItem()),
                "salted beef must not be in the spoilage table");
        Spoilage.stamp(salted, helper.getLevel());
        helper.assertTrue(!salted.has(ModComponents.SPOILAGE),
                "stamping preserved food must be a no-op");
        helper.assertTrue(Spoilage.condition(salted, helper.getLevel().getGameTime() + 10_000_000L)
                        == Spoilage.Condition.NONE,
                "salted beef must never gain a spoil condition");
        helper.succeed();
    }

    @GameTest(template = "empty", timeoutTicks = 200)
    public static void droppedFoodGetsStamped(GameTestHelper helper) {
        helper.spawnItem(Items.BEEF, 2.0f, 3.0f, 2.0f);
        BlockPos center = helper.absolutePos(new BlockPos(2, 2, 2));
        helper.succeedWhen(() -> {
            var found = helper.getLevel().getEntitiesOfClass(ItemEntity.class,
                    new AABB(center).inflate(4.0));
            helper.assertTrue(!found.isEmpty(), "dropped beef entity missing");
            helper.assertTrue(found.get(0).getItem().has(ModComponents.SPOILAGE),
                    "dropped beef must be stamped by the join-level hook");
        });
    }

    @GameTest(template = "empty", timeoutTicks = 200)
    public static void mobKillsDropStampedFood(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        var cow = helper.spawn(net.minecraft.world.entity.EntityType.COW, new BlockPos(1, 3, 1));
        var enderman = helper.spawn(net.minecraft.world.entity.EntityType.ENDERMAN, new BlockPos(3, 3, 3));
        cow.hurt(level.damageSources().generic(), 1000.0f);
        enderman.hurt(level.damageSources().generic(), 1000.0f);
        BlockPos center = helper.absolutePos(new BlockPos(2, 2, 2));
        helper.succeedWhen(() -> {
            var drops = level.getEntitiesOfClass(ItemEntity.class, new AABB(center).inflate(5.0));
            boolean stampedBeef = drops.stream().anyMatch(e ->
                    e.getItem().is(Items.BEEF) && e.getItem().has(ModComponents.SPOILAGE));
            boolean stampedAndr = drops.stream().anyMatch(e ->
                    e.getItem().is(ModItems.ANDR_MEAT.get()) && e.getItem().has(ModComponents.SPOILAGE));
            helper.assertTrue(stampedBeef, "cow must drop stamped (aging) beef");
            helper.assertTrue(stampedAndr, "enderman must drop stamped andr meat via the loot modifier");
        });
    }

    @GameTest(template = "empty", timeoutTicks = 100)
    public static void refrigerationPausesAging(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        long shelf = Spoilage.shelfLife(new ItemStack(Items.BEEF));

        // Entered the fridge 100 ticks ago, just short of going stale.
        // Synthetic times keep the start stamp positive in a fresh test world.
        long enteredFridgeAt = 100_000L;
        long now = enteredFridgeAt + 100;
        ItemStack stack = new ItemStack(Items.BEEF);
        stack.set(ModComponents.SPOILAGE,
                new SpoilageState(enteredFridgeAt - (shelf / 2 - 10)));
        helper.assertTrue(Spoilage.condition(stack, now) == Spoilage.Condition.STALE,
                "beef left out for that long must be stale");
        Spoilage.refrigerateAt(stack, now, 100);
        helper.assertTrue(Spoilage.condition(stack, now) == Spoilage.Condition.FRESH,
                "100 refrigerated ticks must not count against the shelf life");

        ItemStack unstamped = new ItemStack(Items.BEEF);
        Spoilage.refrigerate(unstamped, level, 100);
        helper.assertTrue(unstamped.has(ModComponents.SPOILAGE),
                "refrigerating unstamped food must stamp it so it ages from removal");
        helper.succeed();
    }

    @GameTest(template = "empty", timeoutTicks = 400)
    public static void blockheadsFridgePausesSpoilage(GameTestHelper helper) {
        if (!ModList.get().isLoaded(FridgeCompat.CFB_MOD_ID)) {
            // Soft compat is inactive without the other mod; the real-fridge
            // path is exercised when its jar is present in the run.
            helper.succeed();
            return;
        }
        ServerLevel level = helper.getLevel();
        var fridgeBlock = BuiltInRegistries.BLOCK.get(
                ResourceLocation.fromNamespaceAndPath(FridgeCompat.CFB_MOD_ID, "white_fridge"));
        helper.assertTrue(fridgeBlock != net.minecraft.world.level.block.Blocks.AIR,
                "cookingforblockheads:white_fridge must be registered");
        BlockPos relPos = new BlockPos(1, 2, 1);
        helper.setBlock(relPos, fridgeBlock);
        BlockPos absPos = helper.absolutePos(relPos);
        FridgeCompat.track(level, absPos);

        var handler = level.getCapability(Capabilities.ItemHandler.BLOCK, absPos, null);
        helper.assertTrue(handler != null, "fridge must expose an item handler");

        ItemStack stack = new ItemStack(Items.BEEF);
        Spoilage.stamp(stack, level);
        long stampedAt = stack.get(ModComponents.SPOILAGE).startTime();
        ItemStack remainder = handler.insertItem(0, stack, false);
        helper.assertTrue(remainder.isEmpty(), "fridge must accept the beef");
        long insertedAt = level.getGameTime();

        helper.succeedWhen(() -> {
            helper.assertTrue(level.getGameTime() - insertedAt > 200,
                    "waiting for refrigerated time to accumulate");
            ItemStack stored = handler.getStackInSlot(0);
            helper.assertTrue(!stored.isEmpty(), "beef must still be in the fridge");
            long start = stored.get(ModComponents.SPOILAGE).startTime();
            helper.assertTrue(start >= stampedAt + 150,
                    "fridge must keep pushing the start time forward, start=" + start);
            helper.assertTrue(level.getGameTime() - start < 100,
                    "fridge-stored beef must stay effectively just-stamped, age="
                            + (level.getGameTime() - start));
            helper.assertTrue(Spoilage.condition(stored, level.getGameTime())
                            == Spoilage.Condition.FRESH,
                    "fridge-stored beef must stay fresh");
        });
    }

    @GameTest(template = "empty", timeoutTicks = 100)
    public static void eatingMoldyFoodSickens(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        FakePlayer player = FakePlayerFactory.get(level,
                new GameProfile(UUID.randomUUID(), "spoilage_test"));
        ItemStack stack = new ItemStack(Items.BEEF);
        long shelf = SpoilageData.info(Items.BEEF).shelfLifeTicks();
        long now = level.getGameTime();
        stack.set(ModComponents.SPOILAGE, new SpoilageState(now));
        helper.assertTrue(Spoilage.condition(stack, now + shelf + 1)
                        == Spoilage.Condition.MOLDY, "stack must read as moldy");

        SpoilEffects.onEatenAt(player, stack, now + shelf + 1);
        helper.assertTrue(player.hasEffect(MobEffects.HUNGER),
                "moldy food must apply hunger");
        helper.assertTrue(player.hasEffect(MobEffects.CONFUSION),
                "moldy food must apply nausea");
        helper.succeed();
    }

    @GameTest(template = "empty", timeoutTicks = 100)
    public static void eatingFreshCookedFoodRewards(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        FakePlayer player = FakePlayerFactory.get(level,
                new GameProfile(UUID.randomUUID(), "spoilage_test_fresh"));
        ItemStack stack = new ItemStack(Items.COOKED_BEEF);
        Spoilage.stamp(stack, level);
        SpoilEffects.onEaten(player, stack);
        helper.assertTrue(player.hasEffect(MobEffects.REGENERATION),
                "fresh cooked food must grant the regeneration bonus");
        helper.assertTrue(!player.hasEffect(MobEffects.HUNGER),
                "fresh cooked food must not sicken");
        helper.succeed();
    }
}
