package com.google.rohzek.simplefoods.blocks;

import com.google.common.base.Predicate;
import com.google.rohzek.simplefoods.main.Main;
import javax.annotation.Nullable;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockMaterialMatcher;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.block.state.pattern.BlockStateMatcher;
import net.minecraft.block.state.pattern.FactoryBlockPattern;
import net.minecraft.init.Blocks;

public class SPPumpkinFace extends BlockPumpkin {
   private BlockPattern snowmanBasePattern;
   private BlockPattern snowmanPattern;
   private BlockPattern golemBasePattern;
   private BlockPattern golemPattern;
   private static final Predicate<IBlockState> IS_CUSTOM_PUMPKIN = new Predicate<IBlockState>() {
      public boolean apply(@Nullable IBlockState state) {
         return state != null && state.func_177230_c() == SPBlocks.PUMPKIN_FACE_SP;
      }
   };

   public SPPumpkinFace(String name) {
      this.func_149647_a(Main.SF_TAB);
      this.func_149711_c(1.0F);
      this.setNames(name);
   }

   public void setNames(String name) {
      this.setRegistryName(name);
      this.func_149663_c(name);
   }

   protected BlockPattern func_176392_j() {
      if (this.snowmanBasePattern == null) {
         this.snowmanBasePattern = FactoryBlockPattern.func_177660_a().func_177659_a(new String[]{" ", "#", "#"}).func_177662_a('#', BlockWorldState.func_177510_a(BlockStateMatcher.func_177638_a(Blocks.field_150433_aE))).func_177661_b();
      }

      return this.snowmanBasePattern;
   }

   protected BlockPattern func_176391_l() {
      if (this.snowmanPattern == null) {
         this.snowmanPattern = FactoryBlockPattern.func_177660_a().func_177659_a(new String[]{"^", "#", "#"}).func_177662_a('^', BlockWorldState.func_177510_a(IS_CUSTOM_PUMPKIN)).func_177662_a('#', BlockWorldState.func_177510_a(BlockStateMatcher.func_177638_a(Blocks.field_150433_aE))).func_177661_b();
      }

      return this.snowmanPattern;
   }

   protected BlockPattern func_176389_S() {
      if (this.golemBasePattern == null) {
         this.golemBasePattern = FactoryBlockPattern.func_177660_a().func_177659_a(new String[]{"~ ~", "###", "~#~"}).func_177662_a('#', BlockWorldState.func_177510_a(BlockStateMatcher.func_177638_a(Blocks.field_150339_S))).func_177662_a('~', BlockWorldState.func_177510_a(BlockMaterialMatcher.func_189886_a(Material.field_151579_a))).func_177661_b();
      }

      return this.golemBasePattern;
   }

   protected BlockPattern func_176388_T() {
      if (this.golemPattern == null) {
         this.golemPattern = FactoryBlockPattern.func_177660_a().func_177659_a(new String[]{"~^~", "###", "~#~"}).func_177662_a('^', BlockWorldState.func_177510_a(IS_CUSTOM_PUMPKIN)).func_177662_a('#', BlockWorldState.func_177510_a(BlockStateMatcher.func_177638_a(Blocks.field_150339_S))).func_177662_a('~', BlockWorldState.func_177510_a(BlockMaterialMatcher.func_189886_a(Material.field_151579_a))).func_177661_b();
      }

      return this.golemPattern;
   }
}
