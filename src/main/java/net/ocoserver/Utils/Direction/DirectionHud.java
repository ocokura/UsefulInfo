package net.ocoserver.Utils.Direction;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.ocoserver.Config.ConfigStructure;
import net.ocoserver.HudBuilder.*;
import net.ocoserver.HudBuilder.TextComponent;
import net.ocoserver.Main.DrawableHud;
import net.ocoserver.Utils.Coordinates.CoordinatesHud;

import java.awt.*;

public class DirectionHud implements DrawableHud {

    private final Renderer renderer = new Renderer();
    private Hud hud;
    public static final int textColor = new Color(255, 255, 255).getRGB();

    public void createHud() {
        if (!ConfigStructure.CONFIG.getDirectionShow()) {
            return;
        }
        Font font = Minecraft.getInstance().font;
        net.ocoserver.HudBuilder.TextComponent textComponent = new TextComponent(font,
                () -> GetDirectionInfo.direction,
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
                .setPos(ConfigStructure.CONFIG.getDirectionPosX(), ConfigStructure.CONFIG.getDirectionPosY())
                .setBackground(true)
                .build();
    }

    public void draw(GuiGraphics guiGraphics) {
        if (!ConfigStructure.CONFIG.getDirectionShow()) {
            return;
        }
        this.renderer.render(guiGraphics, this.hud);
    }

}
