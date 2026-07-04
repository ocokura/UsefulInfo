package net.ocoserver.HudComponents;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

public class ItemImgComponent extends HudComponent {

    private final Supplier<ItemStack> itemStackSup;

    public ItemImgComponent(int relativePosX, int relativePosY, Supplier<ItemStack> itemStackSup) {
        this.relativePosX = relativePosX;
        this.relativePosY = relativePosY;
        this.width = 16;
        this.itemStackSup = itemStackSup;
    }

    @Override
    public void render(GuiGraphics guiGraphics) {
        guiGraphics.renderItem(itemStackSup.get(), this.calcedPosX, this.calcedPosY);
    }

}
