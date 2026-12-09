package com.senyakudr.minephone;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class MinePhoneScreen extends Screen {
    public MinePhoneScreen() {
        super(Text.literal("MinePhone"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int phoneWidth = 230;
        int phoneHeight = 330;
        int left = (this.width - phoneWidth) / 2;
        int top = (this.height - phoneHeight) / 2;

        context.fill(left - 5, top - 5, left + phoneWidth + 5, top + phoneHeight + 5, 0xFF17191D);
        context.fill(left, top, left + phoneWidth, top + phoneHeight, 0xFF252A30);
        context.fill(left + 8, top + 8, left + phoneWidth - 8, top + phoneHeight - 8, 0xFF384A35);

        context.drawCenteredTextWithShadow(this.textRenderer, "MINEPHONE", this.width / 2, top + 22, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, "Приложения", this.width / 2, top + 48, 0xFFE6E6E6);

        String[] apps = {"Biscord", "Block Puzzle", "Snake", "Gallery", "Notes", "Settings"};
        int tileWidth = 94;
        int tileHeight = 55;
        int gap = 10;
        int startX = left + 11;
        int startY = top + 78;

        for (int i = 0; i < apps.length; i++) {
            int column = i % 2;
            int row = i / 2;
            int x = startX + column * (tileWidth + gap);
            int y = startY + row * (tileHeight + gap);
            context.fill(x, y, x + tileWidth, y + tileHeight, 0xFF59634B);
            context.fill(x + 2, y + 2, x + tileWidth - 2, y + tileHeight - 2, 0xFF77845E);
            context.drawCenteredTextWithShadow(this.textRenderer, apps[i], x + tileWidth / 2, y + 23, 0xFFFFFFFF);
        }

        context.drawCenteredTextWithShadow(this.textRenderer, "P — открыть телефон", this.width / 2, top + phoneHeight - 24, 0xFFCCCCCC);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
