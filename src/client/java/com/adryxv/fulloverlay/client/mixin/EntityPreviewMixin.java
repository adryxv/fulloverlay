package com.adryxv.fulloverlay.client.mixin;

import com.adryxv.fulloverlay.client.Preview;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Makes the game draw the real fire overlay while it is being configured. */
@Mixin(Entity.class)
public class EntityPreviewMixin {
    @Inject(method = "isOnFire", at = @At("HEAD"), cancellable = true, require = 1)
    private void fulloverlay$previewFire(CallbackInfoReturnable<Boolean> cir) {
        if (Preview.fire && (Object) this == Minecraft.getInstance().player) {
            cir.setReturnValue(true);
        }
    }
}
