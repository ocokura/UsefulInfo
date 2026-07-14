package net.ocoserver.Main;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.ocoserver.Config.ConfigScreen;
import net.ocoserver.Config.ConfigStructure;

@Mod("usefulinfo")
public class UserFulInfo {

    public UserFulInfo(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, ConfigStructure.CONFIG_SPEC);
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, (container, parent) -> ConfigScreen.createCategoryScreen(parent));
    }
}