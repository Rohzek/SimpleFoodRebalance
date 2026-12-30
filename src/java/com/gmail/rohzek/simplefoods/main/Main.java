package com.google.rohzek.simplefoods.main;

import com.google.rohzek.simplefoods.crafting.CraftingRecipes;
import com.google.rohzek.simplefoods.creativetabs.SPTab;
import com.google.rohzek.simplefoods.lib.Reference;
import com.google.rohzek.simplefoods.proxys.CommonProxy;
import com.google.rohzek.simplefoods.smelting.SmeltingRecipes;
import com.google.rohzek.simplefoods.util.ConfigurationManager;
import com.google.rohzek.simplefoods.util.DatingHelper;
import com.google.rohzek.simplefoods.util.LogHelper;
import com.google.rohzek.simplefoods.util.ReplaceMCModInfo;
import com.google.rohzek.simplefoods.world.gen.SPWorldGen;
import java.io.File;
import net.minecraft.init.Items;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod(
   modid = "simplefoods",
   name = "Simple Foods Rebalanced",
   version = "0.1.2",
   dependencies = "after:cfm,cookingforblockheads;",
   acceptedMinecraftVersions = "[1.11.2]"
)
public class Main {
   @Instance("simplefoods")
   public static Main simplefoods;
   @SidedProxy(
      clientSide = "com.google.rohzek.simplefoods.proxys.ClientProxy",
      serverSide = "com.google.rohzek.simplefoods.proxys.CommonProxy"
   )
   public static CommonProxy proxy;
   public static final SPTab SF_TAB;

   @EventHandler
   public static void PreLoad(FMLPreInitializationEvent preEvent) {
      LogHelper.log("Hello Minecraft.");
      LogHelper.log("Did you know that Tony loves Amy?");
      LogHelper.log("We've been together for " + DatingHelper.getTimeTogether());
      LogHelper.debug("Beginning Pre-Initialization");
      Reference.location = new File(preEvent.getModConfigurationDirectory().getAbsolutePath() + "/" + "simplefoods");
      ReplaceMCModInfo.load(preEvent);
      new ConfigurationManager(preEvent);
      LogHelper.debug("Registering world generator");
      GameRegistry.registerWorldGenerator(new SPWorldGen(), 0);
      LogHelper.debug("Registering crafting and smelting recipes");
      CraftingRecipes.register();
      SmeltingRecipes.register();
      LogHelper.debug("Pre-Initialization Complete");
   }

   @EventHandler
   public static void load(FMLInitializationEvent event) {
      LogHelper.debug("Beginning Initialization");
      LogHelper.debug("Registering Proxy Renders");
      proxy.registerRenders();
      LogHelper.debug("Initialization Complete");
   }

   @EventHandler
   public static void PostLoad(FMLPostInitializationEvent postEvent) {
   }

   static {
      SF_TAB = new SPTab("foodsTab", Items.field_151083_be);
   }
}
