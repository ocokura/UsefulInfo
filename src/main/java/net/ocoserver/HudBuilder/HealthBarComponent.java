package net.ocoserver.HudBuilder;

import net.minecraft.client.gui.GuiGraphics;

import java.awt.*;
import java.util.function.Supplier;

public class HealthBarComponent extends GuiComponent {

    private final Supplier<Float> currentSupplier;
    private final Supplier<Float> maxSupplier;

    public HealthBarComponent(Supplier<Float> currentSupplier, Supplier<Float> maxSupplier, ComponentOffset offset) {
        this.currentSupplier = currentSupplier;
        this.maxSupplier = maxSupplier;
        this.offset = offset;
    }

    @Override
    public int getWidth() {
        //体力バーの横幅は75px
        return 75;
    }

    @Override
    public int getHeight() {
        //体力バーのデフォルトの高さは8px
        return 8;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int absolutePosX, int absolutePosY) {
        float ratio = 100f / this.maxSupplier.get();
        int finishX = (int) (ratio * this.currentSupplier.get());
        guiGraphics.fillGradient(absolutePosX, absolutePosY, absolutePosX + 8, absolutePosY + 75, 0, new Color(255, 0, 0).getRGB(), new Color(101, 0, 0).getRGB());
        guiGraphics.fillGradient(absolutePosX, absolutePosY, absolutePosX + finishX, absolutePosY + 75, 0, new Color(26, 255, 0).getRGB(), new Color(14, 121, 0).getRGB());
    }

}
