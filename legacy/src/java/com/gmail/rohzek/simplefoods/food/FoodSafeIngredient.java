package com.google.rohzek.simplefoods.food;

import net.minecraft.item.Item;

public class FoodSafeIngredient extends Item {
   public FoodSafeIngredient(String names) {
      this.setNames(names);
   }

   private void setNames(String name) {
      this.func_77655_b(name);
      this.setRegistryName(name);
   }
}
