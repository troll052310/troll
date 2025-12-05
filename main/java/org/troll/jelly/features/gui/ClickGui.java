package org.troll.jelly.features.gui;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.troll.jelly.event.impl.KeyEvent;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import static org.troll.jelly.JellyV1.getMC;
import org.troll.jelly.util.RenderUtil;

public class ClickGui extends Screen {
    public static ClickGui INSTANCE;

    private int centerX, centerY;
    private int boxLeft;
    private int boxRight;
    private int boxBottom;

    private boolean openBigWindow = false;

    private final List<SettingButton> buttons = new ArrayList<>();

    public static class SettingButton {
        int x, y, w, h;
        String name;
        boolean selected = false;

        public SettingButton(String name, int x, int y, int w, int h) {
            this.name = name;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
        }

        public boolean isInside(double mx, double my) {
            return mx >= x && mx <= x + w && my >= y && my <= y + h;
        }
    }

    public ClickGui() {
        super(Text.empty());

        buttons.add(new SettingButton("AutoCrystal", 0, 0, 90, 25));
        buttons.add(new SettingButton("AutoHitCrystal", 0, 0, 90, 25));
        buttons.add(new SettingButton("AutoTotem", 0, 0, 90, 25));
        buttons.add(new SettingButton("TotemHit", 0, 0, 90, 25));
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {}

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        centerX = getMC().getWindow().getScaledWidth() / 2;
        centerY = getMC().getWindow().getScaledHeight() / 2;

        int boxWidth = 120;
        int boxHeight = 40;

        boxLeft = centerX - (boxWidth / 2);
        int boxTop = centerY - (boxHeight / 2);
        boxRight = centerX + (boxWidth / 2);
        boxBottom = centerY + (boxHeight / 2);

        new RenderUtil.Helper(boxLeft, boxTop, boxWidth, boxHeight)
                .color(new Color(196, 129, 151, 255))
                .matrixStack(context.getMatrices())
                .render();

        if (!openBigWindow) {
            context.drawCenteredTextWithShadow(
                    getMC().textRenderer,
                    "JELLY",
                    centerX,
                    centerY - 6,
                    Color.WHITE.getRGB()
            );
        }

        if (openBigWindow) {
            int bigW = 260;
            int bigH = 170;
            int bigLeft = centerX - (bigW / 2);
            int bigTop = centerY - (bigH / 2);

            new RenderUtil.Helper(bigLeft, bigTop, bigW, bigH)
                    .color(new Color(65, 154, 33, 255))
                    .matrixStack(context.getMatrices())
                    .render();

            int offsetY = bigTop + 15;
            for (SettingButton btn : buttons) {
                btn.x = bigLeft + 15;
                btn.y = offsetY;

                new RenderUtil.Helper(btn.x, btn.y, btn.w, btn.h)
                        .color(new Color(140, 84, 208, 255))
                        .matrixStack(context.getMatrices())
                        .render();

                int textColor = btn.selected ? new Color(255, 105, 180).getRGB() : Color.WHITE.getRGB();
                context.drawTextWithShadow(getMC().textRenderer, btn.name, btn.x + 6, btn.y + 9, textColor);
                offsetY += btn.h + 8;
            }
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseX >= boxLeft && mouseX <= boxRight &&
                mouseY >= (centerY - 20) && mouseY <= boxBottom) {
            openBigWindow = !openBigWindow;
            return true;
        }


        if (openBigWindow) {
            for (SettingButton btn : buttons) {
                if (btn.isInside(mouseX, mouseY)) {
                    btn.selected = !btn.selected;
                    return true;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @EventHandler
    public void onKeyPress(KeyEvent event) {
        if (event.getKey() == GLFW.GLFW_KEY_RIGHT_SHIFT && event.getAction() == GLFW.GLFW_PRESS) {
            if (getMC().currentScreen instanceof ClickGui) {
                getMC().setScreen(null);
            } else {
                getMC().execute(() -> getMC().setScreen(INSTANCE));
            }
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
