package com.google.rohzek.simplefoods.world.gen;

import com.google.rohzek.simplefoods.blocks.SPBlocks;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkGenerator;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.fml.common.IWorldGenerator;

public class SPWorldGen implements IWorldGenerator {
   private WorldGenerator saltOre;

   public SPWorldGen() {
      this.saltOre = new SPWorldGenMinable(SPBlocks.SALT_ORE_SP.func_176223_P(), this.blockSize(5, 7), 0);
   }

   public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
      switch (world.field_73011_w.getDimension()) {
         case 0:
            this.generateOverworldOres(random, chunkX, chunkZ, world, chunkGenerator, chunkProvider);
         default:
      }
   }

   private void generateOverworldOres(Random random, int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
      this.runGenerator(this.saltOre, world, random, chunkX, chunkZ, 24, 1, 256);
   }

   public int blockSize(int min, int max) {
      return min + (int)(Math.random() * (double)max);
   }

   private void runGenerator(WorldGenerator generator, World world, Random rand, int chunkX, int chunkZ, int chanceToSpawn, int minHeight, int maxHeight) {
      if (minHeight >= 0 && maxHeight <= 256 && minHeight <= maxHeight) {
         int heightDiff = maxHeight - minHeight + 1;

         for(int i = 0; i < chanceToSpawn; ++i) {
            int x = chunkX * 16 + rand.nextInt(16);
            int y = minHeight + rand.nextInt(heightDiff);
            int z = chunkZ * 16 + rand.nextInt(16);
            generator.func_180709_b(world, rand, new BlockPos(x, y, z));
         }

      } else {
         throw new IllegalArgumentException("Minimum or Maximum height out of bounds");
      }
   }
}
