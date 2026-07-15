package net.ocoserver.Utils.Coordinates;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.ocoserver.Config.ConfigStructure;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class GetCoordinatesInfo {

    public static String coordinates;

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        if (!ConfigStructure.CONFIG.getCoordinatesShow()) {
            return;
        }
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        GetCoordinatesInfo.coordinates = "X:" + (int) Math.floor(player.getX())
                + " Y:" + (int) Math.floor(player.getY())
                + " Z:" + (int) Math.floor(player.getZ());
    }

}
