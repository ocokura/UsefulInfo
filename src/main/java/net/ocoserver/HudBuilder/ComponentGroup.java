package net.ocoserver.HudBuilder;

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

    private final List<Integer> componentWidths = new ArrayList<>();
    private final List<Integer> componentHeights = new ArrayList<>();

    //キャッシュ getWidth/Heightが呼ばれたら更新される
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
            this.componentWidths.clear();
            width = maxWidth + this.paddingX * 2;

        } else {

            int totalWidth = 0;
            for (GuiComponent component : this.components) {
                totalWidth += component.getWidth();
            }
            width = totalWidth;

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
                totalHeight += component.getWidth();
            }
            height = totalHeight;


        } else {

            for (GuiComponent component : this.components) {
                this.componentWidths.add(component.getHeight());
            }
            int maxWidth = Collections.max(this.componentWidths);
            this.componentWidths.clear();
            height = maxWidth + this.paddingY * 2;

        }
        this.groupHeight = height;
        return height;
    }

    @Override
    public void render(int posX, int posY) {
        for (GuiComponent component : this.components) {

            ComponentOffset offset = component.getOffset();
            int contentPosX;
            int contentPosY;
        }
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
