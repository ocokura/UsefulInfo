package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.GuiGraphics;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Renderer {

    private static final int backgroundColor = new Color(37, 37, 37, 160).getRGB();

    private final List<Integer> componentWidths = new ArrayList<>();
    private final List<Integer> componentHeights = new ArrayList<>();

    public void render(GuiGraphics guiGraphics, Hud hud) {
        for (GuiComponent component : hud.components) {
            this.componentWidths.add(component.getWidth());
            this.componentHeights.add(component.getHeight());
        }

        int backgroundWidth;
        int backgroundHeight;

        //背景の横幅と縦幅を決める
        if (hud.vertical) {
            //横幅
            int maxWidth = Collections.max(this.componentWidths);
            backgroundWidth = maxWidth + hud.paddingX * 2;

            //縦幅
            int totalHeight = 0;
            for (int num : componentHeights) {
                totalHeight += num;
            }
            backgroundHeight = totalHeight + hud.paddingY * 2 + hud.gap * (this.componentHeights.size() - 1);
        } else {
            //横幅
            int totalWidth = 0;
            for (int num : componentWidths) {
                totalWidth += num;
            }
            backgroundWidth = totalWidth + hud.paddingX * 2 + hud.gap * (this.componentWidths.size() - 1);

            //縦幅
            int maxHeight = Collections.max(this.componentHeights);
            backgroundHeight = maxHeight + hud.paddingY * 2;
        }

        int absoluteEndX = hud.posX + backgroundWidth;
        int absoluteEndY = hud.posY + backgroundHeight;
        int screenWidth = guiGraphics.guiWidth();
        int screenHeight = guiGraphics.guiHeight();
        int absoluteStartX = hud.posX;
        int absoluteStartY = hud.posY;

        //hudが画面の大きさを超えていないかチェック
        if (screenWidth < absoluteEndX) {
            int delta = absoluteEndX - screenWidth;
            absoluteStartX -= delta;
        }
        if (guiGraphics.guiHeight() < absoluteEndY) {
            int delta = absoluteEndY - screenHeight;
            absoluteStartY -= delta;
        }

        //背景をレンダー
        if (hud.background) {
            renderBackground(guiGraphics, absoluteStartX, absoluteStartY, absoluteEndX, absoluteEndY);
        }

        //コンポーネントの位置計算
        int absoluteComponentPosX = absoluteStartX + hud.paddingX;
        int absoluteComponentPosY = absoluteStartY + hud.paddingY;

        for (int i = 0; i < hud.components.size(); i++) {
            GuiComponent component = hud.components.get(i);
            //左中央右寄せを考慮
            if (hud.vertical) {
                absoluteComponentPosX = 0;
                switch (component.getOffset()) {
                    case START:
                        absoluteComponentPosX = absoluteStartX + hud.paddingX;
                        break;
                    case CENTER:
                        absoluteComponentPosX = ((backgroundWidth - componentWidths.get(i)) / 2) + absoluteStartX;
                        break;
                    case END:
                        absoluteComponentPosX = absoluteStartX + backgroundWidth - hud.paddingX - this.componentWidths.get(i);
                        break;
                }
            } else {
                absoluteComponentPosY = 0;
                switch (component.getOffset()) {
                    case START:
                        absoluteComponentPosY = absoluteStartY + hud.paddingY;
                        break;
                    case CENTER:
                        absoluteComponentPosY = (backgroundWidth - componentHeights.get(i)) / 2 + absoluteStartY;
                        break;
                    case END:
                        absoluteComponentPosY = absoluteStartY + backgroundHeight - hud.paddingY - this.componentHeights.get(i);
                        break;
                }
            }
            component.render(guiGraphics, absoluteComponentPosX, absoluteComponentPosY);
            if (hud.vertical) {
                absoluteComponentPosY += hud.gap + this.componentHeights.get(i);
            } else {
                absoluteComponentPosX += hud.gap + this.componentWidths.get(i);
            }
        }
        this.componentWidths.clear();
        this.componentHeights.clear();
    }

    private void renderBackground(GuiGraphics guiGraphics, int absolutStartX, int absoluteStartY, int absoluteEndX, int absoluteEndY) {
        guiGraphics.fill(absolutStartX, absoluteStartY, absoluteEndX, absoluteEndY, backgroundColor);
    }
}
