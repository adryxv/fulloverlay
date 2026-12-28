package com.adryxv.fulloverlay.client.screen;

import com.adryxv.fulloverlay.client.OverlayConfig;
import com.adryxv.fulloverlay.client.Preview;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.util.function.Consumer;

/** Settings screen with a live preview: the game behind it shows the result. */
public class OverlayScreen extends Screen {
    private static final int WIDTH = 200;
    private static final int HEIGHT = 20;
    private static final int TAB_FIRE = 0, TAB_SHIELD = 1, TAB_EFFECTS = 2;

    private int tab = TAB_FIRE;
    private boolean blocking;

    public OverlayScreen() {
        super(Component.translatable("fulloverlay.screen.title"));
    }

    @Override
    protected void init() {
        int x = (this.width - WIDTH) / 2;
        Preview.fire = tab == TAB_FIRE;
        Preview.shield = tab == TAB_SHIELD;
        Preview.blocking = tab == TAB_SHIELD && blocking;

        addRenderableWidget(new StringWidget(x, 4, WIDTH, HEIGHT, this.title, this.font));
        int third = WIDTH / 3;
        tabButton(x, third, "fulloverlay.tab.fire", TAB_FIRE);
        tabButton(x + third, third, "fulloverlay.tab.shield", TAB_SHIELD);
        tabButton(x + 2 * third, WIDTH - 2 * third, "fulloverlay.tab.effects", TAB_EFFECTS);

        OverlayConfig cfg = OverlayConfig.get();
        int end;
        if (tab == TAB_FIRE) {
            button(x, 50, cfg.fireHidden ? "fulloverlay.fire.hidden" : "fulloverlay.fire.visible",
                    () -> cfg.fireHidden = !cfg.fireHidden);
            slider(x, 74, "fulloverlay.fire.offset", 0, 1, cfg.fireOffsetY, v -> cfg.fireOffsetY = v);
            end = 98;
        } else if (tab == TAB_SHIELD) {
            button(x, 50, blocking ? "fulloverlay.shield.blocking" : "fulloverlay.shield.rest",
                    () -> blocking = !blocking);
            if (blocking) {
                slider(x, 74, "fulloverlay.shield.main", 0, 1, cfg.shieldBlockMain, v -> cfg.shieldBlockMain = v);
                slider(x, 98, "fulloverlay.shield.off", 0, 1, cfg.shieldBlockOff, v -> cfg.shieldBlockOff = v);
            } else {
                slider(x, 74, "fulloverlay.shield.main", 0, 1, cfg.shieldRestMain, v -> cfg.shieldRestMain = v);
                slider(x, 98, "fulloverlay.shield.off", 0, 1, cfg.shieldRestOff, v -> cfg.shieldRestOff = v);
            }
            end = 122;
        } else {
            slider(x, 50, "fulloverlay.effects.fog", 1, 4, cfg.fogScale, v -> cfg.fogScale = v);
            button(x, 74, cfg.waterOverlayHidden ? "fulloverlay.effects.water.hidden" : "fulloverlay.effects.water.visible",
                    () -> cfg.waterOverlayHidden = !cfg.waterOverlayHidden);
            button(x, 98, cfg.blockOverlayHidden ? "fulloverlay.effects.block.hidden" : "fulloverlay.effects.block.visible",
                    () -> cfg.blockOverlayHidden = !cfg.blockOverlayHidden);
            addRenderableWidget(new StringWidget(x, 122, WIDTH, HEIGHT,
                    Component.translatable("fulloverlay.effects.note"), this.font));
            end = 146;
        }

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> onClose())
                .bounds(x, end, WIDTH, HEIGHT).build());
    }

    private void tabButton(int x, int width, String key, int target) {
        Button b = addRenderableWidget(Button.builder(Component.translatable(key), btn -> {
            tab = target;
            rebuildWidgets();
        }).bounds(x, 26, width, HEIGHT).build());
        b.active = tab != target;
    }

    private void button(int x, int y, String key, Runnable action) {
        addRenderableWidget(Button.builder(Component.translatable(key), b -> {
            action.run();
            rebuildWidgets();
        }).bounds(x, y, WIDTH, HEIGHT).build());
    }

    private void slider(int x, int y, String key, float min, float max, float start, Consumer<Float> setter) {
        addRenderableWidget(new OffsetSlider(x, y, key, min, max, start, setter));
    }

    /** No blur or darkening, so the preview stays clear. */
    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    }

    @Override
    public void removed() {
        Preview.fire = false;
        Preview.shield = false;
        Preview.blocking = false;
        OverlayConfig.save();
        super.removed();
    }

    /** Slider between min and max, in steps of 0.01. */
    private static class OffsetSlider extends AbstractSliderButton {
        private final String key;
        private final float min;
        private final float max;
        private final Consumer<Float> setter;

        OffsetSlider(int x, int y, String key, float min, float max, float start, Consumer<Float> setter) {
            super(x, y, WIDTH, HEIGHT, CommonComponents.EMPTY, Mth.clamp((start - min) / (max - min), 0.0F, 1.0F));
            this.key = key;
            this.min = min;
            this.max = max;
            this.setter = setter;
            updateMessage();
        }

        private float real() {
            return Math.round((min + (max - min) * (float) this.value) * 100) / 100.0F;
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.translatable(key, String.format("%.2f", real())));
        }

        @Override
        protected void applyValue() {
            setter.accept(real());
        }
    }
}
