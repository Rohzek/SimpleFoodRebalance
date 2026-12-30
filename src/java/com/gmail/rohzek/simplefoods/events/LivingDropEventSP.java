package com.google.rohzek.simplefoods.events;

import com.google.rohzek.simplefoods.food.SPFoods;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityMule;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@EventBusSubscriber
public class LivingDropEventSP {
   @SubscribeEvent
   public static void onLivingDrop(LivingDropsEvent event) {
      Random rand = new Random();
      Entity entity = event.getEntity();
      World world = entity.func_130014_f_();
      BlockPos pos = entity.func_180425_c();
      if (entity instanceof EntityChicken) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.CHICKEN_COOKED_SP);
            items.add(item);
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.CHICKEN_SP);
            items.add(item);
         }

         EntityItem item1 = createEntityItem(world, pos, Items.field_151008_G, 6);
         items.add(item1);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityCow) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.BEEF_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 45)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.BEEF_COOKED_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 25)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.BEEF_COOKED_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.BEEF_COOKED_SP, 1, 1);
               items.add(item3);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.BEEF_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 45)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.BEEF_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 25)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.BEEF_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.BEEF_SP, 1, 1);
               items.add(item3);
            }
         }

         EntityItem item4 = createEntityItem(world, pos, Items.field_151116_aA, 4);
         items.add(item4);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityDonkey) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item3);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item3);
            }
         }

         EntityItem item4 = createEntityItem(world, pos, Items.field_151116_aA, 3);
         items.add(item4);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityEnderman) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.ANDR_MEAT_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 20)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.ANDR_MEAT_COOKED_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.ANDR_MEAT_COOKED_SP, 1, 1);
               items.add(item2);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.ANDR_MEAT_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 20)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.ANDR_MEAT_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.ANDR_MEAT_SP, 1, 1);
               items.add(item2);
            }
         }

         EntityItem item5 = createEntityItem(world, pos, Items.field_151079_bi, 4);
         items.add(item5);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityHorse) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item3);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item3);
            }
         }

         EntityItem item11 = createEntityItem(world, pos, Items.field_151116_aA, 3);
         items.add(item11);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityMule) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_COOKED_SP, 1, 1);
               items.add(item3);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.HORSE_BEEF_SP, 1, 1);
               items.add(item3);
            }
         }

         EntityItem item11 = createEntityItem(world, pos, Items.field_151116_aA, 3);
         items.add(item11);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityMooshroom) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.BEEF_COOKED_SP, 1, 1);
            items.add(item);
            EntityItem item2 = createEntityItem(world, pos, SPFoods.MUSHROOM_RED_GRILLED, 1);
            items.add(item2);
            if (chanceSpawn(rand, 40)) {
               EntityItem item10 = createEntityItem(world, pos, SPFoods.BEEF_COOKED_SP, 1, 1);
               items.add(item10);
               EntityItem item15 = createEntityItem(world, pos, SPFoods.MUSHROOM_RED_GRILLED, 1);
               items.add(item15);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item20 = createEntityItem(world, pos, SPFoods.BEEF_COOKED_SP, 1, 1);
               items.add(item20);
               EntityItem item25 = createEntityItem(world, pos, SPFoods.MUSHROOM_RED_GRILLED, 1);
               items.add(item25);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item30 = createEntityItem(world, pos, SPFoods.BEEF_COOKED_SP, 1, 1);
               items.add(item30);
               EntityItem item35 = createEntityItem(world, pos, SPFoods.MUSHROOM_RED_GRILLED, 1);
               items.add(item35);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.BEEF_SP, 1, 4);
            items.add(item);
            EntityItem item2 = createEntityItem(world, pos, Item.func_150898_a(Blocks.field_150337_Q), 1);
            items.add(item2);
            if (chanceSpawn(rand, 40)) {
               EntityItem item10 = createEntityItem(world, pos, SPFoods.BEEF_SP, 1, 1);
               items.add(item10);
               EntityItem item15 = createEntityItem(world, pos, Item.func_150898_a(Blocks.field_150337_Q), 1);
               items.add(item15);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item20 = createEntityItem(world, pos, SPFoods.BEEF_SP, 1, 1);
               items.add(item20);
               EntityItem item25 = createEntityItem(world, pos, Item.func_150898_a(Blocks.field_150337_Q), 1);
               items.add(item25);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item30 = createEntityItem(world, pos, SPFoods.BEEF_SP, 1, 1);
               items.add(item30);
               EntityItem item35 = createEntityItem(world, pos, Item.func_150898_a(Blocks.field_150337_Q), 1);
               items.add(item35);
            }
         }

         EntityItem item11 = createEntityItem(world, pos, Items.field_151116_aA, 3);
         items.add(item11);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityPig) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.PORK_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.PORK_COOKED_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.PORK_COOKED_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.PORK_COOKED_SP, 1, 1);
               items.add(item3);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.PORK_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.PORK_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.PORK_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.PORK_SP, 1, 1);
               items.add(item3);
            }
         }

         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityRabbit) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.RABBIT_COOKED_SP);
            items.add(item);
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.RABBIT_SP);
            items.add(item);
         }

         EntityItem item2 = createEntityItem(world, pos, Items.field_179555_bs, 3);
         items.add(item2);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntitySheep) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.MUTTON_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.MUTTON_COOKED_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.MUTTON_COOKED_SP, 1, 1);
               items.add(item3);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item4 = createEntityItem(world, pos, SPFoods.MUTTON_COOKED_SP, 1, 1);
               items.add(item4);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.MUTTON_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 40)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.MUTTON_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.MUTTON_SP, 1, 1);
               items.add(item3);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item4 = createEntityItem(world, pos, SPFoods.MUTTON_SP, 1, 1);
               items.add(item4);
            }
         }

         EntitySheep ent = (EntitySheep)entity;
         EnumDyeColor color = ent.func_175509_cj();
         int woolColor = color.func_176765_a();
         if (!ent.func_70892_o()) {
            EntityItem item9 = createEntityItem(world, pos, woolColor, Item.func_150898_a(Blocks.field_150325_L), 1, 3);
            items.add(item9);
         }

         event.getDrops().addAll(items);
      }

      if (entity instanceof EntitySquid) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.CALAMARI_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 90)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.CALAMARI_COOKED_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 70)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.CALAMARI_COOKED_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 50)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.CALAMARI_COOKED_SP, 1, 1);
               items.add(item3);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item4 = createEntityItem(world, pos, SPFoods.CALAMARI_COOKED_SP, 1, 1);
               items.add(item4);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item5 = createEntityItem(world, pos, SPFoods.CALAMARI_COOKED_SP, 1, 1);
               items.add(item5);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.CALAMARI_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 90)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.CALAMARI_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 70)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.CALAMARI_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 50)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.CALAMARI_SP, 1, 1);
               items.add(item3);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item4 = createEntityItem(world, pos, SPFoods.CALAMARI_SP, 1, 1);
               items.add(item4);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item5 = createEntityItem(world, pos, SPFoods.CALAMARI_SP, 1, 1);
               items.add(item5);
            }
         }

         EntityItem item6 = createEntityItem(world, pos, Items.field_151100_aR);
         items.add(item6);
         event.getDrops().addAll(items);
      }

      if (entity instanceof EntityVillager) {
         event.getDrops().clear();
         List<EntityItem> items = new ArrayList();
         if (entity.func_70027_ad()) {
            EntityItem item = createEntityItem(world, pos, SPFoods.LONG_PORK_COOKED_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 90)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.LONG_PORK_COOKED_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 70)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.LONG_PORK_COOKED_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 50)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.LONG_PORK_COOKED_SP, 1, 1);
               items.add(item3);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item4 = createEntityItem(world, pos, SPFoods.LONG_PORK_COOKED_SP, 1, 1);
               items.add(item4);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item5 = createEntityItem(world, pos, SPFoods.LONG_PORK_COOKED_SP, 1, 1);
               items.add(item5);
            }
         } else {
            EntityItem item = createEntityItem(world, pos, SPFoods.LONG_PORK_SP, 1, 1);
            items.add(item);
            if (chanceSpawn(rand, 90)) {
               EntityItem item1 = createEntityItem(world, pos, SPFoods.LONG_PORK_SP, 1, 1);
               items.add(item1);
            }

            if (chanceSpawn(rand, 70)) {
               EntityItem item2 = createEntityItem(world, pos, SPFoods.LONG_PORK_SP, 1, 1);
               items.add(item2);
            }

            if (chanceSpawn(rand, 50)) {
               EntityItem item3 = createEntityItem(world, pos, SPFoods.LONG_PORK_SP, 1, 1);
               items.add(item3);
            }

            if (chanceSpawn(rand, 20)) {
               EntityItem item4 = createEntityItem(world, pos, SPFoods.LONG_PORK_SP, 1, 1);
               items.add(item4);
            }

            if (chanceSpawn(rand, 10)) {
               EntityItem item5 = createEntityItem(world, pos, SPFoods.LONG_PORK_SP, 1, 1);
               items.add(item5);
            }
         }

         EntityItem item6 = createEntityItem(world, pos, Items.field_151166_bC, 11);
         items.add(item6);
         event.getDrops().addAll(items);
      }

   }

   private static boolean chanceSpawn(Random rand, int chance) {
      int spawn = rand.nextInt(100);
      return spawn <= chance;
   }

   private static EntityItem createEntityItem(World world, BlockPos pos, Item item) {
      return new EntityItem(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack(item));
   }

   private static EntityItem createEntityItem(World world, BlockPos pos, int meta, Item item) {
      return new EntityItem(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack(item, 1, meta));
   }

   private static EntityItem createEntityItem(World world, BlockPos pos, int meta, Item item, int amount) {
      Random rand = new Random();
      return new EntityItem(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack(item, rand.nextInt(amount), meta));
   }

   private static EntityItem createEntityItem(World world, BlockPos pos, int meta, Item item, int min, int max) {
      Random rand = new Random();
      return new EntityItem(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack(item, min + rand.nextInt(max), meta));
   }

   private static EntityItem createEntityItem(World world, BlockPos pos, Item item, int amount) {
      Random rand = new Random();
      return new EntityItem(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack(item, rand.nextInt(amount)));
   }

   private static EntityItem createEntityItem(World world, BlockPos pos, Item item, int amtMin, int amtMax) {
      Random rand = new Random();
      return new EntityItem(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack(item, amtMin + rand.nextInt(amtMax)));
   }

   private static EntityItem createEntityItem(World world, BlockPos pos, ItemStack stack) {
      new Random();
      return new EntityItem(world, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), stack);
   }
}
