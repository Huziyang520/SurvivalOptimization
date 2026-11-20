package com.huziyang520.survivaloptimization.neoforge;

import com.huziyang520.survivaloptimization.Constants;
import com.huziyang520.survivaloptimization.SurvivalOptimization;
import com.huziyang520.survivaloptimization.SurvivalOptimizationConfig;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ConfigTracker;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

@Mod(Constants.MOD_ID)
public class SurvivalOptimizationNeoForge {

    private static final String CONFIG_FILE = Constants.MOD_ID + "-client.toml";

    public SurvivalOptimizationNeoForge(IEventBus eventBus, ModContainer container, Dist dist) {
        ModConfigSpec spec = SurvivalOptimizationConfig.build();
        ConfigTracker.INSTANCE.registerConfig(ModConfig.Type.CLIENT, spec, container, CONFIG_FILE);
        SurvivalOptimization.init();
        // The native config screen lives in client-only classes, so it is wired behind the side check.
        if (dist.isClient()) {
            SurvivalOptimizationNeoForgeClient.registerScreen(container);
        }
    }
}
