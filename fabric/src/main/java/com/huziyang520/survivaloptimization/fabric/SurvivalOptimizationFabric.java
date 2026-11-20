package com.huziyang520.survivaloptimization.fabric;

import com.huziyang520.survivaloptimization.SurvivalOptimization;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class SurvivalOptimizationFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        // Forge Config API Port owns the config file on Fabric; without it the mod keeps its defaults.
        if (FabricLoader.getInstance().isModLoaded("forgeconfigapiport")) {
            FabricConfig.register();
        }
        SurvivalOptimization.init();
    }
}
