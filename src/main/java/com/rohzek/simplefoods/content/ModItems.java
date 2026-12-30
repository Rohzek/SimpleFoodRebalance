package com.rohzek.simplefoods.content;

import com.rohzek.simplefoods.SimpleFoods;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;

public final class ModItems {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SimpleFoods.MOD_ID);

    // --- Spoilable custom foods (hunger / saturation mirror the old mod) ---
    public static final DeferredItem<Item> ANDR_MEAT = food("andr_meat", 2, 0.3f);
    public static final DeferredItem<Item> COOKED_ANDR_MEAT = food("cooked_andr_meat", 5, 0.6f);
    public static final DeferredItem<Item> CALAMARI = food("calamari", 2, 0.3f);
    public static final DeferredItem<Item> COOKED_CALAMARI = food("cooked_calamari", 5, 0.6f);
    public static final DeferredItem<Item> HORSE_BEEF = food("horse_beef", 2, 0.3f);
    public static final DeferredItem<Item> COOKED_HORSE_BEEF = food("cooked_horse_beef", 8, 0.8f);
    public static final DeferredItem<Item> LONG_PORK = food("long_pork", 2, 0.3f);
    public static final DeferredItem<Item> COOKED_LONG_PORK = food("cooked_long_pork", 4, 0.4f);
    public static final DeferredItem<Item> STEAMED_CARROT = food("steamed_carrot", 4, 0.4f);
    public static final DeferredItem<Item> POACHED_EGG = food("poached_egg", 2, 0.4f);
    public static final DeferredItem<Item> GRILLED_BROWN_MUSHROOM = food("grilled_brown_mushroom", 6, 0.5f);
    public static final DeferredItem<Item> GRILLED_RED_MUSHROOM = food("grilled_red_mushroom", 6, 0.5f);
    public static final DeferredItem<Item> COOKED_RICE = food("cooked_rice", 8, 1.0f);
    public static final DeferredItem<Item> SUSHI = food("sushi", 4, 0.3f);
    public static final DeferredItem<Item> SUSHI_TROPICAL_FISH = food("sushi_tropical_fish", 4, 0.3f);
    public static final DeferredItem<Item> SUSHI_PUFFERFISH = food("sushi_pufferfish", 4, 0.3f);
    public static final DeferredItem<Item> SUSHI_SALMON = food("sushi_salmon", 4, 0.3f);

    public static final DeferredItem<Item> BEEF_STEW = ITEMS.register("beef_stew",
            () -> new StewItem(new Item.Properties().stacksTo(1).food(foodProps(7, 0.8f))));
    public static final DeferredItem<Item> CHICKEN_DUMPLINGS = ITEMS.register("chicken_dumplings",
            () -> new StewItem(new Item.Properties().stacksTo(1).food(foodProps(7, 0.5f))));

    /** Spoils like food but is an ingredient, not a meal. */
    public static final DeferredItem<Item> PUMPKIN_PUREE = ITEMS.registerSimpleItem("pumpkin_puree");

    // --- Preserved foods: salted meats never spoil ---
    public static final DeferredItem<Item> SALTED_BEEF = food("salted_beef", 8, 0.8f);
    public static final DeferredItem<Item> SALTED_PORK = food("salted_pork", 8, 0.8f);
    public static final DeferredItem<Item> SALTED_MUTTON = food("salted_mutton", 6, 0.6f);
    public static final DeferredItem<Item> SALTED_CHICKEN = food("salted_chicken", 6, 0.6f);
    public static final DeferredItem<Item> SALTED_COD = food("salted_cod", 5, 0.6f);
    public static final DeferredItem<Item> SALTED_SALMON = food("salted_salmon", 5, 0.6f);
    public static final DeferredItem<Item> SALTED_HORSE_BEEF = food("salted_horse_beef", 8, 0.8f);
    public static final DeferredItem<Item> SALTED_ANDR_MEAT = food("salted_andr_meat", 5, 0.6f);
    public static final DeferredItem<Item> SALTED_LONG_PORK = food("salted_long_pork", 4, 0.4f);

    // --- Ingredients ---
    public static final DeferredItem<Item> FLOUR = ITEMS.registerSimpleItem("flour");
    public static final DeferredItem<Item> SALT = ITEMS.registerSimpleItem("salt");

    private static final Set<DeferredItem<Item>> SALTED_ITEMS = Set.of(
            SALTED_BEEF, SALTED_PORK, SALTED_MUTTON, SALTED_CHICKEN, SALTED_COD,
            SALTED_SALMON, SALTED_HORSE_BEEF, SALTED_ANDR_MEAT, SALTED_LONG_PORK);

    private ModItems() {
    }

    private static FoodProperties foodProps(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }

    private static DeferredItem<Item> food(String name, int nutrition, float saturation) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().food(foodProps(nutrition, saturation))));
    }

    public static boolean isSalted(Item item) {
        for (DeferredItem<Item> holder : SALTED_ITEMS) {
            if (holder.get() == item) {
                return true;
            }
        }
        return false;
    }

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }
}
