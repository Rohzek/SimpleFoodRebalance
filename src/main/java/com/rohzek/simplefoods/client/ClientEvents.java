package com.rohzek.simplefoods.client;

import com.rohzek.simplefoods.SimpleFoods;
import com.rohzek.simplefoods.spoilage.Spoilage;
import com.rohzek.simplefoods.spoilage.SpoilageData;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

/** Client-only: item-model predicate and tooltips. Loaded only on the client dist. */
public final class ClientEvents {
    private ClientEvents() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener(ClientEvents::onClientSetup);
        NeoForge.EVENT_BUS.addListener(ClientEvents::onTooltip);
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            SpoilageData.init();
            ResourceLocation predicateId = ResourceLocation.fromNamespaceAndPath(SimpleFoods.MOD_ID, "spoilage");
            for (Item item : SpoilageData.spoilableItems()) {
                ItemProperties.register(item, predicateId, (stack, level, entity, seed) -> {
                    Level lvl = level != null ? level
                            : entity != null ? entity.level()
                            : Minecraft.getInstance().level;
                    if (lvl == null) {
                        return 0.0f;
                    }
                    return Spoilage.predicateValue(stack, lvl.getGameTime());
                });
            }
        });
    }

    private static void onTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        Level level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        if (SpoilageData.preservedItem(stack.getItem()) && isModOrTrackedPreserved(stack)) {
            event.getToolTip().add(Component.translatable("tooltip.simplefoods.preserved")
                    .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
            return;
        }
        Spoilage.Condition condition = Spoilage.condition(stack, level.getGameTime());
        if (condition == Spoilage.Condition.NONE) {
            return;
        }
        ChatFormatting color = switch (condition) {
            case FRESH -> ChatFormatting.GREEN;
            case STALE -> ChatFormatting.YELLOW;
            case MOLDY -> ChatFormatting.RED;
            case NONE -> ChatFormatting.GRAY;
        };
        String key = switch (condition) {
            case FRESH -> "tooltip.simplefoods.fresh";
            case STALE -> "tooltip.simplefoods.stale";
            case MOLDY -> "tooltip.simplefoods.moldy";
            case NONE -> "";
        };
        Component line = Component.translatable(key).withStyle(color);
        long remaining = Spoilage.ticksRemaining(stack, level.getGameTime());
        if (condition != Spoilage.Condition.MOLDY && remaining != Long.MAX_VALUE) {
            line = line.copy().append(" ").append(Component.translatable(
                            "tooltip.simplefoods.remaining", formatRemaining(remaining))
                    .withStyle(ChatFormatting.GRAY));
        }
        event.getToolTip().add(line);

        if (event.getFlags().hasShiftDown()) {
            SpoilageData.Info info = SpoilageData.info(stack.getItem());
            if (info != null) {
                String detail = info.safeRaw() || info.cooked()
                        ? "tooltip.simplefoods.detail.safe"
                        : "tooltip.simplefoods.detail.raw";
                if (condition == Spoilage.Condition.MOLDY) {
                    detail = "tooltip.simplefoods.detail.moldy";
                } else if (condition == Spoilage.Condition.STALE) {
                    detail = "tooltip.simplefoods.detail.stale";
                }
                event.getToolTip().add(Component.translatable(detail).withStyle(ChatFormatting.DARK_GRAY));
            }
        }
    }

    /** Only nag about preserved status on foods this mod actually preserves. */
    private static boolean isModOrTrackedPreserved(ItemStack stack) {
        Item item = stack.getItem();
        return item == Items.DRIED_KELP || item == Items.HONEY_BOTTLE
                || com.rohzek.simplefoods.content.ModItems.isSalted(item);
    }

    /** 24000 ticks = 24 in-game hours. */
    private static String formatRemaining(long ticks) {
        long hours = Math.max(0L, ticks / 1000L);
        if (hours >= 24) {
            return (hours / 24) + "d " + (hours % 24) + "h";
        }
        return hours + "h";
    }
}
