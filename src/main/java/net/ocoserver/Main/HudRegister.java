package net.ocoserver.Main;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.ocoserver.Utils.Direction.DirectionHud;
import net.ocoserver.Utils.FPS.FpsHud;
import net.ocoserver.Utils.SpeedMeter.SpeedHud;
import net.ocoserver.Utils.ViewArmorDurability.ArmorHud;
import net.ocoserver.Utils.ViewMobHealth.HealthHud;
import net.ocoserver.Utils.Coordinates.CoordinatesHud;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class HudRegister {

    @SubscribeEvent
    public static void FMLClientSetupEvent(FMLClientSetupEvent event) {
        Main.registerHud(new HealthHud());
        Main.registerHud(new ArmorHud());
        Main.registerHud(new CoordinatesHud());
        Main.registerHud(new SpeedHud());
        Main.registerHud(new FpsHud());
        Main.registerHud(new DirectionHud());
    }
}
