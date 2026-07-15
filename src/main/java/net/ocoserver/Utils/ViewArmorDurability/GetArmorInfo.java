package net.ocoserver.Utils.ViewArmorDurability;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.ocoserver.Config.ConfigStructure;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = "usefulinfo", value = Dist.CLIENT)
public class GetArmorInfo {

    private final static ItemStack barrier = new ItemStack(Items.BARRIER);

    public static List<Float> currentDamages = new ArrayList<>();
    public static List<Float> maxDamages = new ArrayList<>();
    public static List<String> damageTexts = new ArrayList<>();
    public static List<ItemStack> itemStacks = new ArrayList<>();

    private static final List<Integer> slotNumbers = new ArrayList<>();

    static  {
        GetArmorInfo.slotNumbers.add(EquipmentSlot.FEET.getIndex());
        GetArmorInfo.slotNumbers.add(EquipmentSlot.LEGS.getIndex());
        GetArmorInfo.slotNumbers.add(EquipmentSlot.CHEST.getIndex());
        GetArmorInfo.slotNumbers.add(EquipmentSlot.HEAD.getIndex());
        for (int i = 0; i <= 3; i++) {
            currentDamages.add(0f);
            maxDamages.add(0f);
            damageTexts.add("No Data");
            itemStacks.add(barrier);
        }
    }

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        if (!ConfigStructure.CONFIG.getArmorShow()) {
            return;
        }
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        Inventory inventory = player.getInventory();

        for (int slotNum : GetArmorInfo.slotNumbers) {
            ItemStack itemStack = inventory.getArmor(slotNum);
            int maxDamage = itemStack.getMaxDamage();
            int currentDamage = maxDamage - itemStack.getDamageValue();

            currentDamages.set(slotNum, (float) currentDamage);
            maxDamages.set(slotNum ,(float) maxDamage);
            if (maxDamage == 0) {
                damageTexts.set(slotNum, "No Data");
            } else {
                damageTexts.set(slotNum, currentDamage + " / " + maxDamage);
            }

            if (itemStack == ItemStack.EMPTY) {
                itemStacks.set(slotNum ,barrier);
            } else {
                itemStacks.set(slotNum ,itemStack);
            }
        }
    }
}
