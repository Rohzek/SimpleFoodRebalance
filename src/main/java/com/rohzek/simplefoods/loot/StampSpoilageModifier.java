package com.rohzek.simplefoods.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import com.rohzek.simplefoods.spoilage.Spoilage;

/**
 * Stamps every spoilable stack a loot table produces, so mob drops, chest
 * loot, block drops and fishing all start aging at the moment they exist.
 * This replaces the original mod's LivingDrops/HarvestDrops/OpenChest event
 * pile, and it runs once per stack at creation instead of every tick.
 */
public class StampSpoilageModifier extends LootModifier {
    public static final MapCodec<StampSpoilageModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    IGlobalLootModifier.LOOT_CONDITIONS_CODEC.fieldOf("conditions")
                            .forGetter(modifier -> modifier.conditions)
            ).apply(instance, StampSpoilageModifier::new));

    public StampSpoilageModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        for (ItemStack stack : generatedLoot) {
            Spoilage.stamp(stack, context.getLevel());
        }
        return generatedLoot;
    }
}
