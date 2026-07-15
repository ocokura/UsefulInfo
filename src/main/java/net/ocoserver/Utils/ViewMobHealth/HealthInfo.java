package net.ocoserver.Utils.ViewMobHealth;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.ocoserver.Config.ConfigStructure;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class HealthInfo {

    public static String name;
    public static String modName;
    public static float health;
    public static float maxHealth;
    public static String healthText;
    public static boolean show;

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        if (!ConfigStructure.CONFIG.getMobHealthShow()) {
            return;
        }
        float range = ConfigStructure.CONFIG.getMobHealthRange();
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        Vec3 eyePos = player.getEyePosition(1.0F);
        Vec3 lookVec = player.getViewVector(1.0F);
        Vec3 endPos = eyePos.add(lookVec.scale(range));
        AABB aabb = player.getBoundingBox().expandTowards(lookVec.scale(range)).inflate(1.0D);

        EntityHitResult hit = ProjectileUtil.getEntityHitResult(
                player, eyePos, endPos, aabb,
                e -> !e.isSpectator() && e.isPickable(), range * range
        );

        if (hit == null) {
            HealthInfo.show = false;
            return;
        }

        Entity entity = hit.getEntity();
        if (!(entity instanceof LivingEntity && entity.isAlive())) {
            HealthInfo.show = false;
            return;
        }
        var entityType = entity.getType();
        HealthInfo.name = entity.getName().getString();
        HealthInfo.modName = BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getNamespace();
        HealthInfo.health = (float) Math.floor(((LivingEntity) entity).getHealth() * 10) / 10.0F;
        HealthInfo.maxHealth = ((LivingEntity) entity).getMaxHealth();
        HealthInfo.healthText = health + " / " + maxHealth;
        HealthInfo.show = true;
    }
}
