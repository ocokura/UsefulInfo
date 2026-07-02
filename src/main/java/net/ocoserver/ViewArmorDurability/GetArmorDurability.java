package net.ocoserver.ViewArmorDurability;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class GetArmorDurability {

    private final List<Integer> slotNumbers = new ArrayList<>();

    public GetArmorDurability() {
        this.slotNumbers.add(EquipmentSlot.FEET.getIndex());
        this.slotNumbers.add(EquipmentSlot.LEGS.getIndex());
        this.slotNumbers.add(EquipmentSlot.CHEST.getIndex());
        this.slotNumbers.add(EquipmentSlot.HEAD.getIndex());
    }

    public ArmorInfoPojo getArmorDurability(Player player) {
        List<Integer> damages = new ArrayList<>();
        List<Integer> maxDamages = new ArrayList<>();
        List<ItemStack> itemStacks = new ArrayList<>();
        Inventory inventory = player.getInventory();

        for (Integer slotNum : this.slotNumbers) {
            ItemStack itemStack = inventory.getArmor(slotNum);
            damages.add(itemStack.getDamageValue());
            maxDamages.add(itemStack.getMaxDamage());
            itemStacks.add(itemStack);
        }

        return new ArmorInfoPojo(damages, maxDamages, itemStacks);
    }

}
