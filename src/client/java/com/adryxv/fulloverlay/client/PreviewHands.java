package com.adryxv.fulloverlay.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public final class PreviewHands {
    private PreviewHands() {
    }

    /** True while the settings screen is previewing the blocking pose on the local player. */
    public static boolean forceBlocking(Object entity) {
        return Preview.blocking && entity instanceof LocalPlayer
                && entity == Minecraft.getInstance().player;
    }
}
