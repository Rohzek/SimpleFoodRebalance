package com.google.rohzek.simplefoods.world.gen;

import com.google.common.base.Predicate;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockMatcher;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class SPWorldGenMinable extends WorldGenerator {
   private final IBlockState oreBlock;
   private final int numberOfBlocks;
   private final Predicate<IBlockState> predicate;

   public SPWorldGenMinable(IBlockState state, int blockCount, int dimension) {
      this(state, blockCount, BlockMatcher.func_177642_a(determineDimension(dimension)));
   }

   private static Block determineDimension(int dimension) {
      return dimension == -1 ? Blocks.field_150424_aL : (dimension == 1 ? Blocks.field_150377_bs : Blocks.field_150348_b);
   }

   public SPWorldGenMinable(IBlockState state, int blockCount, Predicate<IBlockState> predicate) {
      this.oreBlock = state;
      this.numberOfBlocks = blockCount;
      this.predicate = predicate;
   }

   public boolean func_180709_b(World worldIn, Random rand, BlockPos position) {
      float f = rand.nextFloat() * (float)Math.PI;
      double d0 = (double)((float)(position.func_177958_n() + 8) + MathHelper.func_76126_a(f) * (float)this.numberOfBlocks / 8.0F);
      double d1 = (double)((float)(position.func_177958_n() + 8) - MathHelper.func_76126_a(f) * (float)this.numberOfBlocks / 8.0F);
      double d2 = (double)((float)(position.func_177952_p() + 8) + MathHelper.func_76134_b(f) * (float)this.numberOfBlocks / 8.0F);
      double d3 = (double)((float)(position.func_177952_p() + 8) - MathHelper.func_76134_b(f) * (float)this.numberOfBlocks / 8.0F);
      double d4 = (double)(position.func_177956_o() + rand.nextInt(3) - 2);
      double d5 = (double)(position.func_177956_o() + rand.nextInt(3) - 2);

      for(int i = 0; i < this.numberOfBlocks; ++i) {
         float f1 = (float)i / (float)this.numberOfBlocks;
         double d6 = d0 + (d1 - d0) * (double)f1;
         double d7 = d4 + (d5 - d4) * (double)f1;
         double d8 = d2 + (d3 - d2) * (double)f1;
         double d9 = rand.nextDouble() * (double)this.numberOfBlocks / (double)16.0F;
         double d10 = (double)(MathHelper.func_76126_a((float)Math.PI * f1) + 1.0F) * d9 + (double)1.0F;
         double d11 = (double)(MathHelper.func_76126_a((float)Math.PI * f1) + 1.0F) * d9 + (double)1.0F;
         int j = MathHelper.func_76128_c(d6 - d10 / (double)2.0F);
         int k = MathHelper.func_76128_c(d7 - d11 / (double)2.0F);
         int l = MathHelper.func_76128_c(d8 - d10 / (double)2.0F);
         int i1 = MathHelper.func_76128_c(d6 + d10 / (double)2.0F);
         int j1 = MathHelper.func_76128_c(d7 + d11 / (double)2.0F);
         int k1 = MathHelper.func_76128_c(d8 + d10 / (double)2.0F);

         for(int l1 = j; l1 <= i1; ++l1) {
            double d12 = ((double)l1 + (double)0.5F - d6) / (d10 / (double)2.0F);
            if (d12 * d12 < (double)1.0F) {
               for(int i2 = k; i2 <= j1; ++i2) {
                  double d13 = ((double)i2 + (double)0.5F - d7) / (d11 / (double)2.0F);
                  if (d12 * d12 + d13 * d13 < (double)1.0F) {
                     for(int j2 = l; j2 <= k1; ++j2) {
                        double d14 = ((double)j2 + (double)0.5F - d8) / (d10 / (double)2.0F);
                        if (d12 * d12 + d13 * d13 + d14 * d14 < (double)1.0F) {
                           BlockPos blockpos = new BlockPos(l1, i2, j2);
                           IBlockState state = worldIn.func_180495_p(blockpos);
                           if (worldIn.func_180495_p(blockpos).func_177230_c().isReplaceableOreGen(state, worldIn, blockpos, this.predicate)) {
                              worldIn.func_180501_a(blockpos, this.oreBlock, 2);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }
}
