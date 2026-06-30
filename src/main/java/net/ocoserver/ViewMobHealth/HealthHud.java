package net.ocoserver.ViewMobHealth;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

// Java標準のColorクラス（※そのまま使用可能です）
import java.awt.Color;

public class HealthHud {

    public static Component name;
    public static float health;
    public static float maxHealth;
    public static boolean show;

    public static void drawHud(GuiGraphics guiGraphics) {
        if (!show) return;

        Minecraft mc = Minecraft.getInstance();

        int entityNameTextWidth = mc.font.width(name.getString());
        int entityNameStartX = (80 - entityNameTextWidth) / 2;

        Component healthString = Component.literal(String.format("%.1f / %.1f", health, maxHealth));
        int entityHealthTextWidth = mc.font.width(healthString.getString());
        int entityHealthStartX = ((80 - entityHealthTextWidth) / 2);

        guiGraphics.fill(0, 0, 80, 8, new Color(44, 44, 44).getRGB());

        guiGraphics.drawString(mc.font, name, entityNameStartX, 0, new Color(255, 255, 255).getRGB(), true);

        guiGraphics.fillGradient(0, 8, 80, 40, 0, new Color(84, 84, 84).getRGB(), new Color(35, 35, 35).getRGB());
        guiGraphics.drawString(mc.font, healthString, entityHealthStartX, 20, new Color(255, 255, 255).getRGB(), true);

        float ratio = 70.0f / maxHealth;
        int finishX = (int) (5 + ratio * health);

        guiGraphics.fillGradient(5, 20, finishX, 28, 0, new Color(26, 255, 0).getRGB(), new Color(14, 121, 0).getRGB());
        guiGraphics.fillGradient(finishX, 20, 75, 28, 0, new Color(255, 0, 0).getRGB(), new Color(101, 0, 0).getRGB());
    }
}