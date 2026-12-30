package com.google.rohzek.simplefoods.food;

import com.google.rohzek.simplefoods.main.Main;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;

public class FoodSafe extends ItemFood {
   public FoodSafe(int hunger, float saturation, boolean isWolfFood, String name) {
      super(hunger, saturation, isWolfFood);
      this.setNames(name);
      this.func_77637_a(Main.SF_TAB);
   }

   public FoodSafe(int hunger, float saturation, boolean isWolfFood, String name, PotionEffect... effects) {
      this(hunger, saturation, isWolfFood, name);

      for(int i = 0; i < effects.length; ++i) {
         this.func_185070_a(effects[i], 1.0F);
      }

   }

   public int func_77626_a(ItemStack item) {
      return 20;
   }

   private void setNames(String name) {
      this.func_77655_b(name);
      this.setRegistryName(name);
   }
}
