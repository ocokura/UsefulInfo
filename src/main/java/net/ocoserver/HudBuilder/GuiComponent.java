package net.ocoserver.HudBuilder;

public abstract class GuiComponent {

    protected ComponentOffset offset = ComponentOffset.CENTER;

    public abstract int getWidth();

    public abstract int getHeight();

    public ComponentOffset getOffset() {
        return this.offset;
    }

    public abstract void render(int posX, int posY);

}
