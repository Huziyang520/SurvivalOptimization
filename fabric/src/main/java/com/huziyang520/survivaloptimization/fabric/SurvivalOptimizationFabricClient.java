package com.huziyang520.survivaloptimization.fabric;

import net.fabricmc.api.ClientModInitializer;

public class SurvivalOptimizationFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        FabricConfigScreen.register();
    }
}
