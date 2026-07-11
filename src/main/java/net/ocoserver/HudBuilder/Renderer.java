package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.GuiGraphics;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Renderer {

    private static final int backgroundColor = new Color(68, 68, 68).getRGB();

    private final List<Integer> componentWidths = new ArrayList<>();
    private final List<Integer> componentHeights = new ArrayList<>();

    public void render(GuiGraphics guiGraphics, Hud hud) {
        List<GuiComponent> components = hud.guiComponents;
        for (GuiComponent component : components) {
            this.componentWidths.add(component.getWidth());
            this.componentHeights.add(component.getHeight());
        }

        int width;
        int height;

        if (hud.vertical) {
            int maxWidth = Collections.max(this.componentWidths);
            width = maxWidth;

            int totalHeight = 0;
            for (GuiComponent component : hud.guiComponents) {
                totalHeight += component.getHeight();
            }
            height = totalHeight + hud.gap * (this.componentWidths.size() - 1);
        } else {
            int totalWidth = 0;
            for (GuiComponent component : hud.guiComponents) {
                totalWidth += component.getWidth();
            }
            width = totalWidth + hud.gap * (this.componentWidths.size() - 1);

            int maxWidth = Collections.max(this.componentHeights);
            height = maxWidth;

        }

        int absoluteEndX = hud.posX + width;
        int absoluteEndY = hud.posY + height;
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
        renderBackground(guiGraphics, absoluteStartX, absoluteStartY, absoluteEndX, absoluteEndY);
        for (int i = 0; i < hud.guiComponents.size(); i++) {
            GuiComponent component = hud.guiComponents.get(i);
            component.render(guiGraphics, absoluteStartX, absoluteStartY);
            if (hud.vertical) {
                absoluteStartY += hud.gap + this.componentHeights.get(i);
            } else {
                absoluteStartX += hud.gap + this.componentWidths.get(i);
            }
        }
        this.componentWidths.clear();
        this.componentHeights.clear();
    }

    private void renderBackground(GuiGraphics guiGraphics, int absolutStartX, int absoluteStartY, int absoluteEndX, int absoluteEndY) {
        guiGraphics.fill(absolutStartX, absoluteStartY, absoluteEndX, absoluteEndY, backgroundColor);
    }
}
