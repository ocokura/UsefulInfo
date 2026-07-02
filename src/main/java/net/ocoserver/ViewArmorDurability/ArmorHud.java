package net.ocoserver.ViewArmorDurability;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.awt.*;
import java.util.List;

public class ArmorHud {

    protected static List<Integer> damages;
    protected static List<Integer> maxDamages;
    protected static List<ItemStack> itemStacks;
    protected static boolean showRightSideHud = true;

    private static int GUIWIDTH = 90;
    private static int GUIHEIGHT = 90;
    private static int GAPY = 20;
    private static int GAPX = 20;

    private final static Font font = Minecraft.getInstance().font;

    public static void drowRightSideHud(GuiGraphics guiGraphics) {
        if (!showRightSideHud) {
            return;
        }
        if (damages == null) {
            return;
        }

        int width = guiGraphics.guiWidth();
        int height = guiGraphics.guiHeight();
        int startX = width - GUIWIDTH;
        int startY = (height - GUIHEIGHT) / 2;
        int endX = width;
        int endY = startY + GUIHEIGHT;

        int baseX = width - GUIWIDTH + (GUIWIDTH - 80) / 2;
        int baseY = startY + (GUIHEIGHT - 80) / 2;

        //8pxは文字の高さ

        guiGraphics.fill(startX, startY - 8, endX, startY, new Color(44, 44, 44).getRGB());
        guiGraphics.drawString(font, "防具の耐久値", startX + (90 - font.width("防具の耐久値")) / 2, startY - 8, new Color(255, 255, 255).getRGB(), true);
        guiGraphics.fillGradient(startX, startY, endX, endY, 0, new Color(84, 84, 84).getRGB(), new Color(44, 44, 44).getRGB());

        for (int i = 0; i <= 3 ; i++) {
            Integer maxDamage = maxDamages.get(i);
            int damage = damages.get(i);
            String durability = "装備なし";
            ItemStack itemStack = new ItemStack(Items.BARRIER);
            if (!maxDamage.equals(0)) {
                durability = (maxDamage - damage) + " / " + maxDamage;
                itemStack = itemStacks.get(i);
            }
            int textWidth = font.width(durability);
            int greenFinishX = (int) (((float)(maxDamage - damage) / maxDamage) * 60);
            //微調整の為に5px足す
            guiGraphics.fillGradient(baseX + GAPX, baseY + GAPY*i + 5, baseX + GAPX + 60, baseY + GAPY*i + 5 + 8, new Color(255, 0, 0).getRGB(), new Color(101, 0, 0).getRGB());
            guiGraphics.fillGradient(baseX + GAPX, baseY + GAPY*i + 5, baseX + GAPX + greenFinishX, baseY + GAPY*i + 5 + 8, new Color(26, 255, 0).getRGB(), new Color(14, 121, 0).getRGB());
            guiGraphics.renderItem(itemStack, baseX, baseY + GAPY*i);
            guiGraphics.drawString(font, durability, baseX + GAPX + (60 - textWidth) / 2, baseY + GAPY*i + 5, new Color(255, 255, 255).getRGB());
        }


    }

}
