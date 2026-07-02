package net.ocoserver.ViewArmorDurability;

import net.minecraft.world.entity.player.Player;
import net.ocoserver.Config.ConfigStructure;

public class ArmorDurabilityApp {

    private static final GetArmorInfo getInfo = new GetArmorInfo();

    public static void viewArmorDurability(Player player) {
        if (!ConfigStructure.CONFIG.isViewArmorDurability()) {
            ArmorHud.showRightSideHud = false;
            return;
        }
        ArmorHud.showRightSideHud = true;
        ArmorInfoPojo pojo = getInfo.getInfo(player);
        ArmorHud.damages = pojo.getDamages();
        ArmorHud.maxDamages = pojo.getMaxDamages();
        ArmorHud.itemStacks = pojo.getItemStacks();
    }
}
