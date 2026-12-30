package com.google.rohzek.simplefoods.blocks;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.IForgeRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;

@ObjectHolder("simplefoods")
public class SPBlocks {
   public static final Block MELON_SP = new SPMelon("melonSP");
   public static final Block PUMPKIN_SP = new SPPumpkin("pumpkinSP");
   public static final Block PUMPKIN_FACE_SP = new SPPumpkinFace("pumpkinFaceSP");
   public static final Block PUMPKIN_FACE_LIT_SP = new SPPumpkinFaceLit("pumpkinFaceLitSP");
   public static final Block SALT_ORE_SP = new SPOres("saltOreSP");

   public static void registerRenders() {
      registerRender(Item.func_150898_a(MELON_SP));
      registerRender(Item.func_150898_a(PUMPKIN_SP));
      registerRender(Item.func_150898_a(PUMPKIN_FACE_SP));
      registerRender(Item.func_150898_a(PUMPKIN_FACE_LIT_SP));
      registerRender(Item.func_150898_a(SALT_ORE_SP));
   }

   public static void registerRender(Item item) {
      ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
   }

   public static void registerTileEntities() {
   }

   private static void registerTileEntity(Class<? extends TileEntity> tileEntityClass, String name) {
      GameRegistry.registerTileEntity(tileEntityClass, "simplefoods:" + name);
   }

   private static void registerTileEntity(Class<? extends TileEntity> tileEntityClass, String name, String legacyName) {
      GameRegistry.registerTileEntityWithAlternatives(tileEntityClass, "simplefoods:" + name, new String[]{"simplefoods:" + legacyName});
   }

   @EventBusSubscriber
   public static class RegistrationHandler {
      public static final Set<ItemBlock> ITEM_BLOCKS = new HashSet();

      @SubscribeEvent
      public static void registerBlocks(RegistryEvent.Register<Block> event) {
         IForgeRegistry<Block> registry = event.getRegistry();
         Block[] blocks = new Block[]{SPBlocks.MELON_SP, SPBlocks.PUMPKIN_SP, SPBlocks.PUMPKIN_FACE_SP, SPBlocks.PUMPKIN_FACE_LIT_SP, SPBlocks.SALT_ORE_SP};
         registry.registerAll(blocks);
      }

      @SubscribeEvent
      public static void registerItemBlocks(RegistryEvent.Register<Item> event) {
         ItemBlock[] items = new ItemBlock[]{new ItemBlock(SPBlocks.MELON_SP), new ItemBlock(SPBlocks.PUMPKIN_SP), new ItemBlock(SPBlocks.PUMPKIN_FACE_SP), new ItemBlock(SPBlocks.PUMPKIN_FACE_LIT_SP), new ItemBlock(SPBlocks.SALT_ORE_SP)};
         IForgeRegistry<Item> registry = event.getRegistry();

         for(ItemBlock item : items) {
            registry.register(item.setRegistryName(item.func_179223_d().getRegistryName()));
            ITEM_BLOCKS.add(item);
         }

      }
   }
}
