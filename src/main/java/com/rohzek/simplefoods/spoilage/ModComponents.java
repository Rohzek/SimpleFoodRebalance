package com.rohzek.simplefoods.spoilage;

import com.rohzek.simplefoods.SimpleFoods;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModComponents {
    private static final DeferredRegister<DataComponentType<?>> COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, SimpleFoods.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<SpoilageState>> SPOILAGE =
            COMPONENTS.register("spoilage", () -> DataComponentType.<SpoilageState>builder()
                    .persistent(SpoilageState.CODEC)
                    .networkSynchronized(SpoilageState.STREAM_CODEC)
                    .build());

    private ModComponents() {
    }

    public static void register(IEventBus modBus) {
        COMPONENTS.register(modBus);
    }
}
