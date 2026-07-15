package net.ocoserver.Utils.Direction;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.ocoserver.Config.ConfigStructure;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class GetDirectionInfo {

    public static String direction;

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        if (!ConfigStructure.CONFIG.getDirectionShow()) {
            return;
        }
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }

        GetDirectionInfo.direction = player.getDirection().getName();
    }

}
