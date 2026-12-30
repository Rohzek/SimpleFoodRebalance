package com.google.rohzek.simplefoods.creativetabs;

import java.util.Collections;
import java.util.Comparator;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class SPTab extends CreativeTabs {
   private ItemStack iconItem;
   private ItemSorter itemSorter = new ItemSorter();

   public SPTab(String label, Item item) {
      super(label);
      this.iconItem = new ItemStack(item);
   }

   public SPTab(String label, Block block) {
      super(label);
      this.iconItem = new ItemStack(block);
   }

   public ItemStack func_78016_d() {
      return this.iconItem;
   }

   public void func_78018_a(NonNullList<ItemStack> items) {
      super.func_78018_a(items);
      Collections.sort(items, this.itemSorter);
   }

   private static class ItemSorter implements Comparator<ItemStack> {
      private ItemSorter() {
      }

      public int compare(ItemStack o1, ItemStack o2) {
         Item item1 = o1.func_77973_b();
         Item item2 = o2.func_77973_b();
         if (item1 instanceof ItemBlock && !(item2 instanceof ItemBlock)) {
            return -1;
         } else if (item2 instanceof ItemBlock && !(item1 instanceof ItemBlock)) {
            return 1;
         } else {
            String displayName1 = o1.func_82833_r();
            String displayName2 = o2.func_82833_r();
            int result = displayName1.compareToIgnoreCase(displayName2);
            return result;
         }
      }
   }
}
