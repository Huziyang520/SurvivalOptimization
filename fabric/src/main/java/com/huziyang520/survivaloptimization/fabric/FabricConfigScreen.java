package com.huziyang520.survivaloptimization.fabric;

import com.huziyang520.survivaloptimization.Constants;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.neoforge.client.gui.ConfigurationScreen;

/**
 * Client-only wiring: hands Mod Menu a screen for this mod's own config file. Only reached when
 * Forge Config API Port is installed.
 */
final class FabricConfigScreen {

    private FabricConfigScreen() {
    }

    static void register() {
        ConfigScreenFactoryRegistry.INSTANCE.register(Constants.MOD_ID,
                (container, parent) -> new ConfigurationScreen(container, parent));
    }
}
