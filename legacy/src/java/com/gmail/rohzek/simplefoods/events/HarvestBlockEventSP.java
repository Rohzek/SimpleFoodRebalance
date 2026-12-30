package com.google.rohzek.simplefoods.events;

import com.google.rohzek.simplefoods.blocks.SPBlocks;
import com.google.rohzek.simplefoods.food.SPFoods;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@EventBusSubscriber
public class HarvestBlockEventSP {
   @SubscribeEvent
   public static void onBlockHarvest(BlockEvent.HarvestDropsEvent event) {
      Random rand = new Random();
      Block block = event.getState().func_177230_c();
      World world = event.getWorld();
      BlockPos pos = event.getPos();
      EntityPlayer harvester = event.getHarvester();
      int fortune = event.getFortuneLevel();
      IBlockState state = event.getState();
      List<ItemStack> items = new ArrayList();
      if (block == Blocks.field_150440_ba) {
         event.getDrops().clear();
         items.add(createItemStack(SPBlocks.MELON_SP));
         event.getDrops().addAll(items);
      } else if (block == Blocks.field_150423_aK) {
         event.getDrops().clear();
         items.add(createItemStack(SPBlocks.PUMPKIN_SP));
         event.getDrops().addAll(items);
      } else if (block == Blocks.field_150362_t) {
         event.getDrops().clear();
         int test = rand.nextInt(100);
         if (test < 10) {
            items.add(createItemStack(SPFoods.APPLE_SP, rand.nextInt(2)));
         }

         if (test < 20) {
            items.add(createItemStack(Blocks.field_150345_g, rand.nextInt(3)));
         }

         if (test < 50) {
            items.add(createItemStack(Items.field_151055_y, rand.nextInt(2)));
         }

         event.getDrops().addAll(items);
      }

   }

   private static ItemStack createItemStack(Item item) {
      return new ItemStack(item);
   }

   private static ItemStack createItemStack(Item item, int amount) {
      return new ItemStack(item, amount);
   }

   private static ItemStack createItemStack(Item item, int amount, int meta) {
      return new ItemStack(item, amount, meta);
   }

   private static ItemStack createItemStack(Block block) {
      return new ItemStack(Item.func_150898_a(block));
   }

   private static ItemStack createItemStack(Block block, int amount) {
      return new ItemStack(Item.func_150898_a(block), amount);
   }

   private static ItemStack createItemStack(Block block, int amount, int meta) {
      return new ItemStack(Item.func_150898_a(block), amount, meta);
   }
}
