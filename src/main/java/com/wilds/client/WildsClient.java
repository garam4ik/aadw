package com.wilds.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class WildsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((guiGraphics, tickDelta) -> {
            Minecraft client = Minecraft.getInstance();

            if (client.player == null) {
                return;
            }

            GuiGraphics gui = guiGraphics;
            gui.drawString(
                client.font,
                Component.literal("WILDS"),
                10,
                10,
                0xFFFFFF,
                true
            );
        });
    }
}
