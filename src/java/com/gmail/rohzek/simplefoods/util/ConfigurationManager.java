package com.google.rohzek.simplefoods.util;

import com.google.rohzek.simplefoods.lib.Reference;
import java.io.File;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ConfigurationManager {
   public File optionsLoc;
   public static boolean isDebug;
   public static boolean foodSpoils;
   public final String genCategory = "general";
   public final String debugCategory = "debug";

   public ConfigurationManager(FMLPreInitializationEvent event) {
      this.setLocation(new File(Reference.location + "/options.cfg"));
      Configuration optionsConfig = new Configuration(this.optionsLoc);
      this.options(optionsConfig);
   }

   private void options(Configuration config) {
      config.load();
      isDebug = config.get("debug", "debugMode", false, "Enables more printouts to the chat. WARNING: Will spam the log file. Good for bug reports. Not recommended for regular play.").getBoolean(false);
      foodSpoils = config.get("general", "foodSpoils", true, "If set to true, food will spoil").getBoolean(true);
      config.save();
   }

   public void customOptions(Configuration config) {
   }

   private void setLocation(File file) {
      this.optionsLoc = file;
   }
}
