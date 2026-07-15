package net.ocoserver.Utils.Coordinates;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.ocoserver.Config.ConfigStructure;
import net.ocoserver.HudBuilder.*;
import net.ocoserver.HudBuilder.TextComponent;
import net.ocoserver.Main.DrawableHud;

import java.awt.*;

public class CoordinatesHud implements DrawableHud {

    private final Renderer renderer = new Renderer();
    private Hud hud;
    public static final int textColor = new Color(255, 255, 255).getRGB();

    public void createHud() {
        if (!ConfigStructure.CONFIG.getCoordinatesShow()) {
            return;
        }
        Font font = Minecraft.getInstance().font;
        TextComponent textComponent = new TextComponent(font,
                () -> GetCoordinatesInfo.coordinates,
                () -> CoordinatesHud.textColor,
                ComponentOffset.CENTER
                );
        ComponentGroup root = ComponentGroup.GroupBuilder.create()
                .addComponent(textComponent)
                .vertical(true)
                .padding(3,3)
                .contentOffset(ComponentOffset.CENTER)
                .build();
        this.hud = Hud.HudBuilder.create()
                .addComponentGroup(root)
                .setPos(ConfigStructure.CONFIG.getCoordinatesPosX(), ConfigStructure.CONFIG.getCoordinatesPosY())
                .setBackground(true)
                .build();
    }

    public void draw(GuiGraphics guiGraphics) {
        if (!ConfigStructure.CONFIG.getCoordinatesShow()) {
            return;
        }
        this.renderer.render(guiGraphics, this.hud);
    }

}
