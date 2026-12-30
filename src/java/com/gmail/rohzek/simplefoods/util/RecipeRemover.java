package com.google.rohzek.simplefoods.util;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.item.crafting.IRecipe;

public class RecipeRemover {
   public static void removeCraftingRecipe(Item item) {
      int recipesRemoved = 0;
      List<IRecipe> recipes = CraftingManager.func_77594_a().func_77592_b();
      Iterator<IRecipe> remover = recipes.iterator();

      while(remover.hasNext()) {
         ItemStack itemstack = ((IRecipe)remover.next()).func_77571_b();
         if (itemstack != null && itemstack.func_77973_b() == item) {
            remover.remove();
            ++recipesRemoved;
         }
      }

      LogHelper.debug("Removed " + recipesRemoved + " crafting recipes for " + item.getRegistryName());
   }

   public static void removeCraftingRecipe(ItemStack itemStack) {
      int recipesRemoved = 0;
      List<IRecipe> recipes = CraftingManager.func_77594_a().func_77592_b();
      Iterator<IRecipe> remover = recipes.iterator();

      while(remover.hasNext()) {
         ItemStack itemstack = ((IRecipe)remover.next()).func_77571_b();
         if (itemstack != null && itemstack == itemStack) {
            remover.remove();
            ++recipesRemoved;
         }
      }

      LogHelper.debug("Removed " + recipesRemoved + " crafting recipes for " + itemStack.func_82833_r());
   }

   public static void removeCraftingRecipe(Block block) {
      int recipesRemoved = 0;
      List<IRecipe> recipes = CraftingManager.func_77594_a().func_77592_b();
      Iterator<IRecipe> remover = recipes.iterator();

      while(remover.hasNext()) {
         ItemStack itemstack = ((IRecipe)remover.next()).func_77571_b();
         if (itemstack != null && itemstack.func_77973_b() == Item.func_150898_a(block)) {
            remover.remove();
            ++recipesRemoved;
         }
      }

      LogHelper.debug("Removed " + recipesRemoved + " crafting recipes for " + block.func_149732_F());
   }

   public static void removeRecipeClass(Class<? extends IRecipe> recipeClass) {
      int recipesRemoved = 0;
      List<IRecipe> recipes = CraftingManager.func_77594_a().func_77592_b();
      Iterator<IRecipe> remover = recipes.iterator();

      while(remover.hasNext()) {
         if (recipeClass.isInstance(remover.next())) {
            remover.remove();
            ++recipesRemoved;
         }
      }

      LogHelper.debug("Removed " + recipesRemoved + " crafting recipes for " + recipeClass.getName());
   }

   public static void removeSmeltingRecipe(ItemStack itemstack) {
      int recipesRemoved = 0;
      Map<ItemStack, ItemStack> recipes = FurnaceRecipes.func_77602_a().func_77599_b();
      Iterator<Map.Entry<ItemStack, ItemStack>> remover = recipes.entrySet().iterator();

      while(remover.hasNext()) {
         Map.Entry<ItemStack, ItemStack> entry = (Map.Entry)remover.next();
         ItemStack result = (ItemStack)entry.getValue();
         if (ItemStack.func_77989_b(result, itemstack)) {
            remover.remove();
            ++recipesRemoved;
         }
      }

      LogHelper.debug("Removed smelting recipes for " + itemstack.func_82833_r());
   }
}
