package com.adryxv.fulloverlay.client.mixin;

import com.adryxv.fulloverlay.client.PreviewHands;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public class LocalPlayerPreviewMixin {
    @Inject(method = "isUsingItem", at = @At("HEAD"), cancellable = true, require = 1)
    private void fulloverlay$isUsingItem(CallbackInfoReturnable<Boolean> cir) {
        if (PreviewHands.forceBlocking(this)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getUsedItemHand", at = @At("HEAD"), cancellable = true, require = 1)
    private void fulloverlay$getUsedItemHand(CallbackInfoReturnable<InteractionHand> cir) {
        if (PreviewHands.forceBlocking(this)) {
            cir.setReturnValue(InteractionHand.OFF_HAND);
        }
    }
}
