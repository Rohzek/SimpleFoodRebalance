package com.google.rohzek.simplefoods.compatibility;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Optional.Method;

public class CheckForMods {
   public static boolean check(String modid) {
      return Loader.isModLoaded(modid);
   }

   @Method(
      modid = "cfm"
   )
   public static void checkForCrayfish() {
   }

   @Method(
      modid = "cookingforblockheads"
   )
   public static void checkForBlockhead() {
   }
}
