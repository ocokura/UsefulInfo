package net.ocoserver.ViewMobHealth;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.ocoserver.Config.ConfigStructure;

public class MobHealthApp {

    public static void viewMobHealth(Player player) {

        if (!ConfigStructure.CONFIG.isViewMobHealth()) {
            HealthHud.show = false;
            return;
        }

        Entity target = GetHealth.getLookingAtEntity(player, ConfigStructure.CONFIG.getViewMobHealthRange());

        if (target instanceof LivingEntity entity && entity.isAlive()) {
            float health = (float) Math.floor(entity.getHealth() * 10) / 10.0F;
            HealthHud.name = entity.getName().getString();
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
}
