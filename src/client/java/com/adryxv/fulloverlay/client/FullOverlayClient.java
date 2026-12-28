package com.adryxv.fulloverlay.client;

import com.adryxv.fulloverlay.FullOverlay;
import com.adryxv.fulloverlay.client.screen.OverlayScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class FullOverlayClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        OverlayConfig.load();

        KeyMapping openSettings = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.fulloverlay.open_settings",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.register(FullOverlay.id("general"))));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openSettings.consumeClick()) {
                if (client.gui.screen() == null) {
                    client.gui.setScreen(new OverlayScreen());
                }
            }
        });
    }
}
