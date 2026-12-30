package com.google.rohzek.simplefoods.food;

import com.google.rohzek.simplefoods.main.Main;
import com.google.rohzek.simplefoods.util.ConfigurationManager;
import com.google.rohzek.simplefoods.util.LogHelper;
import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;

public class FoodSpoilable extends ItemFood {
   PotionEffect[] effects = null;
   int timeBeforeMold = 0;
   boolean isCooked = false;
   int delay = 150;
   int range = 24;

   public FoodSpoilable(int hunger, float saturation, boolean isWolfFood, int time, boolean cooked, String name) {
      super(hunger, saturation, isWolfFood);
      this.func_77637_a(Main.SF_TAB);
      this.setNames(name);
      this.func_77625_d(1);
      this.func_77627_a(true);
      this.timeBeforeMold = time;
      this.isCooked = cooked;
   }

   public FoodSpoilable(int hunger, float saturation, boolean isWolfFood, int time, boolean cooked, String name, PotionEffect... effects) {
      super(hunger, saturation, isWolfFood);
      this.func_77637_a(Main.SF_TAB);
      this.setNames(name);
      this.func_77625_d(1);
      this.func_77627_a(true);
      this.effects = new PotionEffect[effects.length];

      for(int i = 0; i < effects.length; ++i) {
         this.effects[i] = effects[i];
      }

      this.timeBeforeMold = time;
      this.isCooked = cooked;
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
            if (this.isCooked) {
               player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 300, 10, true, true));
               player.func_70690_d(new PotionEffect(MobEffects.field_76443_y, 300, 10, true, true));
            } else if (!this.isCooked) {
               player.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 300, 10, true, true));
               player.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 900, 10, true, true));
            }
         } else if (condition == 1) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 30, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 900, 10, true, true));
            if (!this.isCooked) {
               player.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 300, 10, true, true));
               player.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 900, 10, true, true));
            }
         } else if (condition == 2) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 600, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 900, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 300, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76419_f, 650, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 150, 10, true, true));
            player.func_70690_d(new PotionEffect(MobEffects.field_76433_i));
            if (!this.isCooked) {
               player.func_70690_d(new PotionEffect(MobEffects.field_76438_s, 300, 10, true, true));
               player.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 900, 10, true, true));
            }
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
      int currentState = this.loadCurrentCondition(stack);
      if (Keyboard.isKeyDown(42)) {
         if ((currentState != 0 || !stack.func_77977_a().toLowerCase().contains("apple")) && (currentState != 0 || !stack.func_77977_a().toLowerCase().contains("melon")) && (currentState != 0 || !stack.func_77977_a().toLowerCase().contains("sushi"))) {
            if (currentState == 0 && this.isCooked) {
               tooltip.add(ChatFormatting.GREEN + "Fresh, cooked food is safe to eat.");
            } else if (currentState == 0 && !this.isCooked) {
               tooltip.add(ChatFormatting.RED + "Fresh, uncooked food is dangerous to eat.");
            }
         } else {
            tooltip.add(ChatFormatting.GREEN + "Fresh food is safe to eat.");
         }

         if ((currentState != 1 || !stack.func_77977_a().toLowerCase().contains("apple")) && (currentState != 1 || !stack.func_77977_a().toLowerCase().contains("melon")) && (currentState != 1 || !stack.func_77977_a().toLowerCase().contains("sushi"))) {
            if (currentState == 1 && this.isCooked) {
               tooltip.add(ChatFormatting.YELLOW + "Stale, cooked food is risky to eat.");
            } else if (currentState == 1 && !this.isCooked) {
               tooltip.add(ChatFormatting.YELLOW + "Stale, uncooked food is dangerous to eat.");
            } else if (currentState == 2) {
               tooltip.add(ChatFormatting.RED + "Moldy food is dangerous to eat.");
            }
         } else {
            tooltip.add(ChatFormatting.YELLOW + "Stale food is risky to eat.");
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
         itemStack.func_77982_d(new NBTTagCompound());
      }

   }

   public void saveDecayFactor(ItemStack itemStack, int decayFactor) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74768_a("decayFactor", decayFactor);
      } else {
         itemStack.func_77982_d(new NBTTagCompound());
      }

   }

   public void saveLastingFactor(ItemStack itemStack, int timeLast) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74768_a("timeLast", timeLast);
      } else {
         itemStack.func_77982_d(new NBTTagCompound());
      }

   }

   public void saveStoreTimeStamp(ItemStack itemStack, long storeTimestamp) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74772_a("storeTimestamp", storeTimestamp);
      } else {
         itemStack.func_77982_d(new NBTTagCompound());
      }

   }

   public void saveCurrentCondition(ItemStack itemStack, int currentCondition) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74768_a("currentCondition", currentCondition);
      } else {
         itemStack.func_77982_d(new NBTTagCompound());
      }

   }

   public void saveCookedStatus(ItemStack itemStack, boolean status) {
      NBTTagCompound saveData = itemStack.func_77978_p();
      if (saveData != null) {
         saveData.func_74757_a("cookedStatus", status);
      } else {
         itemStack.func_77982_d(new NBTTagCompound());
      }

   }

   public long loadCreationTime(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      return retrieveData != null && retrieveData.func_74764_b("creationTime") ? retrieveData.func_74763_f("creationTime") : 0L;
   }

   public int loadDecayFactor(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      return retrieveData != null && retrieveData.func_74764_b("decayFactor") ? retrieveData.func_74762_e("decayFactor") : 0;
   }

   public int loadLastingFactor(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      return retrieveData != null && retrieveData.func_74764_b("timeLast") ? retrieveData.func_74762_e("timeLast") : this.timeBeforeMold;
   }

   public long loadStoreTimeStamp(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      return retrieveData != null && retrieveData.func_74764_b("storeTimestamp") ? retrieveData.func_74763_f("storeTimestamp") : 0L;
   }

   public int loadCurrentCondition(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      return retrieveData != null && retrieveData.func_74764_b("currentCondition") ? retrieveData.func_74762_e("currentCondition") : 0;
   }

   public boolean loadCookedStatus(ItemStack itemStack) {
      NBTTagCompound retrieveData = itemStack.func_77978_p();
      return retrieveData != null && retrieveData.func_74764_b("cookedStatus") ? retrieveData.func_74767_n("cookedStatus") : false;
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
         } else if (lastRan != 0L && currentTime - lastRan >= (long)this.delay) {
            int decay = this.loadDecayFactor(itemStack);
            int ruin = this.loadLastingFactor(itemStack);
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
}
