package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

import java.util.function.Supplier;

public class TextComponent extends GuiComponent {

    private final Font font;
    private final Supplier<String> textSupplier;
    private final Supplier<Integer> colorSupplier;
    private String text;
    private int color;

    public TextComponent(Font font, Supplier<String> textSupplier, Supplier<Integer> colorSupplier,ComponentOffset offset) {
        this.font = font;
        this.textSupplier = textSupplier;
        this.colorSupplier = colorSupplier;
        this.offset = offset;
    }

    @Override
    public int getWidth() {
        this.text = this.textSupplier.get();
        this.color = colorSupplier.get();
        return this.font.width(this.text);
    }

    @Override
    public int getHeight() {
        //文字の高さはデフォルトで8px
        return font.lineHeight;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int absolutePosX, int absolutePosY) {
        guiGraphics.drawString(this.font, this.text, absolutePosX, absolutePosY, this.color);
    }

}
