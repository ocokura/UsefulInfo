package net.ocoserver.Config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class ConfigStructure {

    public final ModConfigSpec.ConfigValue<Boolean> mobHealthShow;
    public final ModConfigSpec.ConfigValue<Integer> mobHealthRange;
    public final ModConfigSpec.ConfigValue<Integer> mobHealthPosX;
    public final ModConfigSpec.ConfigValue<Integer> mobHealthPosY;

    public final ModConfigSpec.ConfigValue<Boolean> armorShow;
    public final ModConfigSpec.ConfigValue<Integer> armorPosX;
    public final ModConfigSpec.ConfigValue<Integer> armorPosY;

    public final ModConfigSpec.ConfigValue<Boolean> speedShow;
    public final ModConfigSpec.ConfigValue<Integer> speedPosX;
    public final ModConfigSpec.ConfigValue<Integer> speedPosY;

    public final ModConfigSpec.ConfigValue<Boolean> fpsShow;
    public final ModConfigSpec.ConfigValue<Integer> fpsPosX;
    public final ModConfigSpec.ConfigValue<Integer> fpsPosY;

    public final ModConfigSpec.ConfigValue<Boolean> directionShow;
    public final ModConfigSpec.ConfigValue<Integer> directionPosX;
    public final ModConfigSpec.ConfigValue<Integer> directionPosY;

    public final ModConfigSpec.ConfigValue<Boolean> coordinatesShow;
    public final ModConfigSpec.ConfigValue<Integer> coordinatesPosX;
    public final ModConfigSpec.ConfigValue<Integer> coordinatesPosY;

    public static final ConfigStructure CONFIG;
    public static final ModConfigSpec CONFIG_SPEC;

    static {
        Pair<ConfigStructure, ModConfigSpec> pair =
                new ModConfigSpec.Builder().configure(ConfigStructure::new);

        //Store the resulting values
        CONFIG = pair.getLeft();
        CONFIG_SPEC = pair.getRight();
    }

    private ConfigStructure(ModConfigSpec.Builder builder) {

        //体力
        builder.push("mobHealth");

            this.mobHealthShow = builder
                    .comment()
                    .translation("usefulinfo.config.entry.show")
                    .define("mobHealthShow", true);

            this.mobHealthRange = builder
                    .translation("usefulinfo.config.category.mobHealth.range")
                    .defineInRange("mobHealthRange", 5, 1, 100);

            this.mobHealthPosX = builder
                    .translation("usefulinfo.config.entry.posX")
                    .defineInRange("mobHealthPosX", 0, 0, 100);

            this.mobHealthPosY = builder
                    .translation("usefulinfo.config.entry.posY")
                    .defineInRange("mobHealthPosY", 0, 0, 100);

        builder.pop();

        //防具
        builder.push("armor");

            this.armorShow = builder
                    .translation("usefulinfo.config.entry.show")
                    .define("armorShow", true);

            this.armorPosX = builder
                .translation("usefulinfo.config.entry.posX")
                .defineInRange("armorPosX", 100, 0, 100);

            this.armorPosY = builder
                .translation("usefulinfo.config.entry.posY")
                .defineInRange("armorPosY", 100, 0, 100);

        builder.pop();

        //スピード
        builder.push("speed");

            this.speedShow = builder
                    .translation("usefulinfo.config.entry.show")
                    .define("speedShow", true);

            this.speedPosX = builder
                    .translation("usefulinfo.config.entry.posX")
                    .defineInRange("speedPosX", 100, 0, 100);

            this.speedPosY = builder
                    .translation("usefulinfo.config.entry.posY")
                    .defineInRange("speedPosY", 0, 0, 100);

        builder.pop();

        //FPS
        builder.push("fps");

            this.fpsShow = builder
                    .translation("usefulinfo.config.entry.show")
                    .define("fpsShow", true);

            this.fpsPosX = builder
                    .translation("usefulinfo.config.entry.posX")
                    .defineInRange("fpsPosX", 100, 0, 100);

            this.fpsPosY = builder
                    .translation("usefulinfo.config.entry.posY")
                    .defineInRange("fpsPosY", 15, 0, 100);

        builder.pop();

        //方角
        builder.push("direction");

            this.directionShow = builder
                    .translation("usefulinfo.config.entry.show")
                    .define("directionShow", true);

            this.directionPosX = builder
                    .translation("usefulinfo.config.entry.posX")
                    .defineInRange("directionPosX", 100, 0, 100);

            this.directionPosY = builder
                    .translation("usefulinfo.config.entry.posY")
                    .defineInRange("directionPosY", 30, 0, 100);

        builder.pop();

        //座標
        builder.push("coordinates");

            this.coordinatesShow = builder
                    .translation("usefulinfo.config.entry.show")
                    .define("coordinatesShow", true);

            this.coordinatesPosX = builder
                    .translation("usefulinfo.config.entry.posX")
                    .defineInRange("coordinatesPosX", 100, 0, 100);

            this.coordinatesPosY = builder
                    .translation("usefulinfo.config.entry.posY")
                    .defineInRange("coordinatesPosY", 45, 0, 100);

        builder.pop();
    }



    public boolean getMobHealthShow() {
        return mobHealthShow.get();
    }

    public int getMobHealthRange() {
        return mobHealthRange.get();
    }

    public int getMobHealthPosX() {
        return mobHealthPosX.get();
    }

    public int getMobHealthPosY() {
        return mobHealthPosY.get();
    }


    public boolean getArmorShow() {
        return armorShow.get();
    }

    public int getArmorPosX() {
        return armorPosX.get();
    }

    public int getArmorPosY() {
        return armorPosY.get();
    }


    public boolean getSpeedShow() {
        return speedShow.get();
    }

    public int getSpeedPosX() {
        return speedPosX.get();
    }

    public int getSpeedPosY() {
        return speedPosY.get();
    }


    public boolean getFpsShow() {
        return fpsShow.get();
    }

    public int getFpsPosX() {
        return fpsPosX.get();
    }

    public int getFpsPosY() {
        return fpsPosY.get();
    }


    public boolean getDirectionShow() {
        return directionShow.get();
    }

    public int getDirectionPosX() {
        return directionPosX.get();
    }

    public int getDirectionPosY() {
        return directionPosY.get();
    }


    public boolean getCoordinatesShow() {
        return coordinatesShow.get();
    }

    public int getCoordinatesPosX() {
        return coordinatesPosX.get();
    }

    public int getCoordinatesPosY() {
        return coordinatesPosY.get();
    }


}
