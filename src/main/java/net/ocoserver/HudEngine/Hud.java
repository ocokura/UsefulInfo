package net.ocoserver.HudEngine;

import net.minecraft.client.gui.Font;
import net.ocoserver.HudComponents.HudComponent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hud {

    protected final Font font;
    protected final String title;
    protected final int titlePosX;
    protected final int basePosX;
    protected final int basePosY;
    protected final int padding;
    protected final int componentStartPosX;
    protected final int componentStartPosY;
    protected final int componentHeight;
    protected final int componentGap;
    protected final int endPosX;
    protected final int endPosY;
    protected final List<HudComponent> components;

    public Hud(HudBuilder builder) {
        this.font = builder.font;
        this.title = builder.title;
        this.titlePosX = builder.titlePosX;
        this.basePosX = builder.posX;
        this.basePosY = builder.posY;
        this.padding = builder.padding;
        this.componentStartPosX = builder.componentStartPosX;
        this.componentStartPosY = builder.componentStartPosY;
        this.componentHeight = builder.componentHeight;
        this.componentGap = builder.componentGap;
        this.endPosX = builder.endPosX;
        this.endPosY = builder.endPosY;
        this.components = builder.components;
    }

    public static class HudBuilder {

        private Font font;
        private int padding = 5;
        private int gap;
        private int posX;
        private int posY;
        private boolean vertical;
        private String title;
        private final List<HudComponent> components = new ArrayList<>();

        private int componentStartPosX;
        private int componentStartPosY;
        private int componentHeight = 8;
        private int componentGap;
        private int endPosX;
        private int endPosY;
        private int titlePosX;

        public static HudBuilder create() {
            return new HudBuilder();
        }

        public HudBuilder setTitle(String title) {
            this.title = title;
            return this;
        }

        //必ず各HUDのコンポーネントを追加する。背景だけのHUDはクラッシュの危険性
        public HudBuilder addComponents(HudComponent components) {
            this.components.add(components);
            return this;
        }

        public HudBuilder setPos(int posX, int posY) {
            this.posX = posX;
            this.posY = posY;
            return this;
        }

        public HudBuilder setPadding(int padding) {
            this.padding = padding;
            return this;
        }

        public HudBuilder setComponentGap(int gap) {
            this.gap = gap;
            return this;
        }

        public HudBuilder setFont(Font font) {
            this.font = font;
            return this;
        }

        public HudBuilder vertical(boolean state) {
            this.vertical = state;
            return this;
        }

        public Hud build() {

            this.componentStartPosX = this.posX + padding;
            this.componentStartPosY = this.posY + this.componentHeight + padding;
            this.componentGap = componentHeight + this.gap;
            List<Integer> componentsPosX = new ArrayList<>();
            List<Integer> componentsPosY = new ArrayList<>();

            for (int i = 0; i < this.components.size(); i++) {
                HudComponent component = this.components.get(i);
                int calcedPosX;
                int calcedPosY;

                if (this.vertical) {
                    calcedPosX = component.getPosX() + componentStartPosX;
                    calcedPosY = component.getPosY() + componentStartPosY + componentGap * i;
                } else {
                    calcedPosX = component.getPosX() + componentStartPosX + componentGap * i;
                    calcedPosY = component.getPosY() + componentStartPosY;
                }

                component.setCalcedValue(calcedPosX, calcedPosY);

                componentsPosX.add(calcedPosX);
                componentsPosY.add(calcedPosY);
            }

            this.endPosX = Collections.max(componentsPosX);
            this.endPosY = Collections.max(componentsPosY);
            this.titlePosX = ((endPosX - posX - font.width(title)) / 2) + posX;

            return new Hud(this);
        }
    }
}
