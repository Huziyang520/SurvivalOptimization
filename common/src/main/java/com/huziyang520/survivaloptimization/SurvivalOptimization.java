package com.huziyang520.survivaloptimization;

public final class SurvivalOptimization {

    private static boolean initialized = false;

    private SurvivalOptimization() {
    }

    /**
     * Called by both loader entry points after their config file is registered, so the switches are
     * readable before any rule is installed.
     */
    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        SurvivalRules.register();
        Constants.LOG.info("Survival Optimization initialized");
    }
}
