package com.senyakudr.minephone;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class MinePhoneScreen extends Screen {
    private static final long OPEN_ANIMATION_NS = 480_000_000L;
    private final long openedAtNanos = System.nanoTime();

    public MinePhoneScreen() {
        super(Text.literal("MinePhone"));
    }

    // The vanilla screen background applies the menu blur shader.
    // MinePhone draws its own overlay, so do not invoke that shader.
    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        // Intentionally empty.
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Render Screen first. The phone is drawn afterward so no later
        // background pass can blur the phone itself.
        super.render(context, mouseX, mouseY, delta);
        context.fill(0, 0, this.width, this.height, 0x30000000);

        float progress = Math.min(1.0F, (System.nanoTime() - openedAtNanos) / (float) OPEN_ANIMATION_NS);
        float eased = 1.0F - (float) Math.pow(1.0F - progress, 3.0F);

        int phoneWidth = 230;
        int phoneHeight = 330;
        int targetLeft = (this.width - phoneWidth) / 2;
        int targetTop = (this.height - phoneHeight) / 2;

        if (progress < 1.0F) {
            // UI approximation of the phone flying out from the left-hand area.
            int startX = (int) (this.width * 0.12F);
            int startY = (int) (this.height * 0.73F);
            int currentWidth = Math.round(42 + (phoneWidth - 42) * eased);
            int currentHeight = Math.round(62 + (phoneHeight - 62) * eased);
            int currentX = Math.round(startX + (targetLeft - startX) * eased);
            int currentY = Math.round(startY + (targetTop - startY) * eased);

            drawPhoneBody(context, currentX, currentY, currentWidth, currentHeight);
            if (progress > 0.55F) {
                int inset = Math.max(3, Math.round(8 * eased));
                context.fill(currentX + inset, currentY + inset,
                        currentX + currentWidth - inset, currentY + currentHeight - inset,
                        0xFF263B2B);
            }
            return;
        }

        drawPhoneBody(context, targetLeft, targetTop, phoneWidth, phoneHeight);
        drawHomeScreen(context, targetLeft, targetTop, phoneWidth, phoneHeight);
    }

    private void drawPhoneBody(DrawContext context, int left, int top, int width, int height) {
        context.fill(left - 4, top - 4, left + width + 4, top + height + 4, 0xFF080A0C);
        context.fill(left - 2, top - 2, left + width + 2, top + height + 2, 0xFF626A70);
        context.fill(left, top, left + width, top + height, 0xFF171B1F);
        context.fill(left + 6, top + 6, left + width - 6, top + height - 6, 0xFF263B2B);
        if (width > 100 && height > 150) {
            context.fill(left + width / 2 - 20, top + 8, left + width / 2 + 20, top + 12, 0xFF101416);
        }
    }

    private void drawHomeScreen(DrawContext context, int left, int top, int phoneWidth, int phoneHeight) {
        int centerX = left + phoneWidth / 2;
        drawText(context, "MINEPHONE", centerX, top + 24, 0xFFFFFFFF);
        drawText(context, "Приложения", centerX, top + 49, 0xFFE6EBDD);

        String[] apps = {"Biscord", "Block Tetris", "Block 2048", "Block Snake",
                "Gallery", "Calculator", "Notes", "Clock", "Settings"};
        int tileWidth = 94;
        int tileHeight = 48;
        int gap = 8;
        int startX = left + 11;
        int startY = top + 75;

        for (int i = 0; i < apps.length; i++) {
            int column = i % 2;
            int row = i / 2;
            int x = startX + column * (tileWidth + gap);
            int y = startY + row * (tileHeight + gap);
            int right = x + tileWidth;
            int bottom = y + tileHeight;

            context.fill(x, y, right, bottom, 0xFF17251B);
            context.fill(x + 2, y + 2, right - 2, bottom - 2, 0xFF536B43);
            context.fill(x + 5, y + 5, x + 17, y + 17, 0xFF9BAF70);
            context.fill(x + 7, y + 7, x + 15, y + 15, 0xFFC6D99A);
            drawText(context, apps[i], x + tileWidth / 2 + 5, y + 21, 0xFFFFFFFF);
        }

        drawText(context, "P — закрыть телефон", centerX, top + phoneHeight - 22, 0xFFD4DDCE);
    }

    private void drawText(DrawContext context, String value, int centerX, int y, int color) {
        context.drawText(this.textRenderer, value,
                centerX - this.textRenderer.getWidth(value) / 2, y, color, false);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}