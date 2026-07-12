package net.ocoserver.HudBuilder;

import java.util.ArrayList;
import java.util.List;

public class Hud {

    protected final boolean background;
    protected final boolean vertical;
    protected final int gap;
    protected final int posX;
    protected final int posY;
    protected final int paddingX;
    protected final int paddingY;
    protected final List<GuiComponent> components;

    public Hud(HudBuilder builder) {
        this.background = builder.background;
        this.vertical = builder.vertical;
        this.gap = builder.gap;
        this.posX = builder.posX;
        this.posY = builder.posY;
        this.paddingX = builder.paddingX;
        this.paddingY = builder.paddingY;
        this.components = builder.components;
    }

    public static class HudBuilder {

        private boolean background;
        private boolean vertical;
        private int paddingX;
        private int paddingY;
        private int gap;
        private int posX;
        private int posY;
        private final List<GuiComponent> components = new ArrayList<>();

        public static HudBuilder create() {
            return new HudBuilder();
        }

        public HudBuilder setPos(int posX, int posY) {
            this.posX = posX;
            this.posY = posY;
            return this;
        }

        public HudBuilder vertical(boolean vertical) {
            this.vertical = vertical;
            return this;
        }

        public HudBuilder setGap(int gap) {
            this.gap = gap;
            return this;
        }

        public HudBuilder setPadding(int paddingX, int paddingY) {
            this.paddingX = paddingX;
            this.paddingY = paddingY;
            return this;
        }

        public HudBuilder setBackground(boolean setBackground) {
            this.background = setBackground;
            return this;
        }

        public HudBuilder addComponent(GuiComponent component) {
            this.components.add(component);
            return this;
        }

        public Hud build() {
            return new Hud(this);
        }

    }

}
