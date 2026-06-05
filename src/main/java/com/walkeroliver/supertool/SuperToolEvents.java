package com.walkeroliver.supertool;

import java.util.Locale;

import net.minecraft.ChatFormatting;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = SuperTool.MODID)
@SuppressWarnings("unused")
public final class SuperToolEvents {
    private SuperToolEvents() {
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        if (event.getState().is(SuperTool.SUPER_INGOT_ORE.get())) {
            award(serverPlayer, "superpower", "superpower");
        } else if (event.getState().is(SuperTool.X_RAY_ORE.get())) {
            award(serverPlayer, "light_eye", "light_eye");
        }
    }

    @SubscribeEvent
    public static void onItemCrafted(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) {
            return;
        }

        ItemStack crafted = event.getCrafting();
        if (crafted.is(SuperTool.HYPER_PAXEL.get())) {
            award(serverPlayer, "ultimate_power", "ultimate_power");
        }
        if (crafted.is(SuperTool.SUPER_PAXEL.get())
                || crafted.is(SuperTool.X_RAY_PAXEL.get())
                || crafted.is(SuperTool.SUPER_X_RAY_PAXEL.get())
                || crafted.is(SuperTool.ULTRA_PAXEL.get())
                || crafted.is(SuperTool.HYPER_PAXEL.get())) {
            award(serverPlayer, "better_than_pickaxe", "better_than_pickaxe");
        }
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        FoodProperties food = stack.get(DataComponents.FOOD);
        if (food == null) {
            return;
        }
        event.getToolTip().add(Component.translatable("item.supertool.food.nutrition", food.nutrition())
                .withStyle(ChatFormatting.DARK_GREEN));
        event.getToolTip().add(Component.translatable("item.supertool.food.saturation", String.format(Locale.ROOT, "%.1f", food.saturation()))
                .withStyle(ChatFormatting.DARK_GREEN));
    }

    private static void award(ServerPlayer player, String advancementId, String criterion) {
        MinecraftServer server = player.createCommandSourceStack().getServer();
        AdvancementHolder advancement = server.getAdvancements().get(SuperTool.id(advancementId));
        if (advancement != null) {
            player.getAdvancements().award(advancement, criterion);
        }
    }
}
