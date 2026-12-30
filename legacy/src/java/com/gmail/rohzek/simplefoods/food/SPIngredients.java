package com.google.rohzek.simplefoods.food;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.IForgeRegistry;

public class SPIngredients {
   public static int timeDay = 24000;
   public static int fresh = 0;
   public static int stale = 1;
   public static int moldy = 2;
   public static String conFresh = "fresh";
   public static String conStale = "stale";
   public static String conMoldy = "moldy";
   public static final Item FLOUR_SP = new FoodSafeIngredient("flourSP");
   public static final Item PUMPKIN_BOWL_SP;
   public static final Item SALT_SP;

   public static void registerRenders() {
      registerRender(PUMPKIN_BOWL_SP, fresh, conFresh);
      registerRender(PUMPKIN_BOWL_SP, stale, conStale);
      registerRender(PUMPKIN_BOWL_SP, moldy, conMoldy);
      registerRender(FLOUR_SP);
      registerRender(SALT_SP);
   }

   public static void registerRender(Item item) {
      ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
   }

   public static void registerRender(Item item, int meta, String addon) {
      ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(item.getRegistryName() + addon, "inventory"));
   }

   static {
      PUMPKIN_BOWL_SP = new NonFoodSpoilable(timeDay, "pumpkinBowlSP");
      SALT_SP = new FoodSafeIngredient("saltSP");
   }

   @EventBusSubscriber
   public static class RegistrationHandler {
      public static final Set<Item> ITEMS = new HashSet();

      @SubscribeEvent
      public static void registerItems(RegistryEvent.Register<Item> event) {
         Item[] ingredients = new Item[]{SPIngredients.PUMPKIN_BOWL_SP, SPIngredients.FLOUR_SP, SPIngredients.SALT_SP};
         IForgeRegistry<Item> registry = event.getRegistry();

         for(Item item : ingredients) {
            registry.register(item);
            ITEMS.add(item);
         }

      }
   }
}
