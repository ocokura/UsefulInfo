package net.ocoserver.Utils.ViewArmorDurability;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.ocoserver.Config.ConfigStructure;
import net.ocoserver.HudBuilder.*;
import net.ocoserver.HudBuilder.TextComponent;
import net.ocoserver.Main.DrawableHud;

import java.awt.*;

public class ArmorHud implements DrawableHud {

    private static final int feet = EquipmentSlot.FEET.getIndex();
    private static final int legs = EquipmentSlot.LEGS.getIndex();
    private static final int chest = EquipmentSlot.CHEST.getIndex();
    private static final int head = EquipmentSlot.HEAD.getIndex();

    public static final int textColor = new Color(255, 255, 255).getRGB();

    private final Renderer renderer = new Renderer();
    private Hud hud;

    public void createHud() {
        if (!ConfigStructure.CONFIG.getArmorShow()) {
            return;
        }
        Font font = Minecraft.getInstance().font;

        //頭
        ComponentGroup.GroupBuilder headNestBuilder = ComponentGroup.GroupBuilder.create()
                .vertical(false)
                .contentGap(5)
                .contentOffset(ComponentOffset.CENTER);
        ComponentGroup.GroupBuilder headGroupBuilder = ComponentGroup.GroupBuilder.create()
                .vertical(true)
                .contentGap(0)
                .contentOffset(ComponentOffset.CENTER);
        HealthBarComponent headHealthBar = new HealthBarComponent(() -> GetArmorInfo.currentDamages.get(ArmorHud.head),
                () -> GetArmorInfo.maxDamages.get(ArmorHud.head), ComponentOffset.START);
        TextComponent headText = new TextComponent(font,
                () -> GetArmorInfo.damageTexts.get(head),
                () -> ArmorHud.textColor,
                ComponentOffset.START);
        ItemStackComponent itemStackComponent = new ItemStackComponent(() -> GetArmorInfo.itemStacks.get(head), ComponentOffset.CENTER);
        ComponentGroup headNest = headNestBuilder
                .addComponent(itemStackComponent)
                .addComponent(headGroupBuilder.addComponent(headText).addComponent(headHealthBar).build())
                .build();

        //胸
        ComponentGroup.GroupBuilder chestNestBuilder = ComponentGroup.GroupBuilder.create()
                .vertical(false)
                .contentGap(5)
                .contentOffset(ComponentOffset.CENTER);
        ComponentGroup.GroupBuilder chestGroupBuilder = ComponentGroup.GroupBuilder.create()
                .vertical(true)
                .contentGap(0)
                .contentOffset(ComponentOffset.CENTER);
        HealthBarComponent chestHealthBar = new HealthBarComponent(() -> GetArmorInfo.currentDamages.get(ArmorHud.chest),
                () -> GetArmorInfo.maxDamages.get(ArmorHud.chest), ComponentOffset.START);
        TextComponent chestText = new TextComponent(font,
                () -> GetArmorInfo.damageTexts.get(chest),
                () -> ArmorHud.textColor,
                ComponentOffset.START);
        ItemStackComponent chestItemStackComponent = new ItemStackComponent(() -> GetArmorInfo.itemStacks.get(chest), ComponentOffset.CENTER);
        ComponentGroup chestNest = chestNestBuilder
                .addComponent(chestItemStackComponent)
                .addComponent(chestGroupBuilder.addComponent(chestText).addComponent(chestHealthBar).build())
                .build();

        //脚
        ComponentGroup.GroupBuilder legsNestBuilder = ComponentGroup.GroupBuilder.create()
                .vertical(false)
                .contentGap(5)
                .contentOffset(ComponentOffset.CENTER);
        ComponentGroup.GroupBuilder legsGroupBuilder = ComponentGroup.GroupBuilder.create()
                .vertical(true)
                .contentGap(0)
                .contentOffset(ComponentOffset.CENTER);
        HealthBarComponent legsHealthBar = new HealthBarComponent(() -> GetArmorInfo.currentDamages.get(ArmorHud.legs),
                () -> GetArmorInfo.maxDamages.get(ArmorHud.legs), ComponentOffset.START);
        TextComponent legsText = new TextComponent(font,
                () -> GetArmorInfo.damageTexts.get(legs),
                () -> ArmorHud.textColor,
                ComponentOffset.START);
        ItemStackComponent legsItemStackComponent = new ItemStackComponent(() -> GetArmorInfo.itemStacks.get(legs), ComponentOffset.CENTER);
        ComponentGroup legsNest = legsNestBuilder
                .addComponent(legsItemStackComponent)
                .addComponent(legsGroupBuilder.addComponent(legsText).addComponent(legsHealthBar).build())
                .build();

        //足
        ComponentGroup.GroupBuilder feetNestBuilder = ComponentGroup.GroupBuilder.create()
                .vertical(false)
                .contentGap(5)
                .contentOffset(ComponentOffset.CENTER);
        ComponentGroup.GroupBuilder feetGroupBuilder = ComponentGroup.GroupBuilder.create()
                .vertical(true)
                .contentGap(0)
                .contentOffset(ComponentOffset.CENTER);
        HealthBarComponent feetHealthBar = new HealthBarComponent(() -> GetArmorInfo.currentDamages.get(ArmorHud.feet),
                () -> GetArmorInfo.maxDamages.get(ArmorHud.feet), ComponentOffset.START);
        TextComponent feetText = new TextComponent(font,
                () -> GetArmorInfo.damageTexts.get(feet),
                () -> ArmorHud.textColor,
                ComponentOffset.START);
        ItemStackComponent feetItemStackComponent = new ItemStackComponent(() -> GetArmorInfo.itemStacks.get(feet), ComponentOffset.CENTER);
        ComponentGroup feetNest = feetNestBuilder
                .addComponent(feetItemStackComponent)
                .addComponent(feetGroupBuilder.addComponent(feetText).addComponent(feetHealthBar).build())
                .build();

        ComponentGroup root = ComponentGroup.GroupBuilder.create()
                .addComponent(headNest)
                .addComponent(chestNest)
                .addComponent(legsNest)
                .addComponent(feetNest)
                .vertical(true)
                .padding(5, 5)
                .contentGap(8)
                .build();

        this.hud = Hud.HudBuilder.create()
                .addComponentGroup(root)
                .setPos(ConfigStructure.CONFIG.getArmorPosX(), ConfigStructure.CONFIG.getArmorPosY())
                .setBackground(true)
                .build();

    }

    public void draw(GuiGraphics guiGraphics) {
        if (!ConfigStructure.CONFIG.getArmorShow()) {
            return;
        }
        this.renderer.render(guiGraphics, this.hud);
    }


}
