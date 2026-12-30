package com.google.rohzek.simplefoods.world.gen;

import com.google.rohzek.simplefoods.blocks.SPBlocks;
import com.google.rohzek.simplefoods.blocks.SPPumpkin;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing.Plane;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenPumpkin;

public class WorldGenPumpkinSP extends WorldGenPumpkin {
   public boolean func_180709_b(World worldIn, Random rand, BlockPos position) {
      for(int i = 0; i < 64; ++i) {
         BlockPos blockpos = position.func_177982_a(rand.nextInt(8) - rand.nextInt(8), rand.nextInt(4) - rand.nextInt(4), rand.nextInt(8) - rand.nextInt(8));
         if (worldIn.func_175623_d(blockpos) && worldIn.func_180495_p(blockpos.func_177977_b()).func_177230_c() == Blocks.field_150349_c && SPBlocks.PUMPKIN_SP.func_176196_c(worldIn, blockpos)) {
            worldIn.func_180501_a(blockpos, SPBlocks.PUMPKIN_SP.func_176223_P().func_177226_a(SPPumpkin.field_185512_D, Plane.HORIZONTAL.func_179518_a(rand)), 2);
         }
      }

      return true;
   }
}
