package com.rohzek.simplefoods;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class SFConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue FOOD_SPOILS;
    public static final ModConfigSpec.DoubleValue SPOIL_TIME_MULTIPLIER;
    public static final ModConfigSpec.BooleanValue LIMIT_FOOD_STACK_TO_ONE;
    public static final ModConfigSpec.BooleanValue SPOIL_EFFECTS;
    public static final ModConfigSpec.BooleanValue FRIDGE_PAUSES_SPOILAGE;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("Simple Foods Rebalanced").push("general");

        FOOD_SPOILS = builder
                .comment("Master switch. If false, no food ever spoils.")
                .define("foodSpoils", true);

        SPOIL_TIME_MULTIPLIER = builder
                .comment("Multiplies every shelf life. 1.0 = as designed (most meats last 1 in-game day), 2.0 = twice as long.")
                .defineInRange("spoilTimeMultiplier", 1.0, 0.05, 20.0);

        LIMIT_FOOD_STACK_TO_ONE = builder
                .comment("Like the original mod: once a spoilable food starts aging it no longer stacks, so every piece ages on its own.")
                .define("limitFoodStackToOne", true);

        SPOIL_EFFECTS = builder
                .comment("Apply eating effects: stale/moldy food can sicken you, raw meat is risky, fresh cooked food gives a small regeneration bonus.")
                .define("spoilEffects", true);

        FRIDGE_PAUSES_SPOILAGE = builder
                .comment("Soft compat: food stored in a Cooking for Blockheads fridge does not age. No effect (and no requirement) when that mod is not installed.")
                .define("fridgePausesSpoilage", true);

        builder.pop();
        SPEC = builder.build();
    }

    private SFConfig() {
    }
}
