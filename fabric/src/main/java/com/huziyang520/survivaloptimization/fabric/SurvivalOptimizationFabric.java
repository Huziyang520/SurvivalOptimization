package com.huziyang520.survivaloptimization.fabric;

import com.huziyang520.survivaloptimization.SurvivalOptimization;
import com.huziyang520.survivaloptimization.SurvivalOptimizationConfig;
import net.fabricmc.api.ModInitializer;

public class SurvivalOptimizationFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        SurvivalOptimizationConfig.register();
        SurvivalOptimization.init();
    }
}