package com.google.rohzek.simplefoods.items;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.IForgeRegistry;

public class SPItems {
   public static final Item SALT_ROCK_SP = new ItemMiscSP("saltRockSP");

   public static void registerRenders() {
      registerRender(SALT_ROCK_SP);
   }

   public static void registerRender(Item item) {
      ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
   }

   public static void registerRender(Item item, int meta, String addon) {
      ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(item.getRegistryName() + addon, "inventory"));
   }

   @EventBusSubscriber
   public static class RegistrationHandler {
      public static final Set<Item> ITEMS = new HashSet();

      @SubscribeEvent
      public static void registerItems(RegistryEvent.Register<Item> event) {
         Item[] ingredients = new Item[]{SPItems.SALT_ROCK_SP};
         IForgeRegistry<Item> registry = event.getRegistry();

         for(Item item : ingredients) {
            registry.register(item);
            ITEMS.add(item);
         }

      }
   }
}
