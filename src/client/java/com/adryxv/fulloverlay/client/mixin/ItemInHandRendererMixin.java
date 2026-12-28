package com.adryxv.fulloverlay.client.mixin;

import com.adryxv.fulloverlay.client.OverlayConfig;
import com.adryxv.fulloverlay.client.Preview;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Lowers the first-person shield. */
@Mixin(ItemInHandRenderer.class)
public class ItemInHandRendererMixin {
    @Inject(method = "submitArmWithItem", at = @At("HEAD"), require = 1)
    private void fulloverlay$moveShield(CallbackInfo ci, @Local(argsOnly = true) InteractionHand hand,
                                        @Local(argsOnly = true) LocalRef<ItemStack> stackRef,
                                        @Local(argsOnly = true) PoseStack poseStack) {
        poseStack.pushPose();
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return;

        // Settings screen on the shield tab: show a shield in both hands.
        if (Preview.shield) {
            stackRef.set(Preview.fakeShield());
        }
        if (!(stackRef.get().getItem() instanceof ShieldItem)) return;

        OverlayConfig cfg = OverlayConfig.get();
        boolean blocking = Preview.blocking || (player.isUsingItem() && player.getUsedItemHand() == hand);
        boolean main = hand == InteractionHand.MAIN_HAND;
        float offset = blocking
                ? (main ? cfg.shieldBlockMain : cfg.shieldBlockOff)
                : (main ? cfg.shieldRestMain : cfg.shieldRestOff);
        poseStack.translate(0.0F, -offset, 0.0F);
    }

    @Inject(method = "submitArmWithItem", at = @At("RETURN"), require = 1)
    private void fulloverlay$restorePose(CallbackInfo ci, @Local(argsOnly = true) PoseStack poseStack) {
        poseStack.popPose();
    }
}
