package com.google.rohzek.simplefoods.smelting;

import com.google.rohzek.simplefoods.food.SPFoods;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class SmeltingRecipes {
   public static void register() {
      registerCustomRecipes();
   }

   private static void registerCustomRecipes() {
      replaceVanilla();
      addedRecipes();
   }

   private static void replaceVanilla() {
      GameRegistry.addSmelting(SPFoods.BEEF_SP, new ItemStack(SPFoods.BEEF_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(SPFoods.CHICKEN_SP, new ItemStack(SPFoods.CHICKEN_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(SPFoods.FISH_SP, new ItemStack(SPFoods.FISH_COOKED_SP), 0.2F);
      GameRegistry.addSmelting(SPFoods.MUTTON_SP, new ItemStack(SPFoods.MUTTON_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(SPFoods.PORK_SP, new ItemStack(SPFoods.PORK_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(SPFoods.RABBIT_SP, new ItemStack(SPFoods.RABBIT_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(SPFoods.SALMON_SP, new ItemStack(SPFoods.SALMON_COOKED_SP), 0.2F);
   }

   private static void addedRecipes() {
      GameRegistry.addSmelting(SPFoods.ANDR_MEAT_SP, new ItemStack(SPFoods.ANDR_MEAT_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(SPFoods.CALAMARI_SP, new ItemStack(SPFoods.CALAMARI_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(SPFoods.CARROT_SP, new ItemStack(SPFoods.CARROT_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(Items.field_151110_aK, new ItemStack(SPFoods.EGG_COOKED_SP), 0.15F);
      GameRegistry.addSmelting(SPFoods.HORSE_BEEF_SP, new ItemStack(SPFoods.HORSE_BEEF_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(SPFoods.LONG_PORK_SP, new ItemStack(SPFoods.LONG_PORK_COOKED_SP), 0.35F);
      GameRegistry.addSmelting(Item.func_150898_a(Blocks.field_150338_P), new ItemStack(SPFoods.MUSHROOM_BROWN_GRILLED), 0.15F);
      GameRegistry.addSmelting(Item.func_150898_a(Blocks.field_150337_Q), new ItemStack(SPFoods.MUSHROOM_RED_GRILLED), 0.15F);
   }
}
