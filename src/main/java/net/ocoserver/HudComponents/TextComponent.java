package net.ocoserver.HudComponents;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

import java.awt.*;
import java.util.function.Supplier;

public class TextComponent extends HudComponent {

    private final Supplier<String> textSup;
    private static final int whiteColor = new Color(255, 255, 255).getRGB();
    private static final Font font = Minecraft.getInstance().font;

    public TextComponent(int relativePosX, int relativePosY, Supplier<String> textSup) {
        this.relativePosX = relativePosX;
        this.relativePosY = relativePosY;
        this.width = 75;
        this.textSup = textSup;
    }

    @Override
    public void render(GuiGraphics guiGraphics) {
        guiGraphics.drawString(font, textSup.get(), this.calcedPosX, this.calcedPosY ,whiteColor);
    }

}
