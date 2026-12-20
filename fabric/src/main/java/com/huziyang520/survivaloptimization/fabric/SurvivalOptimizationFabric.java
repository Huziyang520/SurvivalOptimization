package com.huziyang520.survivaloptimization.fabric;

import com.huziyang520.survivaloptimization.SurvivalOptimization;
import net.fabricmc.api.ModInitializer;

public class SurvivalOptimizationFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        FabricConfig.register();
        SurvivalOptimization.init();
    }
}
