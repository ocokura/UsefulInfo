package net.ocoserver.ViewMobHealth;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

// Java標準のColorクラス（※そのまま使用可能です）
import java.awt.Color;

public class HUD {

    public static Component name;
    public static float health;
    public static float maxHealth;
    public static boolean show;

    // NeoForge 1.21.1 では DrawContext ではなく GuiGraphics を使用します
    public static void drawHud(GuiGraphics guiGraphics) {
        if (!show) return;

        Minecraft mc = Minecraft.getInstance();

        // 1.21.1 では、テキストの横幅取得は mc.font.width() を使用します
        int entityNameTextWidth = mc.font.width(name.getString());
        int entityNameStartX = (80 - entityNameTextWidth) / 2;

        // Text.literal ではなく Component.literal を使用します
        Component healthString = Component.literal(String.format("%.1f / %.1f", health, maxHealth));
        int entityHealthTextWidth = mc.font.width(healthString.getString());
        int entityHealthStartX = ((80 - entityHealthTextWidth) / 2);

        // 各種描画メソッドは guiGraphics のものを呼び出します（引数の順番等に注意）
        // 引数: x1, y1, x2, y2, color
        guiGraphics.fill(0, 0, 80, 8, new Color(44, 44, 44).getRGB());

        // 引数: font, text, x, y, color, shadow (1.21.1では型安全のためにARGBintを直に渡します)
        guiGraphics.drawString(mc.font, name, entityNameStartX, 0, new Color(255, 255, 255).getRGB(), true);

        // fillGradient は 1.21.1 では第5引数に zLevel（通常は0でOK）を挟む必要があります
        guiGraphics.fillGradient(0, 8, 80, 40, 0, new Color(84, 84, 84).getRGB(), new Color(35, 35, 35).getRGB());
        guiGraphics.drawString(mc.font, healthString, entityHealthStartX, 20, new Color(255, 255, 255).getRGB(), true);

        float ratio = 70.0f / maxHealth;
        int finishX = (int) (5 + ratio * health);

        // 体力バーのグラデーション描画（ここも zLevel: 0 を追加）
        guiGraphics.fillGradient(5, 20, finishX, 28, 0, new Color(26, 255, 0).getRGB(), new Color(14, 121, 0).getRGB());
        guiGraphics.fillGradient(finishX, 20, 75, 28, 0, new Color(255, 0, 0).getRGB(), new Color(101, 0, 0).getRGB());
    }
}