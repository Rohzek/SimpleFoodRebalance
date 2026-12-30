package com.google.rohzek.simplefoods.food;

import com.google.rohzek.simplefoods.main.Main;
import com.google.rohzek.simplefoods.util.ConfigurationManager;
import com.google.rohzek.simplefoods.util.LogHelper;
import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemSeedFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;

public class FoodSpoilablePlantable extends ItemSeedFood {
   PotionEffect[] effects;
   int timeBeforeMold;
   boolean isCooked;
   int delay;
   int range;

   public FoodSpoilablePlantable(int hunger, float saturation, int time, String name, Block toPlant, Block toPlantOn) {
      super(hunger, saturation, toPlant, toPlantOn);
      this.effects = null;
      this.timeBeforeMold = 0;
      this.isCooked = false;
      this.delay = 150;
      this.range = 24;
      this.func_77637_a(Main.SF_TAB);
      this.setNames(name);
      this.func_77625_d(1);
      this.func_77627_a(true);
      this.timeBeforeMold = time;
      this.isCooked = true;
   }

   public FoodSpoilablePlantable(int hunger, float saturation, int time, String name, Block toPlant, Block toPlantOn, PotionEffect... effects) {
      this(time, saturation, time, name, toPlantOn, toPlantOn);
      this.effects = new PotionEffect[effects.length];

      for(int i = 0; i < effects.length; ++i) {
         this.effects[i] = effects[i];
      }

   }

   protected void func_77849_c(ItemStack stack, World worldIn, EntityPlayer player) {
      int condition = 0;
      if (!worldIn.field_72995_K) {
         if (this.effects != null) {
            for(int i = 0; i < this.effects.length; ++i) {
               player.func_70690_d(this.effects[i]);
            }
         }

         if (condition == 0) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 300, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76443_y, 300, 10, true, true));
         } else if (condition == 1) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 30, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 900, 10, true, true));
         } else if (condition == 2) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 600, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 900, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 300, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76419_f, 650, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 150, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76433_i));
         }
      }

   }

   public int func_77626_a(ItemStack item) {
      return 20;
   }

   public void func_77622_d(ItemStack itemStack, World world, EntityPlayer player) {
      int meta = this.getDamage(itemStack);
      if (meta == 0) {
         itemStack.func_77982_d(new NBTTagCompound());
         this.saveCreationTime(itemStack, world.func_82737_E());
         this.saveLastingFactor(itemStack, this.timeBeforeMold);
         this.setDamage(itemStack, meta);
         this.func_77653_i(itemStack);
      } else if (meta == 1) {
         itemStack.func_77982_d(new NBTTagCompound());
         this.saveCreationTime(itemStack, world.func_82737_E());
         this.saveDecayFactor(itemStack, this.timeBeforeMold / 2);
         this.saveLastingFactor(itemStack, this.timeBeforeMold);
         this.setDamage(itemStack, meta);
         this.func_77653_i(itemStack);
      } else if (meta >= 2) {
         itemStack.func_77982_d(new NBTTagCompound());
         this.saveCreationTime(itemStack, world.func_82737_E());
         this.saveDecayFactor(itemStack, this.timeBeforeMold);
         this.saveLastingFactor(itemStack, this.timeBeforeMold);
         this.setDamage(itemStack, meta);
         this.func_77653_i(itemStack);
      }

   }

   public void func_77663_a(ItemStack itemStack, World world, Entity player, int par4, boolean par5) {
      if (!world.field_72995_K) {
         this.updateCondition(itemStack, world.func_82737_E());
      }

   }

   public boolean onEntityItemUpdate(EntityItem entity) {
      ItemStack itemStack = entity.func_92059_d();
      World world = entity.func_130014_f_();
      long time = world.func_82737_E();
      EntityPlayer player = entity.func_130014_f_().func_72890_a(entity, (double)this.range);
      if (player != null) {
         this.updateConditionEntityItem(itemStack, time);
      }

      return false;
   }

   public String func_77653_i(ItemStack stack) {
      String name = super.func_77653_i(stack);
      String prefix = this.getDamage(stack) == 0 ? "Fresh " : (this.getDamage(stack) == 1 ? "Stale " : "Moldy ");
      return prefix + name;
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, EntityPlayer playerIn, List<String> tooltip, boolean advanced) {
      int currentState = stack.func_77952_i();
      if (Keyboard.isKeyDown(42)) {
         if (currentState == 0) {
            tooltip.add(ChatFormatting.GREEN + "Fresh food is safe to eat.");
         } else if (currentState == 1) {
            tooltip.add(ChatFormatting.YELLOW + "Stale food is risky to eat.");
         } else if (currentState == 2) {
            tooltip.add(ChatFormatting.RED + "Moldy food is dangerous to eat.");
         }
      }

   }

   private void setNames(String name) {
      this.func_77655_b(name);
      this.setRegistryName(name);
   }

   public void saveCreationTime(ItemStack itemStack, long creationTime) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74772_a("creationTime", creationTime);
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         saveData = new NBTTagCompound();
         saveData.func_74772_a("creationTime", creationTime);
         itemStack.func_77982_d(saveData);
      }

   }

   public void saveDecayFactor(ItemStack itemStack, int decayFactor) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74768_a("decayFactor", decayFactor);
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         saveData = new NBTTagCompound();
         saveData.func_74768_a("decayFactor", decayFactor);
         itemStack.func_77982_d(saveData);
      }

   }

   public void saveLastingFactor(ItemStack itemStack, int timeLast) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74768_a("timeLast", timeLast);
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         saveData = new NBTTagCompound();
         saveData.func_74768_a("timeLast", timeLast);
         itemStack.func_77982_d(saveData);
      }

   }

   public void saveStoreTimeStamp(ItemStack itemStack, long storeTimestamp) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74772_a("storeTimestamp", storeTimestamp);
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         saveData = new NBTTagCompound();
         saveData.func_74772_a("storeTimestamp", storeTimestamp);
         itemStack.func_77982_d(saveData);
      }

   }

   public void saveCurrentCondition(ItemStack itemStack, int currentCondition) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74768_a("currentCondition", currentCondition);
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         saveData = new NBTTagCompound();
         saveData.func_74768_a("currentCondition", currentCondition);
         itemStack.func_77982_d(saveData);
      }

   }

   public void saveCookedStatus(ItemStack itemStack, boolean status) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74757_a("cookedStatus", status);
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         saveData = new NBTTagCompound();
         saveData.func_74757_a("cookedStatus", status);
         itemStack.func_77982_d(saveData);
      }

   }

   public long loadCreationTime(ItemStack itemStack, long currentTime) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      if (retrieveData != null && retrieveData.func_74764_b("creationTime")) {
         return retrieveData.func_74763_f("creationTime");
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         this.saveCreationTime(itemStack, currentTime);
         return this.loadCreationTime(itemStack, currentTime);
      }
   }

   public int loadDecayFactor(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      if (retrieveData != null && retrieveData.func_74764_b("decayFactor")) {
         return retrieveData.func_74762_e("decayFactor");
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         this.saveDecayFactor(itemStack, 0);
         return this.loadDecayFactor(itemStack);
      }
   }

   public int loadLastingFactor(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      if (retrieveData != null && retrieveData.func_74764_b("timeLast")) {
         return retrieveData.func_74762_e("timeLast");
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         this.saveLastingFactor(itemStack, this.timeBeforeMold);
         return this.loadLastingFactor(itemStack);
      }
   }

   public long loadStoreTimeStamp(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      if (retrieveData != null && retrieveData.func_74764_b("storeTimestamp")) {
         return retrieveData.func_74763_f("storeTimestamp");
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         this.saveStoreTimeStamp(itemStack, 0L);
         return this.loadStoreTimeStamp(itemStack);
      }
   }

   public int loadCurrentCondition(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      if (retrieveData != null && retrieveData.func_74764_b("currentCondition")) {
         return retrieveData.func_74762_e("currentCondition");
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         this.saveCurrentCondition(itemStack, 0);
         return this.loadCurrentCondition(itemStack);
      }
   }

   public boolean loadCookedStatus(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      if (retrieveData != null && retrieveData.func_74764_b("cookedStatus")) {
         return retrieveData.func_74767_n("cookedStatus");
      } else {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("NBT Data, needs to be fixed.");
         this.saveCookedStatus(itemStack, this.isCooked);
         return this.loadCookedStatus(itemStack);
      }
   }

   public void updateConditionEntityItem(ItemStack itemStack, long time) {
      if (ConfigurationManager.foodSpoils && this.loadCurrentCondition(itemStack) != 2) {
         long lastRan = this.loadStoreTimeStamp(itemStack);
         if (lastRan == 0L) {
            int decay = this.loadDecayFactor(itemStack);
            int ruin = this.loadLastingFactor(itemStack);
            ++decay;
            LogHelper.debug("Decaying food on ground:" + decay);
            LogHelper.debug("Will last for: " + (ruin - decay) / 20 / 60 + " more minutes");
            this.saveDecayFactor(itemStack, decay);
            this.saveStoreTimeStamp(itemStack, time);
            if (decay >= ruin / 2) {
               this.saveCurrentCondition(itemStack, 1);
               this.func_77653_i(itemStack);
               this.setDamage(itemStack, 1);
            }

            if (decay >= ruin) {
               this.saveCurrentCondition(itemStack, 2);
               this.func_77653_i(itemStack);
               this.setDamage(itemStack, 2);
            }
         } else if (lastRan != 0L && time - lastRan >= (long)this.delay) {
            int decay = this.loadDecayFactor(itemStack);
            int ruin = this.loadLastingFactor(itemStack);
            decay = (int)((long)decay + (time - lastRan));
            LogHelper.debug("Decaying food on ground:" + decay);
            LogHelper.debug("Will last for: " + (ruin - decay) / 20 / 60 + " more minutes");
            this.saveDecayFactor(itemStack, decay);
            this.saveStoreTimeStamp(itemStack, time);
            if (decay >= ruin / 2) {
               this.saveCurrentCondition(itemStack, 1);
               this.func_77653_i(itemStack);
               this.setDamage(itemStack, 1);
            }

            if (decay >= ruin) {
               this.saveCurrentCondition(itemStack, 2);
               this.func_77653_i(itemStack);
               this.setDamage(itemStack, 2);
            }
         }
      }

   }

   public void updateCondition(ItemStack itemStack, long currentTime) {
      if (ConfigurationManager.foodSpoils && this.loadCurrentCondition(itemStack) != 2) {
         long lastRan = this.loadStoreTimeStamp(itemStack);
         if (lastRan == 0L) {
            int decay = this.loadDecayFactor(itemStack);
            int ruin = this.loadLastingFactor(itemStack);
            this.fixCreativeMode(itemStack);
            ++decay;
            LogHelper.debug("Decaying food in pocket:" + decay);
            this.saveDecayFactor(itemStack, decay);
            this.saveStoreTimeStamp(itemStack, currentTime);
            if (decay >= ruin / 2) {
               this.saveCurrentCondition(itemStack, 1);
               this.func_77653_i(itemStack);
               this.setDamage(itemStack, 1);
            }

            if (decay >= ruin) {
               this.saveCurrentCondition(itemStack, 2);
               this.func_77653_i(itemStack);
               this.setDamage(itemStack, 2);
            }
         } else if (lastRan != 0L && currentTime - lastRan >= 150L) {
            int decay = this.loadDecayFactor(itemStack);
            int ruin = this.loadLastingFactor(itemStack);
            this.fixCreativeMode(itemStack);
            decay = (int)((long)decay + (currentTime - lastRan));
            LogHelper.debug("Decaying food in pocket:" + decay);
            LogHelper.debug("Will last for: " + (ruin - decay) / 20 / 60 + " more minutes");
            this.saveDecayFactor(itemStack, decay);
            this.saveStoreTimeStamp(itemStack, currentTime);
            if (decay >= ruin) {
               LogHelper.debug("Food is moldy");
               this.saveCurrentCondition(itemStack, 2);
               this.func_77653_i(itemStack);
               this.setDamage(itemStack, 2);
            } else if (decay >= ruin / 2) {
               LogHelper.debug("Food is stale");
               this.saveCurrentCondition(itemStack, 1);
               this.func_77653_i(itemStack);
               this.setDamage(itemStack, 1);
            } else {
               LogHelper.debug("Food is still fresh");
            }
         }
      }

   }

   private void fixCreativeMode(ItemStack itemStack) {
      NBTTagCompound data = itemStack.func_77978_p();
      if (this.loadDecayFactor(itemStack) == 0) {
         LogHelper.debug(itemStack.func_82833_r() + " was spawned in.");
         LogHelper.debug("Last Factor is 0, needs to be fixed.");
         this.saveLastingFactor(itemStack, this.timeBeforeMold);
      }

   }
}
