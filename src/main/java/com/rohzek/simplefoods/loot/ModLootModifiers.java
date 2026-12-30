package com.rohzek.simplefoods.loot;

import com.mojang.serialization.MapCodec;
import com.rohzek.simplefoods.SimpleFoods;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class ModLootModifiers {
    private static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, SimpleFoods.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<StampSpoilageModifier>> STAMP =
            SERIALIZERS.register("stamp_spoilage", () -> StampSpoilageModifier.CODEC);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<BonusDropsModifier>> BONUS_DROPS =
            SERIALIZERS.register("bonus_drops", () -> BonusDropsModifier.CODEC);

    private ModLootModifiers() {
    }

    public static void register(IEventBus modBus) {
        SERIALIZERS.register(modBus);
    }
}
