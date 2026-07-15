package net.ocoserver.Utils.SpeedMeter;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.ocoserver.Config.ConfigStructure;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class GetSpeedInfo {

    public static String speed;

    private static double fromX = 0;
    private static double fromZ = 0;

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        if (!ConfigStructure.CONFIG.getSpeedShow()) {
            return;
        }
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        double x = player.getX();
        double z = player.getZ();
        GetSpeedInfo.speed = Math.floor(Math.sqrt((x - fromX) * (x - fromX) + (z - fromZ) * (z - fromZ)) * 10) / 10 * 20 + "b/s";
        GetSpeedInfo.fromX = x;
        GetSpeedInfo.fromZ = z;
    }

}
