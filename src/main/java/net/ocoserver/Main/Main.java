package net.ocoserver.Main;

import net.minecraft.client.gui.GuiGraphics;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.ocoserver.HudBuilder.Hud;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class Main {

    private static final List<DrawableHud> hudList = new ArrayList<>();

    public static void registerHud(DrawableHud hud) {
        hud.createHud();
        Main.hudList.add(hud);
    }

    @SubscribeEvent
    public static void onConfigReload(ModConfigEvent.Reloading event) {
        for (int i = 0; i < hudList.size(); i++) {
            DrawableHud newHud = hudList.get(i);
            newHud.createHud();
            hudList.set(i, newHud);
        }
    }

    @SubscribeEvent
    public static void onRenderGuiPost(RenderGuiLayerEvent.Post event) {
        if (!event.getName().equals(VanillaGuiLayers.HOTBAR)) {
            return;
        }
        GuiGraphics guiGraphics = event.getGuiGraphics();
        for (DrawableHud hud : Main.hudList) {
                hud.draw(guiGraphics);
        }
    }
}