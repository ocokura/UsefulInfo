package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.GuiGraphics;

public abstract class GuiComponent {

    protected ComponentOffset offset = ComponentOffset.CENTER;

    public abstract int getWidth();

    public abstract int getHeight();

    public ComponentOffset getOffset() {
        return this.offset;
    }

    public abstract void render(GuiGraphics guiGraphics, int posX, int posY);

}
