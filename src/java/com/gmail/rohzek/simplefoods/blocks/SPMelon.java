package com.google.rohzek.simplefoods.blocks;

import com.google.rohzek.simplefoods.main.Main;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class SPMelon extends Block {
   public SPMelon(String name) {
      super(Material.field_151572_C, MapColor.field_151672_u);
      this.func_149647_a(Main.SF_TAB);
      this.func_149711_c(1.0F);
      this.setNames(name);
   }

   public void setNames(String name) {
      this.setRegistryName(name);
      this.func_149663_c(name);
   }
}
