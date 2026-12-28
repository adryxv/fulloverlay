package com.adryxv.fulloverlay.client;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** What the settings screen is currently forcing on screen. Purely visual. */
public final class Preview {
    public static volatile boolean fire;
    public static volatile boolean shield;
    public static volatile boolean blocking;

    private static ItemStack fakeShield;

    private Preview() {
    }

    /** One shared stack, so the item model can tell it is the one being "used". */
    public static ItemStack fakeShield() {
        if (fakeShield == null) {
            fakeShield = new ItemStack(Items.SHIELD);
        }
        return fakeShield;
    }
}
