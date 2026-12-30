package com.rohzek.simplefoods.content;

import com.rohzek.simplefoods.SimpleFoods;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SimpleFoods.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.simplefoods"))
                    .icon(() -> ModItems.SALTED_BEEF.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(ModItems.ANDR_MEAT.get());
                        output.accept(ModItems.COOKED_ANDR_MEAT.get());
                        output.accept(ModItems.CALAMARI.get());
                        output.accept(ModItems.COOKED_CALAMARI.get());
                        output.accept(ModItems.HORSE_BEEF.get());
                        output.accept(ModItems.COOKED_HORSE_BEEF.get());
                        output.accept(ModItems.LONG_PORK.get());
                        output.accept(ModItems.COOKED_LONG_PORK.get());
                        output.accept(ModItems.STEAMED_CARROT.get());
                        output.accept(ModItems.POACHED_EGG.get());
                        output.accept(ModItems.GRILLED_BROWN_MUSHROOM.get());
                        output.accept(ModItems.GRILLED_RED_MUSHROOM.get());
                        output.accept(ModItems.COOKED_RICE.get());
                        output.accept(ModItems.SUSHI.get());
                        output.accept(ModItems.SUSHI_TROPICAL_FISH.get());
                        output.accept(ModItems.SUSHI_PUFFERFISH.get());
                        output.accept(ModItems.SUSHI_SALMON.get());
                        output.accept(ModItems.BEEF_STEW.get());
                        output.accept(ModItems.CHICKEN_DUMPLINGS.get());
                        output.accept(ModItems.PUMPKIN_PUREE.get());
                        output.accept(ModItems.SALTED_BEEF.get());
                        output.accept(ModItems.SALTED_PORK.get());
                        output.accept(ModItems.SALTED_MUTTON.get());
                        output.accept(ModItems.SALTED_CHICKEN.get());
                        output.accept(ModItems.SALTED_COD.get());
                        output.accept(ModItems.SALTED_SALMON.get());
                        output.accept(ModItems.SALTED_HORSE_BEEF.get());
                        output.accept(ModItems.SALTED_ANDR_MEAT.get());
                        output.accept(ModItems.SALTED_LONG_PORK.get());
                        output.accept(ModItems.FLOUR.get());
                        output.accept(ModItems.SALT.get());
                        output.accept(ModBlocks.SALT_ORE.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }

    public static void register(IEventBus modBus) {
        TABS.register(modBus);
    }
}
