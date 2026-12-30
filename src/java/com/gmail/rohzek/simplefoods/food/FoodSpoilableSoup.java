package com.google.rohzek.simplefoods.food;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class FoodSpoilableSoup extends FoodSpoilable {
   public FoodSpoilableSoup(int hunger, float saturation, int time, String name) {
      super(hunger, saturation, false, time, true, name);
   }

   public FoodSpoilableSoup(int hunger, float saturation, int time, String name, PotionEffect... effects) {
      super(hunger, saturation, false, time, true, name, effects);
   }

   public ItemStack func_77654_b(ItemStack stack, World worldIn, EntityLivingBase entityLiving) {
      super.func_77654_b(stack, worldIn, entityLiving);
      return new ItemStack(Items.field_151054_z);
   }

   public EnumAction func_77661_b(ItemStack itemStack) {
      return EnumAction.DRINK;
   }
}
