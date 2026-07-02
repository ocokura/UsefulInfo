package net.ocoserver.ViewArmorDurability;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import java.awt.*;
import java.util.List;

public class ArmorHud {

    protected static List<Integer> durability;
    protected static boolean showRightSideHud;

    private static int GUIWIDTH = 100;
    private static int GUIHEIGHT = 200;

    private static int baseX = 0;
    private static int baseY = 0;

    private static int GAP = 10;
    private final static Font font = Minecraft.getInstance().font;

    public static void drowRightSideHud(GuiGraphics guiGraphics, ArmorInfoPojo pojo) {
        if (!showRightSideHud) {
            return;
        }

        List<Integer> damages = pojo.getDamages();
        List<Integer> maxDamages = pojo.getMaxDamages();
        List<ItemStack> itemStacks = pojo.getItemStacks();

        int width = guiGraphics.guiWidth();
        int height = guiGraphics.guiHeight();
        int startX = width - GUIWIDTH;
        int startY = (height - GUIHEIGHT) / 2;
        int endX = width;
        int endY = startY + GUIHEIGHT;

        guiGraphics.fillGradient(startX, startY, endX, endY, 0, new Color(84, 84, 84).getRGB(), new Color(35, 35, 35).getRGB());

        for (int i = 0; i <= 3; i++) {
            String durability = damages.get(i) + " / " + maxDamages.get(i);
            guiGraphics.renderItem(itemStacks.get(i), baseX, baseY + GAP*i);
            guiGraphics.drawString(font, durability, baseX + GAP, baseY + GAP*i, new Color(44,44,44).getRGB());
        }


    }

}
