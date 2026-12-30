package com.google.rohzek.simplefoods.food.spoilage;

import com.google.rohzek.simplefoods.util.ConfigurationManager;
import com.google.rohzek.simplefoods.util.LogHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class SpoilManager {
   public static double range = (double)16.0F;
   public static int spoilClock = 150;
   public static World world;

   public static void spoil(ItemStack stack, long currentTime) {
      if (ConfigurationManager.foodSpoils) {
         LogHelper.log("" + loadCurrentCondition(stack));
         if (loadCurrentCondition(stack) != 2) {
            long lastRan = loadStoreTimeStamp(stack);
            if (lastRan == 0L) {
               LogHelper.log("Error: last ran = 0");
            } else if (currentTime - lastRan >= (long)spoilClock) {
               int decay = loadDecayFactor(stack);
               int ruin = loadLastingFactor(stack);
               decay = (int)((long)decay + (currentTime - lastRan));
               LogHelper.log("Decaying food in pocket:" + decay);
               LogHelper.log("Will last for: " + (ruin - decay) / 20 / 60 + " more minutes");
               saveDecayFactor(stack, decay);
               saveStoreTimeStamp(stack, currentTime);
               if (decay >= ruin) {
                  LogHelper.log("Food is moldy");
                  saveCurrentCondition(stack, 2);
                  stack.func_77964_b(2);
               } else if (decay >= ruin / 2) {
                  LogHelper.log("Food is stale");
                  saveCurrentCondition(stack, 1);
                  stack.func_77964_b(1);
               } else {
                  LogHelper.log("Food is still fresh");
               }
            }
         }
      }

   }

   public static void spoilFood() {
   }

   public static void spoilEntityItem(EntityItem entity) {
      world = entity.func_130014_f_();
      EntityPlayer player = entity.func_130014_f_().func_72890_a(entity, range);
      if (player != null) {
      }

   }

   public static void addPotionEffects() {
   }

   public static boolean loadCookedStatus(ItemStack stack) {
      NBTTagCompound data = stack.func_77978_p();
      return data.func_74767_n("cookedStatus");
   }

   public static void saveCookedStatus(ItemStack stack, boolean status) {
      NBTTagCompound data = stack.func_77978_p();
      if (data == null) {
         data = new NBTTagCompound();
      }

      data.func_74757_a("cookedStatus", status);
   }

   public static long loadCreationTime(ItemStack stack) {
      NBTTagCompound data = stack.func_77978_p();
      return data.func_74763_f("creationTime");
   }

   public static void saveCreationTime(ItemStack stack, long time) {
      NBTTagCompound data = stack.func_77978_p();
      if (data == null) {
         data = new NBTTagCompound();
      }

      data.func_74772_a("creationTime", time);
   }

   public static int loadCurrentCondition(ItemStack stack) {
      NBTTagCompound data = stack.func_77978_p();
      return data.func_74762_e("currentCondition");
   }

   public static void saveCurrentCondition(ItemStack stack, int condition) {
      NBTTagCompound data = stack.func_77978_p();
      if (data == null) {
         data = new NBTTagCompound();
      }

      data.func_74768_a("currentCondition", condition);
   }

   public static int loadDecayFactor(ItemStack stack) {
      NBTTagCompound data = stack.func_77978_p();
      return data.func_74762_e("decayFactor");
   }

   public static void saveDecayFactor(ItemStack stack, int factor) {
      NBTTagCompound data = stack.func_77978_p();
      if (data == null) {
         data = new NBTTagCompound();
      }

      data.func_74768_a("decayFactor", factor);
   }

   public static int loadLastingFactor(ItemStack stack) {
      NBTTagCompound data = stack.func_77978_p();
      return data.func_74762_e("timeLast");
   }

   public static void saveLastingFactor(ItemStack stack, int time) {
      NBTTagCompound data = stack.func_77978_p();
      if (data == null) {
         data = new NBTTagCompound();
      }

      data.func_74768_a("timeLast", time);
   }

   public static long loadStoreTimeStamp(ItemStack stack) {
      NBTTagCompound data = stack.func_77978_p();
      return data.func_74763_f("storeTimestamp");
   }

   public static void saveStoreTimeStamp(ItemStack stack, long time) {
      NBTTagCompound data = stack.func_77978_p();
      if (data == null) {
         data = new NBTTagCompound();
      }

      data.func_74772_a("storeTimestamp", time);
   }
}
