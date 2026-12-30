package com.google.rohzek.simplefoods.blocks;

import com.google.rohzek.simplefoods.food.SPIngredients;
import java.util.Random;
import net.minecraft.block.BlockOre;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;

public class SPOres extends BlockOre {
   public SPOres(String names) {
      this.func_149711_c(3.0F);
      this.setNames(names);
   }

   public void setNames(String name) {
      this.setRegistryName(name);
      this.func_149663_c(name);
   }

   public Item func_180660_a(IBlockState state, Random rand, int fortune) {
      return state == SPBlocks.SALT_ORE_SP.func_176223_P() ? SPIngredients.SALT_SP : Item.func_150898_a(state.func_177230_c());
   }

   public int quantityDropped(IBlockState state, int fortune, Random random) {
      return state == SPBlocks.SALT_ORE_SP.func_176223_P() ? random.nextInt(11) + fortune : 1;
   }
}
