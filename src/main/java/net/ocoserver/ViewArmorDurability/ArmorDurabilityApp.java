package net.ocoserver.ViewArmorDurability;

import net.minecraft.world.entity.player.Player;

public class ArmorDurabilityApp {

    private static final GetArmorInfo getInfo = new GetArmorInfo();

    public static void viewArmorDurability(Player player) {
        ArmorInfoPojo pojo = getInfo.getInfo(player);
        ArmorHud.damages = pojo.getDamages();
        ArmorHud.maxDamages = pojo.getMaxDamages();
        ArmorHud.itemStacks = pojo.getItemStacks();
    }

}
