package net.ocoserver.ViewMobHealth;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.ocoserver.HudBuilder.*;
import net.ocoserver.HudBuilder.TextComponent;

import java.awt.*;

public class HealthHud {

    public static String name;
    public static float health;
    public static float maxHealth;
    public static boolean show;
    public static final Renderer renderer = new Renderer();

    public static int healthColor = new Color(255, 255, 255).getRGB();

    private static final Font font = Minecraft.getInstance().font;

    public static Hud getHud() {
        ComponentGroup group = ComponentGroup.GroupBuilder.create().addComponent(new HealthBarComponent(() -> HealthHud.health, () -> HealthHud.maxHealth, ComponentOffset.CENTER))
                .addComponent(new TextComponent(font, () -> HealthHud.name, () -> HealthHud.healthColor, ComponentOffset.CENTER)).contentOffset(ComponentOffset.START).vertical(true).padding(0, 0)
                .contentGap(5).build();
        ComponentGroup group2 = ComponentGroup.GroupBuilder.create().addComponent(new HealthBarComponent(() -> HealthHud.health, () -> HealthHud.maxHealth, ComponentOffset.CENTER))
                .addComponent(new TextComponent(font, () -> HealthHud.name, () -> HealthHud.healthColor, ComponentOffset.CENTER)).contentOffset(ComponentOffset.END).vertical(false).padding(0, 0)
                .contentGap(5).build();
        ComponentGroup root = ComponentGroup.GroupBuilder.create().addComponent(group).addComponent(group2).contentOffset(ComponentOffset.CENTER).vertical(true).padding(10,10).build();
        Hud hud = Hud.HudBuilder.create().setPos(0,0).addComponentGroup(root)
                .setBackground(true).build();
        return hud;
    }

    public static void render(GuiGraphics guiGraphics, Hud hud) {
        if (show) {
            renderer.render(guiGraphics, hud);
        }
    }
}