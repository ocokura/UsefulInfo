package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComponentGroup extends GuiComponent {

    private final boolean vertical;
    private final List<GuiComponent> components;
    private final ComponentOffset offset;
    private final int paddingX;
    private final int paddingY;
    private final int gap;

    //キャッシュ getWidth/Heightしてからrenderが終わるまで保存
    private final List<Integer> componentWidths = new ArrayList<>();
    private final List<Integer> componentHeights = new ArrayList<>();
    private int groupWidth;
    private int groupHeight;


    public ComponentGroup(GroupBuilder builder) {
        this.vertical = builder.vertical;
        this.components = builder.components;
        this.offset = builder.offset;
        this.paddingX = builder.paddingX;
        this.paddingY = builder.paddingY;
        this.gap = builder.contentGap;
    }

    @Override
    public int getWidth() {
        int width;

        if (this.vertical) {

            for (GuiComponent component : this.components) {
                this.componentWidths.add(component.getWidth());
            }
            int maxWidth = Collections.max(this.componentWidths);
            width = maxWidth + this.paddingX * 2 + this.gap * (this.components.size() - 1);
        } else {

            int totalWidth = 0;
            for (GuiComponent component : this.components) {
                totalWidth += component.getWidth();
            }
            for (GuiComponent component : this.components) {
                this.componentWidths.add(component.getWidth());
            }
            width = totalWidth + this.gap * (this.components.size() - 1) + this.paddingX * 2;

        }
        this.groupWidth = width;
        return width;
    }

    @Override
    public int getHeight() {
        int height;

        if (this.vertical) {

            int totalHeight = 0;
            for (GuiComponent component : this.components) {
                totalHeight += component.getHeight();
            }
            for (GuiComponent component : this.components) {
                this.componentHeights.add(component.getHeight());
            }
            height = totalHeight + this.gap * (this.components.size() - 1) + this.paddingY * 2;


        } else {

            for (GuiComponent component : this.components) {
                this.componentHeights.add(component.getHeight());
            }
            int maxWidth = Collections.max(this.componentHeights);
            height = maxWidth + this.paddingY * 2 + this.gap * (this.components.size() - 1);

        }
        this.groupHeight = height;
        return height;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int absolutePosX, int absolutePosY) {

        int componentAbsolutePosX = absolutePosX + this.paddingX;
        int componentAbsolutePosY = absolutePosY + this.paddingY;

        for (int i = 0; i < this.components.size(); i++) {

            GuiComponent component = this.components.get(i);
            ComponentOffset offset = component.getOffset();

            if (this.vertical) {
                switch (offset) {
                    case START:
                        break;
                    case CENTER:
                        componentAbsolutePosX = ((this.groupWidth - this.componentWidths.get(i)) / 2) + absolutePosX;
                        break;
                    case END:
                        componentAbsolutePosX = absolutePosX + groupWidth - paddingX - this.componentWidths.get(i);
                        break;
                }
                component.render(guiGraphics, componentAbsolutePosX, componentAbsolutePosY);
                componentAbsolutePosY += this.gap + this.componentHeights.get(i);
            } else {
                switch (offset) {
                    case START:
                        break;
                    case CENTER:
                        componentAbsolutePosY = ((this.groupHeight - this.componentHeights.get(i)) / 2) + absolutePosY;
                        break;
                    case END:
                        componentAbsolutePosY = absolutePosY + groupHeight - paddingY - this.componentHeights.get(i);
                        break;
                }
                component.render(guiGraphics, componentAbsolutePosX, componentAbsolutePosY);
                componentAbsolutePosX += this.gap + this.componentWidths.get(i);
            }
        }
        this.componentWidths.clear();
        this.componentHeights.clear();
    }

    public static class GroupBuilder {

        private boolean vertical;
        private final List<GuiComponent> components = new ArrayList<>();
        private ComponentOffset offset;
        private int paddingX;
        private int paddingY;
        private int contentGap;

        public static GroupBuilder create() {
            return new GroupBuilder();
        }

        public GroupBuilder addComponent(GuiComponent component) {
            this.components.add(component);
            return this;
        }

        public GroupBuilder vertical(boolean vertical) {
            this.vertical = vertical;
            return this;
        }

        public GroupBuilder contentOffset(ComponentOffset offset) {
            this.offset = offset;
            return this;
        }

        public GroupBuilder padding(int paddingX, int paddingY) {
            this.paddingX = paddingX;
            this.paddingY = paddingY;
            return this;
        }

        public GroupBuilder contentGap(int gap) {
            this.contentGap = gap;
            return this;
        }

        public ComponentGroup build() {
            return new ComponentGroup(this);
        }

    }

}
