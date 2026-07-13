package net.ocoserver;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.ocoserver.ViewArmorDurability.ArmorDurabilityApp;
import net.ocoserver.ViewMobHealth.HealthHud;
import net.ocoserver.ViewMobHealth.HealthInfo;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class Main {

    private static HealthHud healthHud;

    @SubscribeEvent
    public static void FMLClientSetupEvent(FMLClientSetupEvent event) {
        Main.healthHud = new HealthHud();
        Main.healthHud.createHud();
    }

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) {
            return;
        }
        HealthInfo.setData(player, 10);
        ArmorDurabilityApp.viewArmorDurability(player);
    }

    @SubscribeEvent
    public static void onRenderGuiPost(RenderGuiLayerEvent.Post event) {
        if (event.getName().equals(VanillaGuiLayers.HOTBAR)) {

            GuiGraphics guiGraphics = event.getGuiGraphics();
            healthHud.draw(guiGraphics);
        }
    }
}