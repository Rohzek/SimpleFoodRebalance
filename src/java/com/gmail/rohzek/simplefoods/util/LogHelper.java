package com.google.rohzek.simplefoods.util;

import java.util.logging.Logger;
import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;

public class LogHelper {
   private static Logger logger = Logger.getLogger("SIMPLEFOODS");

   public static void log(String string) {
      FMLLog.log("SIMPLEFOODS", Level.INFO, string, new Object[0]);
   }

   public static void debug(String string) {
      if (ConfigurationManager.isDebug) {
         FMLLog.log("SIMPLEFOODS", Level.INFO, string, new Object[0]);
      }

   }
}
