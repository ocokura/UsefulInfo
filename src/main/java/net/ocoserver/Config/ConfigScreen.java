package net.ocoserver.Config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ConfigScreen {

    public static Screen createCategoryScreen(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent).setTitle(Component.translatable("usefulinfo.config.category_screen_title"));

        //カテゴリ追加
        ConfigCategory general = builder.getOrCreateCategory(Component.translatable("usefulinfo.config.category.general"));
        ConfigCategory viewMobHealth = builder.getOrCreateCategory(Component.translatable("usefulinfo.config.category.viewMobHealth"));
        ConfigCategory viewArmorDurability = builder.getOrCreateCategory(Component.translatable("usefulinfo.config.category.viewArmorDurability"));

        return builder.build();
    }

}
