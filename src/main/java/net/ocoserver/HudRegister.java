package net.ocoserver;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.ocoserver.ViewArmorDurability.ArmorHud;
import net.ocoserver.ViewMobHealth.HealthHud;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class HudRegister {

    @SubscribeEvent
    public static void FMLClientSetupEvent(FMLClientSetupEvent event) {
        Main.registerHud(new HealthHud());
        Main.registerHud(new ArmorHud());
    }

}
