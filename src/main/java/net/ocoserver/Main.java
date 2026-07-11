package net.ocoserver;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.ocoserver.Config.ConfigStructure;
import net.ocoserver.HudBuilder.Hud;
import net.ocoserver.ViewArmorDurability.ArmorDurabilityApp;
import net.ocoserver.ViewArmorDurability.ArmorHud;
import net.ocoserver.ViewMobHealth.MobHealthApp;
import net.ocoserver.ViewMobHealth.HealthHud;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class Main {

    private static Hud hud;
    private static boolean test = true;

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) {
            return;
        }
        MobHealthApp.viewMobHealth(player);
        ArmorDurabilityApp.viewArmorDurability(player);
    }

    @SubscribeEvent
    public static void onRenderGuiPost(RenderGuiLayerEvent.Post event) {
        if (event.getName().equals(VanillaGuiLayers.HOTBAR)) {
            if (test) {
                hud = HealthHud.getHud();
                test = false;
            }
            GuiGraphics guiGraphics = event.getGuiGraphics();
            HealthHud.render(guiGraphics, hud);
        }
    }
}