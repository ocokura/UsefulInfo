package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.GuiGraphics;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Renderer {

    private static final int backgroundColor = new Color(68, 68, 68,80).getRGB();

    private final List<Integer> componentWidths = new ArrayList<>();
    private final List<Integer> componentHeights = new ArrayList<>();

    public void render(GuiGraphics guiGraphics, Hud hud) {
        List<GuiComponent> components = hud.guiComponents;
        for (GuiComponent component : components) {
            this.componentWidths.add(component.getWidth());
            this.componentHeights.add(component.getHeight());
        }
        int maxWidth = Collections.max(this.componentWidths);
        int maxHeight = Collections.max(this.componentHeights);

        int absoluteEndX = hud.posX + maxWidth;
        int absoluteEndY = hud.posY + maxHeight;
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
        for (GuiComponent component : hud.guiComponents) {
            component.render(guiGraphics, absoluteStartX, absoluteStartY);
        }
    }

    private void renderBackground(GuiGraphics guiGraphics, int absolutStartX, int absoluteStartY, int absoluteEndX, int absoluteEndY) {
        guiGraphics.fill(absolutStartX, absoluteStartY, absoluteEndX, absoluteEndY, backgroundColor);
    }
}
