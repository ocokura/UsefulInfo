package net.ocoserver.HudComponents;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

import java.awt.*;
import java.util.function.Supplier;

public class HpBarComponent extends HudComponent {

    private final Supplier<Float> currentHealthSup;
    private final Supplier<Float> maxHealthSup;
    private static final int healthDamagedColorFrom = new Color(255, 0, 0).getRGB();
    private static final int healthDamagedColorTo = new Color(101, 0, 0).getRGB();
    private static final int healthColorFrom = new Color(26, 255, 0).getRGB();
    private static final int healthColorTo = new Color(14, 121, 0).getRGB();

    private static final int whiteColor = new Color(255, 255, 255).getRGB();
    private static final Font font = Minecraft.getInstance().font;

    public HpBarComponent(int relativePosX, int relativePosY, Supplier<Float> currentHealthSup, Supplier<Float> maxHealthSup) {
        this.relativePosX = relativePosX;
        this.relativePosY = relativePosY;
        this.width = 75;
        this.currentHealthSup = currentHealthSup;
        this.maxHealthSup = maxHealthSup;
    }

    @Override
    public void render(GuiGraphics guiGraphics) {
        float ratio = this.getWidth().floatValue() / maxHealthSup.get();
        int finishX = (int) (ratio * currentHealthSup.get());
        guiGraphics.fillGradient(this.calcedPosX, this.calcedPosY, this.calcedPosX + this.width, this.calcedPosY + 8, healthDamagedColorFrom, healthDamagedColorTo);
        guiGraphics.fillGradient(this.calcedPosX, this.calcedPosY, this.calcedPosX + finishX, this.calcedPosY + 8, healthColorFrom, healthColorTo);
        String text = String.format("%.1f / %.1f", currentHealthSup.get(), maxHealthSup.get());
        int textWidth = font.width(text);
        guiGraphics.drawString(font, text, this.calcedPosX + ((this.width - textWidth) / 2), this.calcedPosY, new Color(255, 255, 255).getRGB(), true);
    }

}