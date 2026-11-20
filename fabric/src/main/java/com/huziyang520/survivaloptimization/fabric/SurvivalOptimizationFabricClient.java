package com.huziyang520.survivaloptimization.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class SurvivalOptimizationFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        if (FabricLoader.getInstance().isModLoaded("forgeconfigapiport")) {
            FabricConfigScreen.register();
        }
    }
}
