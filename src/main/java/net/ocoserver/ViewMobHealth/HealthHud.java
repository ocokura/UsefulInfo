package net.ocoserver.ViewMobHealth;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.ocoserver.Config.ConfigStructure;
import net.ocoserver.HudEngine.Hud.HudBuilder;

import java.awt.Color;

public class HealthHud {

    public static Component name;
    public static float health;
    public static float maxHealth;
    public static boolean show;
    public static int padding = 5;

    private static HudBuilder builder;

    public static void calcPos(int baseX, int baseY, int scale) {
        builder = HudBuilder.create().setPos(baseX, baseY);
    }

    public static void drawHud(GuiGraphics guiGraphics) {
        if (!show) return;

        Minecraft mc = Minecraft.getInstance();

        int width = guiGraphics.guiWidth();
        int height = guiGraphics.guiHeight();

        int guiWidth = 80;
        int guiHeight = 40;
        int healthBarWidth = 75;

        int startX = (int)((width - guiWidth) * (ConfigStructure.CONFIG.getViewMobHealthPosX() / 100.0));

        int startY = (int)((height - guiHeight) * (ConfigStructure.CONFIG.getViewMobHealthPosY() / 100.0));

        int entityNameTextWidth = mc.font.width(name.getString());
        int entityNameStartX = (80 - entityNameTextWidth) / 2;

        Component healthString = Component.literal(String.format("%.1f / %.1f", health, maxHealth));
        int entityHealthTextWidth = mc.font.width(healthString.getString());
        int entityHealthStartX = ((80 - entityHealthTextWidth) / 2);

        guiGraphics.fill(startX, startY, startX + guiWidth, startY + 8, new Color(44, 44, 44).getRGB());

        guiGraphics.drawString(mc.font, name, startX + entityNameStartX, startY, new Color(255, 255, 255).getRGB(), true);

        guiGraphics.fillGradient(startX, startY + 8, startX + guiWidth, startY + guiHeight, 0, new Color(84, 84, 84).getRGB(), new Color(35, 35, 35).getRGB());
        guiGraphics.drawString(mc.font, healthString, startX + entityHealthStartX, startY + 20, new Color(255, 255, 255).getRGB(), true);

        float ratio = 70.0f / maxHealth;
        int finishX = (int) (5 + ratio * health);

        guiGraphics.fillGradient(startX + 5, startY + 20, startX + healthBarWidth, startY + 28, 0, new Color(255, 0, 0).getRGB(), new Color(101, 0, 0).getRGB());
        guiGraphics.fillGradient(startX + 5, startY + 20, startX + finishX, startY + 28, 0, new Color(26, 255, 0).getRGB(), new Color(14, 121, 0).getRGB());
    }
}