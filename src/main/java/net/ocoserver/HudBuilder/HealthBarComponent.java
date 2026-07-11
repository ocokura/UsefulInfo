package net.ocoserver.HudBuilder;

import java.util.function.Supplier;

public class HealthBarComponent extends GuiComponent {

    private final Supplier<Float> currentSupplier;
    private final Supplier<Float> maxSupplier;
    private final int width;

    public HealthBarComponent(Supplier<Float> currentSupplier, Supplier<Float> maxSupplier, int width, ComponentOffset offset) {
        this.currentSupplier = currentSupplier;
        this.maxSupplier = maxSupplier;
        this.width = width;
        this.offset = offset;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getHeight() {
        //体力バーのデフォルトの高さは8px
        return 8;
    }

    @Override
    public void render(int absolutePosX, int absolutePosY) {

    }

}
