package com.google.rohzek.simplefoods.events;

import com.google.rohzek.simplefoods.compatibility.CheckForMods;
import com.google.rohzek.simplefoods.food.FoodSpoilable;
import com.google.rohzek.simplefoods.food.FoodSpoilablePlantable;
import com.google.rohzek.simplefoods.food.NonFoodSpoilable;
import com.google.rohzek.simplefoods.util.LogHelper;
import com.mrcrayfish.furniture.tileentity.TileEntityFridge;
import com.mrcrayfish.furniture.tileentity.TileEntityFurniture;
import net.blay09.mods.cookingforblockheads.tile.TileFridge;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryEnderChest;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntityShulkerBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Optional.Method;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.items.IItemHandler;

@EventBusSubscriber
public class OpenChestEvent {
   @SubscribeEvent
   public static void playerInteractEvent(PlayerInteractEvent event) {
      BlockPos pos = event.getPos();
      World world = event.getWorld();
      TileEntity te = world.func_175625_s(pos);
      if (!world.field_72995_K) {
         if (te instanceof TileEntityChest) {
            LogHelper.debug("Opened a chest.");
            TileEntityChest chest = (TileEntityChest)te;
            checkTileEntity(chest, world);
         } else if (te instanceof TileEntityDispenser) {
            LogHelper.debug("Opened a Dropper.");
            TileEntityDispenser dispenser = (TileEntityDispenser)te;
            checkTileEntity(dispenser, world);
         } else if (te instanceof TileEntityDropper) {
            LogHelper.debug("Opened a Dropper.");
            TileEntityDropper dropper = (TileEntityDropper)te;
            checkTileEntity(dropper, world);
         } else if (te instanceof TileEntityEnderChest) {
            EntityPlayer player = event.getEntityPlayer();
            LogHelper.debug("Opened an ender chest.");
            checkTileEntity(player, world);
         } else if (te instanceof TileEntityFurnace) {
            LogHelper.debug("Opened a Furnace.");
            TileEntityFurnace furnace = (TileEntityFurnace)te;
            checkTileEntity(furnace, world);
         } else if (te instanceof TileEntityHopper) {
            LogHelper.debug("Opened a hopper.");
            TileEntityHopper hopper = (TileEntityHopper)te;
            checkTileEntity(hopper, world);
         } else if (te instanceof TileEntityShulkerBox) {
            LogHelper.debug("Opened a Shulker box.");
            TileEntityShulkerBox shulker = (TileEntityShulkerBox)te;
            checkTileEntity(shulker, world);
         } else if (CheckForMods.check("cfm")) {
            checkForCrayfish(te, world);
         } else if (CheckForMods.check("cookingforblockheads")) {
            checkForBlockhead(te, world);
         }
      }

   }

   private static void checkTileEntity(TileEntityChest chest, World world) {
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < chest.func_70302_i_(); ++i) {
         ItemStack stack = chest.func_70301_a(i);
         if (stack != null) {
            LogHelper.debug(stack.func_82833_r());
            checkItem(stack, world);
         }
      }

   }

   private static void checkTileEntity(EntityPlayer player, World world) {
      InventoryEnderChest chest = player.func_71005_bN();
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < chest.func_70302_i_(); ++i) {
         ItemStack stack = chest.func_70301_a(i);
         if (stack != null) {
            LogHelper.debug(stack.func_82833_r());
            checkItem(stack, world);
         }
      }

   }

   private static void checkTileEntity(TileEntityFurnace furnace, World world) {
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < furnace.func_70302_i_(); ++i) {
         ItemStack stack = furnace.func_70301_a(i);
         if (stack != null) {
            LogHelper.debug(stack.func_82833_r());
            checkItem(stack, world);
         }
      }

   }

   private static void checkTileEntity(TileEntityDropper dropper, World world) {
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < dropper.func_70302_i_(); ++i) {
         ItemStack stack = dropper.func_70301_a(i);
         if (stack != null) {
            LogHelper.debug(stack.func_82833_r());
            checkItem(stack, world);
         }
      }

   }

   private static void checkTileEntity(TileEntityDispenser dispenser, World world) {
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < dispenser.func_70302_i_(); ++i) {
         ItemStack stack = dispenser.func_70301_a(i);
         if (stack != null) {
            LogHelper.debug(stack.func_82833_r());
            checkItem(stack, world);
         }
      }

   }

   private static void checkTileEntity(TileEntityShulkerBox box, World world) {
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < box.func_70302_i_(); ++i) {
         ItemStack stack = box.func_70301_a(i);
         if (stack != null) {
            LogHelper.debug(stack.func_82833_r());
            checkItem(stack, world);
         }
      }

   }

   private static void checkTileEntity(TileEntityHopper hopper, World world) {
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < hopper.func_70302_i_(); ++i) {
         ItemStack stack = hopper.func_70301_a(i);
         if (stack != null) {
            LogHelper.debug(stack.func_82833_r());
            checkItem(stack, world);
         }
      }

   }

   private static void checkItem(ItemStack stack, World world) {
      Item item = stack.func_77973_b();
      if (item instanceof FoodSpoilable || item instanceof FoodSpoilablePlantable || item instanceof NonFoodSpoilable) {
         decayItem(stack, world);
      }

   }

   private static void decayItem(ItemStack item, World world) {
      LogHelper.debug("Found a spoilable: " + item.func_82833_r());
      NBTTagCompound data = item.func_77978_p();
      int lastingTime = data.func_74762_e("timeLast");
      int decayFactor = data.func_74762_e("decayFactor");
      long storeTime = data.func_74763_f("storeTimestamp");
      long currentTime = world.func_82737_E();
      int sitTime = (int)(currentTime - storeTime);
      decayFactor += sitTime;
      data.func_74768_a("decayFactor", decayFactor);
      decayFactor = data.func_74762_e("decayFactor");
      data.func_74772_a("storeTimestamp", currentTime);
      LogHelper.debug(item.func_82833_r() + " decay time is " + decayFactor + "/" + lastingTime);
      if (decayFactor > lastingTime) {
         LogHelper.debug(item.func_82833_r() + " should be moldy.");
         item.func_77964_b(2);
      } else if (decayFactor > lastingTime / 2) {
         LogHelper.debug(item.func_82833_r() + " should be stale.");
         item.func_77964_b(1);
      } else {
         LogHelper.debug(item.func_82833_r() + " should be fresh.");
      }

   }

   @Method(
      modid = "cfm"
   )
   public static void checkForCrayfish(TileEntity te, World world) {
      if (te instanceof TileEntityFridge) {
         LogHelper.debug("Opened a crayfish fridge.");
         crayfishFridge(te, world);
      }

   }

   @Method(
      modid = "cfm"
   )
   public static void crayfishFridge(TileEntity te, World world) {
      TileEntityFurniture fr = (TileEntityFurniture)te;
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < fr.func_70302_i_(); ++i) {
         ItemStack stack = fr.func_70301_a(i);
         if (stack != null) {
            Item item = stack.func_77973_b();
            if (item instanceof FoodSpoilable || item instanceof FoodSpoilablePlantable || item instanceof NonFoodSpoilable) {
               LogHelper.debug("Found a spoilable: " + stack.func_82833_r());
               saveItem(stack, world);
            }
         }
      }

   }

   @Method(
      modid = "cookingforblockheads"
   )
   public static void checkForBlockhead(TileEntity te, World world) {
      if (te instanceof TileFridge) {
         LogHelper.debug("Opened a blockhead fridge.");
         blockheadFridge(te, world);
      }

   }

   @Method(
      modid = "cookingforblockheads"
   )
   public static void blockheadFridge(TileEntity te, World world) {
      TileFridge fr = (TileFridge)te;
      IItemHandler itemHandler = fr.getItemHandler();
      LogHelper.debug("Looking at inventory:");

      for(int i = 0; i < itemHandler.getSlots(); ++i) {
         ItemStack stack = itemHandler.getStackInSlot(i);
         Item item = stack.func_77973_b();
         if (item instanceof FoodSpoilable || item instanceof FoodSpoilablePlantable || item instanceof NonFoodSpoilable) {
            LogHelper.debug("Found a spoilable: " + stack.func_82833_r());
            saveItem(stack, world);
         }
      }

   }

   public static void saveItem(ItemStack item, World world) {
      long currentTime = world.func_82737_E();
      NBTTagCompound data = item.func_77978_p();
      data.func_74772_a("storeTimestamp", currentTime);
   }
}
