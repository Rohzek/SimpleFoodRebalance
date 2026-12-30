package com.google.rohzek.simplefoods.events;

import com.google.rohzek.simplefoods.util.LogHelper;
import com.google.rohzek.simplefoods.world.gen.WorldGenPumpkinSP;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent.Decorate.EventType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.Event.Result;

public class DecorateBiomeEventSP {
   @SubscribeEvent
   public static void onDecorateBiome(DecorateBiomeEvent.Decorate event) {
      World world = event.getWorld();
      BlockPos pos = event.getPos();
      DecorateBiomeEvent.Decorate.EventType type = event.getType();
      Random rand = event.getRand();
      if (type == EventType.PUMPKIN) {
         event.setResult(Result.DENY);
         LogHelper.debug("Spawning mod pumpkins");
         if (rand.nextInt(32) == 0) {
            int posX = rand.nextInt(16) + 8;
            int posZ = rand.nextInt(16) + 8;
            int posY = world.func_175645_m(pos.func_177982_a(posX, 0, posZ)).func_177956_o() * 2;
            if (posY > 0) {
               int randY = rand.nextInt(posY);
               (new WorldGenPumpkinSP()).func_180709_b(world, rand, pos.func_177982_a(posX, randY, posZ));
            }
         }
      }

   }
}
