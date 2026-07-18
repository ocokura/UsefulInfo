package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.GuiGraphics;

import java.awt.*;

public class Renderer {

    private static final int backgroundColor = new Color(37, 37, 37, 200).getRGB();

    public void render(GuiGraphics guiGraphics, Hud hud) {

        if (hud == null) {
            return;
        }

        ComponentGroup componentGroup = hud.componentGroup;

        int backgroundWidth = componentGroup.getWidth();
        int backgroundHeight = componentGroup.getHeight();

        int screenWidth = guiGraphics.guiWidth();
        int screenHeight = guiGraphics.guiHeight();

        int absoluteStartX = (screenWidth * hud.posX) / 100;
        int absoluteStartY = (screenHeight * hud.posY) / 100;

        int absoluteEndX = absoluteStartX + backgroundWidth;
        int absoluteEndY = absoluteStartY + backgroundHeight;

        //hudが画面の大きさを超えていないかチェック
        if (screenWidth < absoluteEndX) {
            int delta = absoluteEndX - screenWidth;
            absoluteStartX -= delta;
            absoluteEndX -= delta;
        }
        if (guiGraphics.guiHeight() < absoluteEndY) {
            int delta = absoluteEndY - screenHeight;
            absoluteStartY -= delta;
            absoluteEndY -= delta;
        }

        //背景をレンダー
        if (hud.background) {
            renderBackground(guiGraphics, absoluteStartX, absoluteStartY, absoluteEndX, absoluteEndY);
        }

        //コンポーネントをレンダー
        componentGroup.render(guiGraphics, absoluteStartX, absoluteStartY);
    }

    private void renderBackground(GuiGraphics guiGraphics, int absolutStartX, int absoluteStartY, int absoluteEndX, int absoluteEndY) {
        guiGraphics.fill(absolutStartX, absoluteStartY, absoluteEndX, absoluteEndY, backgroundColor);
    }
}
