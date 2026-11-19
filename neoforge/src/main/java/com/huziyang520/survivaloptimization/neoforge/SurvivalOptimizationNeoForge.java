package com.huziyang520.survivaloptimization.neoforge;

import com.huziyang520.survivaloptimization.Constants;
import com.huziyang520.survivaloptimization.SurvivalOptimization;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class SurvivalOptimizationNeoForge {

    public SurvivalOptimizationNeoForge(IEventBus eventBus, ModContainer container) {
        SurvivalOptimization.init();
    }
}
