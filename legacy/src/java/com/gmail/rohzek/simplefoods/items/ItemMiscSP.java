package com.google.rohzek.simplefoods.items;

import net.minecraft.item.Item;

public class ItemMiscSP extends Item {
   public ItemMiscSP(String names) {
      this.setNames(names);
   }

   private void setNames(String name) {
      this.func_77655_b(name);
      this.setRegistryName(name);
   }
}
