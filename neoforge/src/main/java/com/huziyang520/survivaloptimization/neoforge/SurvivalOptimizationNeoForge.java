package com.huziyang520.survivaloptimization.neoforge;

import com.huziyang520.survivaloptimization.Constants;
import com.huziyang520.survivaloptimization.SurvivalOptimization;
import com.huziyang520.survivaloptimization.SurvivalOptimizationConfig;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class SurvivalOptimizationNeoForge {

    public SurvivalOptimizationNeoForge(IEventBus eventBus) {
        SurvivalOptimizationConfig.register();
        SurvivalOptimization.init();
    }
}