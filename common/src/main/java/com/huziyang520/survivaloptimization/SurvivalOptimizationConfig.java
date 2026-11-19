package com.huziyang520.survivaloptimization;

import com.huziyang520.keenlib.config.KeenConfig;
import com.huziyang520.keenlib.config.KeenConfigApi;
import com.huziyang520.keenlib.text.KeenText;

public final class SurvivalOptimizationConfig {

    public static final String BLAZE_DROPS = "blaze_drops_at_killer";
    public static final String BOWL_STACK = "bowl_food_stack";
    public static final String BOWL_STACK_SIZE = "bowl_food_stack_size";
    public static final String POTION_STACK = "potion_stack";
    public static final String POTION_STACK_SIZE = "potion_stack_size";
    public static final String SPLASH_POTION_STACK_SIZE = "splash_potion_stack_size";
    public static final String LINGERING_POTION_STACK_SIZE = "lingering_potion_stack_size";
    public static final String GOLDEN_APPLE_RECIPE = "enchanted_golden_apple_recipe";

    private SurvivalOptimizationConfig() {
    }

    public static void register() {
        KeenConfigApi.business(Constants.MOD_ID,
                        KeenText.trans("gui.survivaloptimization.title", "Survival Optimization"))
                .booleanToggle(BLAZE_DROPS, true,
                        KeenText.trans("gui.survivaloptimization.blaze_drops", "Blaze drops at the killer"),
                        KeenText.trans("gui.survivaloptimization.blaze_drops.tooltip",
                                "Items and experience dropped by a blaze land at the feet of the player who killed it."))
                .booleanToggle(BOWL_STACK, true,
                        KeenText.trans("gui.survivaloptimization.bowl_stack", "Bowl food stacking"),
                        KeenText.trans("gui.survivaloptimization.bowl_stack.tooltip",
                                "Lets bowl food such as mushroom stew stack."))
                .intSlider(BOWL_STACK_SIZE, 16, 1, 64,
                        KeenText.trans("gui.survivaloptimization.bowl_stack_size", "Bowl food max stack size"),
                        KeenText.trans("gui.survivaloptimization.bowl_stack_size.tooltip",
                                "Stack limit used for bowl food."))
                .dependsOn(BOWL_STACK)
                .booleanToggle(POTION_STACK, true,
                        KeenText.trans("gui.survivaloptimization.potion_stack", "Potion stacking"),
                        KeenText.trans("gui.survivaloptimization.potion_stack.tooltip",
                                "Lets normal, splash and lingering potions stack."))
                .intSlider(POTION_STACK_SIZE, 16, 1, 64,
                        KeenText.trans("gui.survivaloptimization.potion_stack_size", "Potion max stack size"),
                        KeenText.trans("gui.survivaloptimization.potion_stack_size.tooltip",
                                "Stack limit used for normal potions."))
                .dependsOn(POTION_STACK)
                .intSlider(SPLASH_POTION_STACK_SIZE, 8, 1, 64,
                        KeenText.trans("gui.survivaloptimization.splash_potion_stack_size", "Splash potion max stack size"),
                        KeenText.trans("gui.survivaloptimization.splash_potion_stack_size.tooltip",
                                "Stack limit used for splash potions."))
                .dependsOn(POTION_STACK)
                .intSlider(LINGERING_POTION_STACK_SIZE, 8, 1, 64,
                        KeenText.trans("gui.survivaloptimization.lingering_potion_stack_size",
                                "Lingering potion max stack size"),
                        KeenText.trans("gui.survivaloptimization.lingering_potion_stack_size.tooltip",
                                "Stack limit used for lingering potions."))
                .dependsOn(POTION_STACK)
                .booleanToggle(GOLDEN_APPLE_RECIPE, true,
                        KeenText.trans("gui.survivaloptimization.golden_apple_recipe",
                                "Enchanted golden apple recipe"),
                        KeenText.trans("gui.survivaloptimization.golden_apple_recipe.tooltip",
                                "Adds the old crafting recipe for the enchanted golden apple."))
                .submit();
    }

    public static boolean blazeDrops() {
        return file().getBoolean(BLAZE_DROPS, true);
    }

    public static boolean bowlStack() {
        return file().getBoolean(BOWL_STACK, true);
    }

    public static int bowlStackSize() {
        return clamp(file().getInt(BOWL_STACK_SIZE, 16));
    }

    public static boolean potionStack() {
        return file().getBoolean(POTION_STACK, true);
    }

    public static int potionStackSize() {
        return clamp(file().getInt(POTION_STACK_SIZE, 16));
    }

    public static int splashPotionStackSize() {
        return clamp(file().getInt(SPLASH_POTION_STACK_SIZE, 8));
    }

    public static int lingeringPotionStackSize() {
        return clamp(file().getInt(LINGERING_POTION_STACK_SIZE, 8));
    }

    public static boolean goldenAppleRecipe() {
        return file().getBoolean(GOLDEN_APPLE_RECIPE, true);
    }

    private static KeenConfig file() {
        return KeenConfig.create(Constants.MOD_ID);
    }

    // Values from a hand-edited config file can exceed the slider range, so clamp before use.
    private static int clamp(int value) {
        return Math.max(1, Math.min(64, value));
    }
}
