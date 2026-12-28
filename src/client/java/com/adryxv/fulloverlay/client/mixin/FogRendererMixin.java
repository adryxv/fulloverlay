package com.adryxv.fulloverlay.client.mixin;

import com.adryxv.fulloverlay.client.OverlayConfig;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Pushes the render-distance fog further away (or removes it).
 * require = 0: if a game update renames the method, the mod keeps working
 * and only this option stops having an effect.
 */
@Mixin(FogRenderer.class)
public class FogRendererMixin {
    private static boolean fulloverlay$logged;

    @ModifyReturnValue(method = "setupFog", at = @At("RETURN"), require = 0)
    private FogData fulloverlay$scaleFog(FogData fog) {
        if (!fulloverlay$logged) {
            fulloverlay$logged = true;
            System.out.println("[FullOverlay] Fog hook active");
        }
        float scale = OverlayConfig.get().fogScale;
        if (scale > 1.0F) {
            fog.renderDistanceStart *= scale;
            fog.renderDistanceEnd *= scale;
        }
        return fog;
    }
}
