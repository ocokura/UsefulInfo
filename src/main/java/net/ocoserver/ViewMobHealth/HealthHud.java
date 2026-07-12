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
        ComponentGroup group = ComponentGroup.GroupBuilder.create().addComponent(new HealthBarComponent(() -> HealthHud.health, () -> HealthHud.maxHealth, ComponentOffset.START))
                .addComponent(new TextComponent(font, () -> HealthHud.name, () -> HealthHud.healthColor, ComponentOffset.START)).contentOffset(ComponentOffset.CENTER).vertical(true).padding(4, 10).build();
        Hud hud = Hud.HudBuilder.create().vertical(true).setPos(0,0).setGap(15).addComponent(group).build();
        return hud;
    }

    public static void render(GuiGraphics guiGraphics, Hud hud) {
        if (show) {
            renderer.render(guiGraphics, hud);
        }
    }
}