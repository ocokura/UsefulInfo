package net.ocoserver.ViewArmorDurability;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.ocoserver.Config.ConfigStructure;

import java.awt.*;
import java.util.List;

public class ArmorHud {

    //必要なデータ
    protected static List<Integer> damages;
    protected static List<Integer> maxDamages;
    protected static List<ItemStack> itemStacks;
    protected static boolean showRightSideHud = true;

    //固有データ
    private static int guiWidth = 90;
    private static int guiHeight = 98;
    private static int gapY = 20;
    private static int gapX = 20;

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
        int startX = (int)((width - guiWidth) * (ConfigStructure.CONFIG.getArmorDurabilityPosX() / 100.0));

        int startY = (int)((height - guiHeight) * (ConfigStructure.CONFIG.getArmorDurabilityPosY() / 100.0));
        int endX = startX + guiWidth;
        int endY = startY + guiHeight;

        int baseX = startX + (guiWidth - 80) / 2;
        int baseY = startY + 4 + (guiHeight - 80) / 2;

        //8pxは文字の高さ
        guiGraphics.fill(startX, startY, endX, startY + 8, new Color(44, 44, 44).getRGB());
        guiGraphics.drawString(font, "防具の耐久値", startX + (90 - font.width("防具の耐久値")) / 2, startY, new Color(255, 255, 255).getRGB(), true);
        guiGraphics.fillGradient(startX, startY + 8, endX, endY, 0, new Color(84, 84, 84).getRGB(), new Color(44, 44, 44).getRGB());

        for (int i = 0; i <= 3 ; i++) {

            Integer maxDamage = maxDamages.get(i);
            int damage = damages.get(i);
            String durability = "装備なし";
            ItemStack itemStack = new ItemStack(Items.BARRIER);
            int greenFinishX = 0;

            if (!maxDamage.equals(0)) {
                durability = (maxDamage - damage) + " / " + maxDamage;
                itemStack = itemStacks.get(i);
                greenFinishX = (int) (((float)(maxDamage - damage) / maxDamage) * 60);
            }
            int textWidth = font.width(durability);

            int deltaY = gapY *i + 5;
            //微調整の為に5px足す
            guiGraphics.fillGradient(baseX + gapX, baseY + deltaY, baseX + gapX + 60, baseY + deltaY + 8, new Color(255, 0, 0).getRGB(), new Color(101, 0, 0).getRGB());
            guiGraphics.fillGradient(baseX + gapX, baseY + deltaY, baseX + gapX + greenFinishX, baseY + deltaY + 8, new Color(26, 255, 0).getRGB(), new Color(14, 121, 0).getRGB());
            guiGraphics.renderItem(itemStack, baseX, baseY + gapY *i);
            guiGraphics.drawString(font, durability, baseX + gapX + (60 - textWidth) / 2, baseY + deltaY, new Color(255, 255, 255).getRGB());
        }


    }

}
