package net.ocoserver.Config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class ConfigStructure {

    public final ModConfigSpec.ConfigValue<Boolean> viewMobHealth;
    public final ModConfigSpec.ConfigValue<Integer> viewMobHealthRange;
    public final ModConfigSpec.ConfigValue<Integer> viewMobHealthPosX;
    public final ModConfigSpec.ConfigValue<Integer> viewMobHealthPosY;

    public final ModConfigSpec.ConfigValue<Boolean> viewArmorDurability;
    public final ModConfigSpec.ConfigValue<Integer> armorDurabilityPosX;
    public final ModConfigSpec.ConfigValue<Integer> armorDurabilityPosY;
    public final ModConfigSpec.ConfigValue<Boolean> warnArmorDurability;
    public final ModConfigSpec.ConfigValue<Integer> warnArmorDurabilityRatio;

    public static final ConfigStructure CONFIG;
    public static final ModConfigSpec CONFIG_SPEC;

    private ConfigStructure(ModConfigSpec.Builder builder) {

        builder.push("viewMobHealth");

            this.viewMobHealth = builder
                    .comment("モブの体力を表示")
                    .translation("config.usefulinfo.view_mob_health")
                    .define("viewMobHealth", true);

            this.viewMobHealthRange = builder
                    .comment("表示距離（1〜100ブロック）")
                    .translation("config.usefulinfo.view_mob_health_range")
                    .defineInRange("viewMobHealthRange", 5, 1, 100);

            this.viewMobHealthPosX = builder
                    .comment("画面左上を原点として水平右がXの正")
                    .translation("config.usefulinfo.view_mob_health_posX")
                    .defineInRange("viewMobHealthPosX", 100, 0, 100);

            this.viewMobHealthPosY = builder
                    .comment("画面左上を原点として鉛直下がYの正")
                    .translation("config.usefulinfo.view_mob_health_posY")
                    .defineInRange("viewMobHealthPosY", 60, 0, 100);

        builder.pop();

        builder.push("viewArmorDurability");

            this.viewArmorDurability = builder
                    .comment("画面右に防具の耐久値を常時表示")
                    .translation("config.usefulinfo.view_armor_durability")
                    .define("viewArmorDurability", true);

            this.armorDurabilityPosX = builder
                .comment("画面左上を原点として水平右がXの正")
                .translation("config.usefulinfo.armor_durability_posX")
                .defineInRange("armorDurabilityPosX", 100, 0, 100);

            this.armorDurabilityPosY = builder
                .comment("画面左上を原点として鉛直下がYの正")
                .translation("config.usefulinfo.armor_durability_posY")
                .defineInRange("armorDurabilityPosY", 60, 0, 100);


            this.warnArmorDurability = builder
                    .comment("防具の耐久値減少を警告")
                    .translation("config.usefulinfo.warn_armor_durability")
                    .define("warnArmorDurability", true);

            this.warnArmorDurabilityRatio = builder
                    .comment("警告を出す残り耐久割合（1〜100%）")
                    .translation("config.usefulinfo.warn_armor_durability_ratio")
                    .defineInRange("warnArmorDurabilityRatio", 10, 1, 100);

        builder.pop();
    }

    static {
        Pair<ConfigStructure, ModConfigSpec> pair =
                new ModConfigSpec.Builder().configure(ConfigStructure::new);

        //Store the resulting values
        CONFIG = pair.getLeft();
        CONFIG_SPEC = pair.getRight();
    }

    public boolean isViewMobHealth() {
        return viewMobHealth.get();
    }

    public int getViewMobHealthRange() {
        return viewMobHealthRange.get();
    }

    public int getViewMobHealthPosX() {
        return viewMobHealthPosX.get();
    }

    public int getViewMobHealthPosY() {
        return viewMobHealthPosY.get();
    }

    public boolean isViewArmorDurability() {
        return viewArmorDurability.get();
    }

    public int getArmorDurabilityPosX() {
        return armorDurabilityPosX.get();
    }

    public int getArmorDurabilityPosY() {
        return armorDurabilityPosY.get();
    }

    public boolean isWarnArmorDurability() {
        return warnArmorDurability.get();
    }

    public int getWarnArmorDurabilityRatio() {
        return warnArmorDurabilityRatio.get();
    }

}
