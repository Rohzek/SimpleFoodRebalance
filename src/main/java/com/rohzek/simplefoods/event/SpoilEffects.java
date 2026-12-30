package com.rohzek.simplefoods.event;

import com.rohzek.simplefoods.SFConfig;
import com.rohzek.simplefoods.spoilage.Spoilage;
import com.rohzek.simplefoods.spoilage.SpoilageData;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * Eating consequences. The original applied amplifier-10 effects for up to
 * 45 seconds, which was less "difficulty" and more "deleting the player";
 * these probabilities and durations are the same ideas at sane strengths.
 */
public final class SpoilEffects {
    private SpoilEffects() {
    }

    public static void onEaten(Player player, ItemStack stack) {
        onEatenAt(player, stack, player.level().getGameTime());
    }

    public static void onEatenAt(Player player, ItemStack stack, long now) {
        if (!SFConfig.SPOIL_EFFECTS.get()) {
            return;
        }
        SpoilageData.Info info = SpoilageData.info(stack.getItem());
        if (info == null) {
            return;
        }
        Spoilage.Condition condition = Spoilage.condition(stack, now);
        var random = player.getRandom();

        switch (condition) {
            case FRESH -> {
                if (info.cooked() && !info.safeRaw()) {
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 0));
                } else if (!info.cooked() && !info.safeRaw() && random.nextFloat() < 0.30f) {
                    player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0));
                }
            }
            case STALE -> {
                if (info.safeRaw()) {
                    return;
                }
                if (random.nextFloat() < (info.cooked() ? 0.25f : 0.50f)) {
                    player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 300, 0));
                }
                if (!info.cooked() && random.nextFloat() < 0.25f) {
                    player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                }
            }
            case MOLDY -> {
                player.addEffect(new MobEffectInstance(MobEffects.HUNGER, 600, 0));
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
                if (random.nextFloat() < 0.25f) {
                    player.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0));
                }
            }
            case NONE -> {
            }
        }
    }
}
