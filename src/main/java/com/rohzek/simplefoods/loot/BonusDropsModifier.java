package com.rohzek.simplefoods.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.rohzek.simplefoods.content.ModItems;
import com.rohzek.simplefoods.spoilage.Spoilage;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredItem;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

import java.util.Map;

/**
 * Adds this mod's meats alongside vanilla drops (the original cleared the
 * whole drop list; nothing here removes anything, so other mods' loot and
 * looting enchants keep working). Extra-piece chances mirror the old tables.
 */
public class BonusDropsModifier extends LootModifier {
    public static final MapCodec<BonusDropsModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    IGlobalLootModifier.LOOT_CONDITIONS_CODEC.fieldOf("conditions")
                            .forGetter(modifier -> modifier.conditions)
            ).apply(instance, BonusDropsModifier::new));

    private record Drop(DeferredItem<Item> raw, DeferredItem<Item> cooked, float[] extraChances) {
    }

    private static final Map<EntityType<?>, Drop> DROPS = Map.of(
            EntityType.ENDERMAN, new Drop(ModItems.ANDR_MEAT, ModItems.COOKED_ANDR_MEAT, new float[]{0.2f, 0.1f}),
            EntityType.SQUID, new Drop(ModItems.CALAMARI, ModItems.COOKED_CALAMARI, new float[]{0.9f, 0.7f, 0.5f, 0.2f, 0.1f}),
            EntityType.GLOW_SQUID, new Drop(ModItems.CALAMARI, ModItems.COOKED_CALAMARI, new float[]{0.9f, 0.7f, 0.5f, 0.2f, 0.1f}),
            EntityType.HORSE, new Drop(ModItems.HORSE_BEEF, ModItems.COOKED_HORSE_BEEF, new float[]{0.4f, 0.2f, 0.1f}),
            EntityType.DONKEY, new Drop(ModItems.HORSE_BEEF, ModItems.COOKED_HORSE_BEEF, new float[]{0.4f, 0.2f, 0.1f}),
            EntityType.MULE, new Drop(ModItems.HORSE_BEEF, ModItems.COOKED_HORSE_BEEF, new float[]{0.4f, 0.2f, 0.1f}),
            EntityType.VILLAGER, new Drop(ModItems.LONG_PORK, ModItems.COOKED_LONG_PORK, new float[]{0.9f, 0.7f, 0.5f, 0.2f, 0.1f}),
            EntityType.WANDERING_TRADER, new Drop(ModItems.LONG_PORK, ModItems.COOKED_LONG_PORK, new float[]{0.9f, 0.7f, 0.5f, 0.2f, 0.1f})
    );

    public BonusDropsModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        if (entity == null) {
            return generatedLoot;
        }
        Drop drop = DROPS.get(entity.getType());
        if (drop == null) {
            return generatedLoot;
        }
        RandomSource random = context.getRandom();
        int count = 1;
        for (float chance : drop.extraChances()) {
            if (random.nextFloat() < chance) {
                count++;
            }
        }
        ItemStack stack = new ItemStack(entity.isOnFire() ? drop.cooked().get() : drop.raw().get(), count);
        Spoilage.stamp(stack, context.getLevel());
        generatedLoot.add(stack);
        return generatedLoot;
    }
}
