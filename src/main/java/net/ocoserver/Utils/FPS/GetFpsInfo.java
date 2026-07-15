package net.ocoserver.Utils.FPS;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.ocoserver.Config.ConfigStructure;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class GetFpsInfo {

    public static String fps = "no data";

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        if (!ConfigStructure.CONFIG.getFpsShow()) {
            return;
        }
        GetFpsInfo.fps = Minecraft.getInstance().getFps() + "fps";
    }


}
