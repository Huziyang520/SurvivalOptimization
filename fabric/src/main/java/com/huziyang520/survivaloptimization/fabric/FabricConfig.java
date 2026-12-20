package com.huziyang520.survivaloptimization.fabric;

import com.huziyang520.survivaloptimization.Constants;
import com.huziyang520.survivaloptimization.SurvivalOptimizationConfig;
import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Builds the config file through Forge Config API Port. Only reached when that mod is installed,
 * so its types stay out of the always-loaded path.
 */
final class FabricConfig {

    private static final String CONFIG_FILE = Constants.MOD_ID + "-client.toml";

    private FabricConfig() {
    }

    static void register() {
        ModConfigSpec spec = SurvivalOptimizationConfig.build();
        ConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.CLIENT, spec, CONFIG_FILE);
    }
}
