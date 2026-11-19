package com.huziyang520.survivaloptimization;

public final class SurvivalOptimization {

    private static boolean initialized = false;

    private SurvivalOptimization() {
    }

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        SurvivalOptimizationConfig.register();
        SurvivalRules.register();
        Constants.LOG.info("Survival Optimization initialized");
    }
}
