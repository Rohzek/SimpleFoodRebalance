package com.google.rohzek.simplefoods.blocks;

import com.google.rohzek.simplefoods.main.Main;
import net.minecraft.block.BlockPumpkin;

public class SPPumpkin extends BlockPumpkin {
   public SPPumpkin(String name) {
      this.func_149647_a(Main.SF_TAB);
      this.func_149711_c(1.0F);
      this.setNames(name);
   }

   public void setNames(String name) {
      this.setRegistryName(name);
      this.func_149663_c(name);
   }
}
