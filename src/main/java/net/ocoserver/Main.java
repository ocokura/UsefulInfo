package net.ocoserver;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.ocoserver.ViewMobHealth.GetHealth;
import net.ocoserver.ViewMobHealth.HealthHud;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class Main {

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) {
            return;
        }
        //敵を取得する
        Entity target = GetHealth.getLookingAtEntity(player, 5);

        //敵が生きてるなら体力を取得し表示 nullならhud消す
        if (target instanceof LivingEntity entity && entity.isAlive()) {
            float health = (float) Math.floor(entity.getHealth() * 10) / 10.0F;
            HealthHud.name = entity.getName();
            HealthHud.health = health;
            HealthHud.maxHealth = entity.getMaxHealth();
            HealthHud.show = true;
        } else {
            HealthHud.name = null;
            HealthHud.health = 404;
            HealthHud.maxHealth = 404;
            HealthHud.show = false;
        }
    }

    @SubscribeEvent
    public static void onRenderGuiPost(RenderGuiLayerEvent.Post event) {
        if (event.getName().equals(VanillaGuiLayers.HOTBAR)) {
            // HUDクラスの描画メソッドを呼び出す
            HealthHud.drawHud(event.getGuiGraphics());
        }
    }
}