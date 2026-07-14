package net.ocoserver.HudBuilder;

public class Hud {

    protected final boolean background;
    protected final int posX;
    protected final int posY;
    protected final ComponentGroup componentGroup;

    public Hud(HudBuilder builder) {
        this.background = builder.background;
        this.posX = builder.posX;
        this.posY = builder.posY;
        this.componentGroup = builder.componentGroup;
    }

    public static class HudBuilder {

        private boolean background = true;
        private int posX = 0;
        private int posY = 0;
        private ComponentGroup componentGroup;

        public static HudBuilder create() {
            return new HudBuilder();
        }

        public HudBuilder setPos(int posX, int posY) {
            this.posX = posX;
            this.posY = posY;
            return this;
        }

        public HudBuilder setBackground(boolean setBackground) {
            this.background = setBackground;
            return this;
        }

        public HudBuilder addComponentGroup(ComponentGroup componentGroup) {
            this.componentGroup = componentGroup;
            return this;
        }

        public Hud build() {
            return new Hud(this);
        }

    }

}
