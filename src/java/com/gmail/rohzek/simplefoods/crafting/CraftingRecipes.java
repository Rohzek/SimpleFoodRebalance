package com.google.rohzek.simplefoods.crafting;

import com.google.rohzek.simplefoods.food.SPFoods;
import com.google.rohzek.simplefoods.food.SPIngredients;
import com.google.rohzek.simplefoods.util.RecipeRemover;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class CraftingRecipes {
   public static void register() {
      registerCustomRecipes();
   }

   private static void registerCustomRecipes() {
      removeRecipes();
      addFoodRecipes();
   }

   private static void addFoodRecipes() {
      GameRegistry.addShapelessRecipe(new ItemStack(SPFoods.BREAD_SP), new Object[]{Items.field_151015_O});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.ANDR_MEAT_SALTED_SP), new Object[]{"SSS", "SMS", "SSS", 'S', SPIngredients.SALT_SP, 'M', SPFoods.ANDR_MEAT_COOKED_SP});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.BEEF_SALTED_SP), new Object[]{"SSS", "SMS", "SSS", 'S', SPIngredients.SALT_SP, 'M', SPFoods.BEEF_COOKED_SP});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.CHICKEN_SALTED_SP), new Object[]{"SSS", "SMS", "SSS", 'S', SPIngredients.SALT_SP, 'M', SPFoods.CHICKEN_COOKED_SP});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.HORSE_BEEF_SALTED_SP), new Object[]{"SSS", "SMS", "SSS", 'S', SPIngredients.SALT_SP, 'M', SPFoods.HORSE_BEEF_COOKED_SP});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.LONG_PORK_SALTED_SP), new Object[]{"SSS", "SMS", "SSS", 'S', SPIngredients.SALT_SP, 'M', SPFoods.LONG_PORK_COOKED_SP});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.MUTTON_SALTED_SP), new Object[]{"SSS", "SMS", "SSS", 'S', SPIngredients.SALT_SP, 'M', SPFoods.MUTTON_COOKED_SP});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.PORK_SALTED_SP), new Object[]{"SSS", "SMS", "SSS", 'S', SPIngredients.SALT_SP, 'M', SPFoods.PORK_COOKED_SP});
   }

   private static void removeRecipes() {
      RecipeRemover.removeCraftingRecipe(Items.field_151025_P);
   }

   private static void exampleMetas() {
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.APPLE_SP, 1, 0), new Object[]{"A", " ", " ", 'A', Items.field_151034_e});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.APPLE_SP, 1, 1), new Object[]{" ", "A", " ", 'A', Items.field_151034_e});
      GameRegistry.addShapedRecipe(new ItemStack(SPFoods.APPLE_SP, 1, 2), new Object[]{" ", " ", "A", 'A', Items.field_151034_e});
   }
}
