package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.Font;

import java.util.function.Supplier;

public class TextComponent extends GuiComponent {

    private final Font font;
    private final Supplier<String> supplier;
    private String text;

    public TextComponent(Font font, Supplier<String> supplier, ComponentOffset offset) {
        this.font = font;
        this.supplier = supplier;
        this.offset = offset;
    }

    @Override
    public int getWidth() {
        if (this.text == null) {
            this.text = this.supplier.get();
        }
        return this.font.width(this.text);
    }

    @Override
    public int getHeight() {
        //文字の高さはデフォルトで8px
        return 8;
    }

    @Override
    public void render(int absolutePosX, int absolutePosY) {
        String text = this.text;
        this.text = null;
    }

}
