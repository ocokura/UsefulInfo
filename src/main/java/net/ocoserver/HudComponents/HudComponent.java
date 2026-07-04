package net.ocoserver.HudComponents;

import net.minecraft.client.gui.GuiGraphics;

public abstract class HudComponent {

    protected int relativePosX;
    protected int relativePosY;
    protected int width;
    protected int calcedPosX;
    protected int calcedPosY;

    public Integer getPosX() {
        return this.relativePosX;
    }

    public Integer getPosY() {
        return this.relativePosY;
    }

    public Integer getWidth() {
        return this.width;
    }

    public void setCalcedValue(int calcedPosX, int calcedPosY) {
        this.calcedPosX = calcedPosX;
        this.calcedPosY = calcedPosY;
    }

    public abstract void render(GuiGraphics guiGraphics);

}
