package com.rohzek.simplefoods.spoilage;

import com.rohzek.simplefoods.content.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * The shelf-life table. Values come from the original 1.11 mod's food
 * registrations (1 day = 24000 ticks), extended to foods vanilla added since.
 */
public final class SpoilageData {
    public static final long DAY = 24000L;

    /** shelfLife in ticks; cooked = safe when fresh; safeRaw = never sickens, even raw/stale-ish. */
    public record Info(long shelfLifeTicks, boolean cooked, boolean safeRaw) {
    }

    private static final Map<Item, Info> TABLE = new HashMap<>();
    private static boolean built;

    private SpoilageData() {
    }

    public static synchronized void init() {
        if (built) {
            return;
        }
        built = true;

        // --- Vanilla foods (tagged in place; no replacement items) ---
        vanilla(Items.APPLE, days(7), false, true);
        vanilla(Items.BEEF, days(1), false, false);
        vanilla(Items.COOKED_BEEF, days(1), true, false);
        vanilla(Items.BREAD, days(7), true, true);
        vanilla(Items.CHICKEN, days(1), false, false);
        vanilla(Items.COOKED_CHICKEN, days(1), true, false);
        vanilla(Items.TROPICAL_FISH, days(1), false, false);
        vanilla(Items.COOKIE, days(7), true, true);
        vanilla(Items.COD, days(1), false, false);
        vanilla(Items.COOKED_COD, days(1), true, false);
        vanilla(Items.MELON_SLICE, days(1), false, true);
        vanilla(Items.MUTTON, days(1), false, false);
        vanilla(Items.COOKED_MUTTON, days(1), true, false);
        vanilla(Items.PORKCHOP, days(1), false, false);
        vanilla(Items.COOKED_PORKCHOP, days(1), true, false);
        vanilla(Items.BAKED_POTATO, days(2), true, false);
        vanilla(Items.PUMPKIN_PIE, days(4), true, true);
        vanilla(Items.RABBIT, days(1), false, false);
        vanilla(Items.COOKED_RABBIT, days(1), true, false);
        vanilla(Items.SALMON, days(1), false, false);
        vanilla(Items.COOKED_SALMON, days(1), true, false);
        vanilla(Items.BEETROOT, days(6), false, true);
        vanilla(Items.CARROT, days(6), false, true);
        vanilla(Items.POTATO, days(6), false, true);
        vanilla(Items.POISONOUS_POTATO, days(6), false, true);
        vanilla(Items.BEETROOT_SOUP, days(4), true, false);
        vanilla(Items.MUSHROOM_STEW, days(4), true, false);
        vanilla(Items.RABBIT_STEW, days(4), true, false);
        vanilla(Items.SUSPICIOUS_STEW, days(4), true, false);
        vanilla(Items.CHORUS_FRUIT, days(7), false, true);
        vanilla(Items.PUFFERFISH, days(1), false, false);
        vanilla(Items.SWEET_BERRIES, days(3), false, true);
        vanilla(Items.GLOW_BERRIES, days(3), false, true);

        // --- This mod's spoilable foods ---
        custom(ModItems.ANDR_MEAT.get(), days(1), false, false);
        custom(ModItems.COOKED_ANDR_MEAT.get(), days(1), true, false);
        custom(ModItems.CALAMARI.get(), days(1), false, false);
        custom(ModItems.COOKED_CALAMARI.get(), days(1), true, false);
        custom(ModItems.HORSE_BEEF.get(), days(1), false, false);
        custom(ModItems.COOKED_HORSE_BEEF.get(), days(1), true, false);
        custom(ModItems.LONG_PORK.get(), days(1), false, false);
        custom(ModItems.COOKED_LONG_PORK.get(), days(1), true, false);
        custom(ModItems.STEAMED_CARROT.get(), days(1), true, false);
        custom(ModItems.POACHED_EGG.get(), days(1), true, false);
        custom(ModItems.GRILLED_BROWN_MUSHROOM.get(), days(7), true, false);
        custom(ModItems.GRILLED_RED_MUSHROOM.get(), days(7), true, false);
        custom(ModItems.COOKED_RICE.get(), days(1), true, true);
        custom(ModItems.SUSHI.get(), days(1), false, true);
        custom(ModItems.SUSHI_TROPICAL_FISH.get(), days(1), false, true);
        custom(ModItems.SUSHI_PUFFERFISH.get(), days(1), false, true);
        custom(ModItems.SUSHI_SALMON.get(), days(1), false, true);
        custom(ModItems.BEEF_STEW.get(), days(4), true, false);
        custom(ModItems.CHICKEN_DUMPLINGS.get(), days(4), true, false);
        custom(ModItems.PUMPKIN_PUREE.get(), days(1), false, true);
    }

    private static long days(int d) {
        return DAY * d;
    }

    private static void vanilla(Item item, long shelfLife, boolean cooked, boolean safeRaw) {
        TABLE.put(item, new Info(shelfLife, cooked, safeRaw));
    }

    private static void custom(Item item, long shelfLife, boolean cooked, boolean safeRaw) {
        TABLE.put(item, new Info(shelfLife, cooked, safeRaw));
    }

    public static Info info(Item item) {
        return TABLE.get(item);
    }

    public static boolean isSpoilable(Item item) {
        return TABLE.containsKey(item);
    }

    public static Set<Item> spoilableItems() {
        return Collections.unmodifiableSet(TABLE.keySet());
    }

    /** Kept tiny so the preserved check stays allocation-free. */
    public static boolean preservedItem(Item item) {
        if (item == Items.DRIED_KELP || item == Items.HONEY_BOTTLE
                || item == Items.GOLDEN_APPLE || item == Items.ENCHANTED_GOLDEN_APPLE) {
            return true;
        }
        return ModItems.isSalted(item);
    }
}
