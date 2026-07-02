package net.ocoserver.ViewArmorDurability;

import net.minecraft.world.item.ItemStack;

import java.util.List;

public class ArmorInfoPojo {

    private List<Integer> damages;
    private List<Integer> maxDamages;
    private List<ItemStack> itemStacks;

    public ArmorInfoPojo(List<Integer> damages, List<Integer> maxDamages, List<ItemStack> itemStacks) {
        this.damages = damages;
        this.maxDamages = maxDamages;
        this.itemStacks = itemStacks;
    }

    public List<Integer> getDamages() {
        return this.damages;
    }

    public List<Integer> getMaxDamages() {
        return this.maxDamages;
    }

    public List<ItemStack> getItemStacks() {
        return this.itemStacks;
    }

}
