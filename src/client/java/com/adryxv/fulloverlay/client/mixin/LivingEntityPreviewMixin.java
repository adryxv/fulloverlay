package com.adryxv.fulloverlay.client.mixin;

import com.adryxv.fulloverlay.client.PreviewHands;
import com.adryxv.fulloverlay.client.Preview;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityPreviewMixin {
    @Inject(method = "getUseItem", at = @At("HEAD"), cancellable = true, require = 1)
    private void fulloverlay$getUseItem(CallbackInfoReturnable<ItemStack> cir) {
        if (PreviewHands.forceBlocking(this)) {
            cir.setReturnValue(Preview.fakeShield());
        }
    }

    @Inject(method = "getUseItemRemainingTicks", at = @At("HEAD"), cancellable = true, require = 1)
    private void fulloverlay$getUseItemRemainingTicks(CallbackInfoReturnable<Integer> cir) {
        if (PreviewHands.forceBlocking(this)) {
            cir.setReturnValue(72000);
        }
    }
}
