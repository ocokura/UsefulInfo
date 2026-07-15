package net.ocoserver.Utils.ViewMobHealth;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.ocoserver.Config.ConfigStructure;
import net.ocoserver.HudBuilder.*;
import net.ocoserver.HudBuilder.TextComponent;
import net.ocoserver.Main.DrawableHud;

import java.awt.*;

public class HealthHud implements DrawableHud {

    public final Renderer renderer = new Renderer();
    private Hud hud;

    public static int WHITE = new Color(255, 255, 255).getRGB();
    public static int BLUE = new Color(49, 75, 255).getRGB();

    public void createHud() {
        if (!ConfigStructure.CONFIG.getMobHealthShow()) {
            return;
        }
        Font font = Minecraft.getInstance().font;
        GuiComponent healthBar = new HealthBarComponent(() -> HealthInfo.health, () -> HealthInfo.maxHealth, ComponentOffset.START);
        GuiComponent healthText = new TextComponent(font, () -> HealthInfo.healthText, () -> HealthHud.WHITE, ComponentOffset.START);
        GuiComponent name = new TextComponent(font, () -> HealthInfo.name, () -> HealthHud.WHITE, ComponentOffset.START);
        GuiComponent modName = new TextComponent(font, () -> HealthInfo.modName, () -> HealthHud.BLUE, ComponentOffset.START);
        ComponentGroup group = ComponentGroup.GroupBuilder.create()
                .addComponent(name)
                .addComponent(healthText)
                .addComponent(healthBar)
                .contentOffset(ComponentOffset.START)
                .vertical(true)
                .padding(0, 0)
                .contentGap(3)
                .build();
        ComponentGroup root = ComponentGroup.GroupBuilder.create()
                .addComponent(group)
                .addComponent(modName)
                .contentOffset(ComponentOffset.START)
                .vertical(true)
                .padding(6,6)
                .contentGap(5)
                .build();
        this.hud = Hud.HudBuilder.create()
                .setPos(ConfigStructure.CONFIG.getMobHealthPosX(), ConfigStructure.CONFIG.getMobHealthPosY())
                .addComponentGroup(root)
                .setBackground(true)
                .build();
    }

    public void draw(GuiGraphics guiGraphics) {
        if (!ConfigStructure.CONFIG.getMobHealthShow()) {
            return;
        }
        if (HealthInfo.show) {
            this.renderer.render(guiGraphics, this.hud);
        }
    }
}