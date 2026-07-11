package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

public class ItemStackComponent extends GuiComponent {

    private final Supplier<ItemStack> supplier;

    public ItemStackComponent(Supplier<ItemStack> supplier, ComponentOffset offset) {
        this.supplier = supplier;
        this.offset = offset;
    }

    @Override
    public int getWidth() {
        //デフォルトで幅は16ピクセル
        return 16;
    }

    @Override
    public int getHeight() {
        //デフォルトで高さは16ピクセル
        return 16;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int absolutePosX, int absolutePosY) {
        guiGraphics.renderItem(this.supplier.get(), absolutePosX, absolutePosY);
    }

}
