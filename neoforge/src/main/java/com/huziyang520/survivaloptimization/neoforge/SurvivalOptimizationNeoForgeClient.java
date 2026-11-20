package com.huziyang520.survivaloptimization.neoforge;

import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/**
 * Client-only wiring. Keeping it in its own class means a dedicated server never loads these types.
 */
public final class SurvivalOptimizationNeoForgeClient {

    private SurvivalOptimizationNeoForgeClient() {
    }

    public static void registerScreen(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (minecraft, parent) ->
                new net.neoforged.neoforge.client.gui.ConfigurationScreen(container, parent));
    }
}
