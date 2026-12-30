package com.google.rohzek.simplefoods.events;

import com.google.rohzek.simplefoods.blocks.SPBlocks;
import com.google.rohzek.simplefoods.food.SPFoods;
import com.google.rohzek.simplefoods.food.SPIngredients;
import com.google.rohzek.simplefoods.items.SPItems;
import com.google.rohzek.simplefoods.useables.SPCraftingTools;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@EventBusSubscriber
public class LoadModelEventSP {
   @SubscribeEvent
   public static void onModelRegistry(ModelRegistryEvent event) {
      SPFoods.registerRenders();
      SPIngredients.registerRenders();
      SPBlocks.registerRenders();
      SPItems.registerRenders();
      SPCraftingTools.registerRenders();
   }
}
