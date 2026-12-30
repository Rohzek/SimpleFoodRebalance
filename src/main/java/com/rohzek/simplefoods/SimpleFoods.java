package com.rohzek.simplefoods;

import com.rohzek.simplefoods.client.ClientEvents;
import com.rohzek.simplefoods.content.ModBlocks;
import com.rohzek.simplefoods.content.ModCreativeTabs;
import com.rohzek.simplefoods.content.ModItems;
import com.rohzek.simplefoods.compat.FridgeCompat;
import com.rohzek.simplefoods.event.CommonEvents;
import com.rohzek.simplefoods.loot.ModLootModifiers;
import com.rohzek.simplefoods.spoilage.ModComponents;
import com.rohzek.simplefoods.spoilage.SpoilageData;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;

@Mod(SimpleFoods.MOD_ID)
public class SimpleFoods {
    public static final String MOD_ID = "simplefoods";

    public SimpleFoods(IEventBus modBus, ModContainer container) {
        ModItems.register(modBus);
        ModBlocks.register(modBus);
        ModComponents.register(modBus);
        ModCreativeTabs.register(modBus);
        ModLootModifiers.register(modBus);

        container.registerConfig(ModConfig.Type.COMMON, SFConfig.SPEC, "simplefoods-common.toml");

        modBus.addListener(this::onCommonSetup);
        NeoForge.EVENT_BUS.register(CommonEvents.class);
        NeoForge.EVENT_BUS.register(FridgeCompat.class);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            ClientEvents.register(modBus);
        }
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(SpoilageData::init);
    }
}
