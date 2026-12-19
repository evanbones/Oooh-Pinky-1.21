package com.jerrylu086.oooh_pinky.core;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public class Configuration {
    public static ModConfigSpec COMMON;
    public static ModConfigSpec.BooleanValue EASY_CRAFTING;
    public static ModConfigSpec.BooleanValue ROSE_GOLD_BARTERING;
    public static ModConfigSpec.BooleanValue PIGLIN_NEUTRAL_ARMOR;

    public static void init(ModContainer modContainer) {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        EASY_CRAFTING =
                builder.comment("If you have other mods loaded, you might want to make rose gold not that easy to get (for example, Create).")
                .define("easyCrafting", true);
        ROSE_GOLD_BARTERING =
                builder.comment("By default, you can use Rose Gold Ingots to barter with Piglins.")
                .define("roseGoldBartering", true);
        PIGLIN_NEUTRAL_ARMOR =
                builder.comment("By default, wearing Rose Gold Armor keeps Piglins neutral, just like Gold Armor.")
                .define("piglinNeutralArmor", true);
        COMMON = builder.build();

        modContainer.registerConfig(ModConfig.Type.COMMON, COMMON);
    }
}
