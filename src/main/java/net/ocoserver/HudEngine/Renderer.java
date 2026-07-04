package net.ocoserver.HudEngine;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.ocoserver.HudComponents.HudComponent;

import java.awt.*;
import java.util.List;

public class Renderer {

    private static final int titleBackgroundColor = new Color(44, 44, 44).getRGB();
    private static final int whiteColor = new Color(255, 255, 255).getRGB();
    private static final int backgroundColorFrom = new Color(84, 84, 84).getRGB();
    private static final int backgroundColorTo = new Color(35, 35, 35).getRGB();

    public static void render(GuiGraphics guiGraphics, Hud hud) {
        renderBackground(guiGraphics ,hud.basePosX, hud.basePosY, hud.endPosX, hud.endPosY);
        renderTitle(guiGraphics, hud.font, hud.title, hud.titlePosX, hud.basePosX, hud.basePosY, hud.endPosX, hud.endPosY);
    }

    private static void renderTitle(GuiGraphics guiGraphics, Font font, String title, int titlePosX, int baseX, int baseY, int endX, int endY) {
        guiGraphics.fill(baseX, baseY, endX, endY, titleBackgroundColor);
        guiGraphics.drawString(font, title, titlePosX, baseY, whiteColor);
    }

    private static void renderBackground(GuiGraphics guiGraphics, int baseX, int baseY, int endX, int endY) {
        guiGraphics.fillGradient(baseX, baseY, endX, endY, backgroundColorFrom, backgroundColorTo);
    }

    private static void renderComponents(GuiGraphics guiGraphics, List<HudComponent> components) {
        for (int i = 0; i < components.size(); i++) {

        }
    }

}
