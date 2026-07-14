package net.ocoserver.Utils.Coordinates;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class GetCoordinatesInfo {

    public static String coordinates;

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        GetCoordinatesInfo.coordinates = "X:" + (int) Math.floor(player.getX())
                + " Y:" + (int) Math.floor(player.getY())
                + " Z:" + (int) Math.floor(player.getZ());
    }

}
