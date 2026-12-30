package com.rohzek.simplefoods.spoilage;

import com.rohzek.simplefoods.SFConfig;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * All spoilage math lives here, and it is all derived from one stored
 * timestamp. Unlike the original mod, nothing runs per tick and nothing is
 * ever rewritten on a timer: a stack's condition is computed on demand from
 * {@code now - start}, which is what makes this version cheap.
 */
public final class Spoilage {
    public enum Condition {
        /** Not spoilable, preserved, disabled, or not yet stamped. */
        NONE,
        FRESH,
        STALE,
        MOLDY
    }

    private Spoilage() {
    }

    public static boolean enabled() {
        return SFConfig.FOOD_SPOILS.get();
    }

    /** Effective shelf life in ticks, after the config multiplier. */
    public static long shelfLife(ItemStack stack) {
        SpoilageData.Info info = SpoilageData.info(stack.getItem());
        if (info == null) {
            return 0L;
        }
        return Math.max(1L, Math.round(info.shelfLifeTicks() * SFConfig.SPOIL_TIME_MULTIPLIER.get()));
    }

    /**
     * Records the moment this stack started aging. No-ops for non-spoilable
     * or already-stamped stacks, so callers can offer every stack they see.
     * Server-side only; clients render whatever the server stamped.
     */
    public static void stamp(ItemStack stack, Level level) {
        if (level.isClientSide || !enabled()) {
            return;
        }
        if (!SpoilageData.isSpoilable(stack.getItem())) {
            return;
        }
        SpoilageState existing = stack.get(ModComponents.SPOILAGE);
        if (existing != null && existing.startTime() >= 0) {
            return;
        }
        stack.set(ModComponents.SPOILAGE, new SpoilageState(level.getGameTime()));
        if (SFConfig.LIMIT_FOOD_STACK_TO_ONE.get()) {
            stack.set(DataComponents.MAX_STACK_SIZE, 1);
        }
    }

    /**
     * Pauses aging for {@code deltaTicks}: pushes the start time forward so
     * the elapsed interval never counts against the shelf life. Used for
     * refrigerated storage. Unstamped spoilable food is stamped instead, so
     * its age starts when it leaves the fridge. No-ops for non-spoilable,
     * unstamped-marker, or client-side stacks.
     */
    public static void refrigerate(ItemStack stack, Level level, long deltaTicks) {
        if (level.isClientSide || deltaTicks <= 0 || !enabled()
                || !SpoilageData.isSpoilable(stack.getItem())) {
            return;
        }
        if (stack.get(ModComponents.SPOILAGE) == null) {
            stamp(stack, level);
            return;
        }
        refrigerateAt(stack, level.getGameTime(), deltaTicks);
    }

    /** Time-injected form of {@link #refrigerate}, for tests. */
    public static void refrigerateAt(ItemStack stack, long now, long deltaTicks) {
        if (deltaTicks <= 0 || !enabled() || !SpoilageData.isSpoilable(stack.getItem())) {
            return;
        }
        SpoilageState state = stack.get(ModComponents.SPOILAGE);
        if (state == null || state.startTime() < 0) {
            return;
        }
        long shifted = Math.min(now, state.startTime() + deltaTicks);
        if (shifted != state.startTime()) {
            stack.set(ModComponents.SPOILAGE, new SpoilageState(shifted));
        }
    }

    public static Condition condition(ItemStack stack, long now) {
        if (!enabled() || !SpoilageData.isSpoilable(stack.getItem())) {
            return Condition.NONE;
        }
        SpoilageState state = stack.get(ModComponents.SPOILAGE);
        if (state == null || state.startTime() < 0) {
            return Condition.FRESH;
        }
        long age = now - state.startTime();
        long shelf = shelfLife(stack);
        if (age >= shelf) {
            return Condition.MOLDY;
        }
        if (age >= shelf / 2) {
            return Condition.STALE;
        }
        return Condition.FRESH;
    }

    /** Ticks until the stack turns moldy; negative if it already is. */
    public static long ticksRemaining(ItemStack stack, long now) {
        SpoilageState state = stack.get(ModComponents.SPOILAGE);
        if (state == null || state.startTime() < 0) {
            return shelfLife(stack);
        }
        return state.startTime() + shelfLife(stack) - now;
    }

    /** Item-model predicate value: 0 fresh, 0.5 stale, 1 moldy. */
    public static float predicateValue(ItemStack stack, long now) {
        return switch (condition(stack, now)) {
            case STALE -> 0.5f;
            case MOLDY -> 1.0f;
            default -> 0.0f;
        };
    }
}
