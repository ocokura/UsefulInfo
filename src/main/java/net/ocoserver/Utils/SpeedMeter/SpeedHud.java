package net.ocoserver.Utils.SpeedMeter;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.ocoserver.Config.ConfigStructure;
import net.ocoserver.HudBuilder.*;
import net.ocoserver.HudBuilder.TextComponent;
import net.ocoserver.Main.DrawableHud;

import java.awt.*;

public class SpeedHud implements DrawableHud {

    private final Renderer renderer = new Renderer();
    public static final int textColor = new Color(255, 255, 255).getRGB();
    private Hud hud;

    public void createHud() {
        if (!ConfigStructure.CONFIG.getSpeedShow()) {
            return;
        }
        Font font = Minecraft.getInstance().font;
        TextComponent textComponent = new TextComponent(font, () -> GetSpeedInfo.speed, () -> SpeedHud.textColor, ComponentOffset.CENTER);
        ComponentGroup root = ComponentGroup.GroupBuilder.create()
                .addComponent(textComponent)
                .vertical(true)
                .padding(3,3)
                .contentOffset(ComponentOffset.CENTER)
                .build();
        this.hud = Hud.HudBuilder.create()
                .addComponentGroup(root)
                .setPos(ConfigStructure.CONFIG.getSpeedPosX(), ConfigStructure.CONFIG.getSpeedPosY())
                .setBackground(true)
                .build();
    }

    public void draw(GuiGraphics guiGraphics) {
        if (!ConfigStructure.CONFIG.getSpeedShow()) {
            return;
        }
        this.renderer.render(guiGraphics, this.hud);
    }

}
