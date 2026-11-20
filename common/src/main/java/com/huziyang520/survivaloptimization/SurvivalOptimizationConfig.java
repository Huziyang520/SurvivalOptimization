package com.huziyang520.survivaloptimization;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Builds this mod's own config file. The same builder types come from NeoForge on that loader and
 * from Forge Config API Port on Fabric, so the file layout is identical on both sides.
 */
public final class SurvivalOptimizationConfig {

    public static final String SECTION_DROPS = "drops";
    public static final String SECTION_STACKING = "stacking";
    public static final String SECTION_RECIPES = "recipes";

    public static final String BLAZE_DROPS = "blaze_drops_at_killer";
    public static final String GHAST_DROPS = "ghast_drops_at_killer";
    public static final String PHANTOM_DROPS = "phantom_drops_at_killer";
    public static final String BOWL_STACK = "bowl_food_stack";
    public static final String BOWL_STACK_SIZE = "bowl_food_stack_size";
    public static final String POTION_STACK = "potion_stack";
    public static final String POTION_STACK_SIZE = "potion_stack_size";
    public static final String SPLASH_POTION_STACK_SIZE = "splash_potion_stack_size";
    public static final String LINGERING_POTION_STACK_SIZE = "lingering_potion_stack_size";
    public static final String GOLDEN_APPLE_RECIPE = "enchanted_golden_apple_recipe";
    public static final String CHAIN_MULTIPLIER = "chain_result_multiplier";
    public static final String CHAINMAIL_RECIPES = "chainmail_armor_recipes";

    private static final boolean BLAZE_DROPS_DEFAULT = true;
    private static final boolean GHAST_DROPS_DEFAULT = true;
    private static final boolean PHANTOM_DROPS_DEFAULT = true;
    private static final boolean BOWL_STACK_DEFAULT = true;
    private static final int BOWL_STACK_SIZE_DEFAULT = 16;
    private static final boolean POTION_STACK_DEFAULT = true;
    private static final int POTION_STACK_SIZE_DEFAULT = 16;
    private static final int SPLASH_POTION_STACK_SIZE_DEFAULT = 8;
    private static final int LINGERING_POTION_STACK_SIZE_DEFAULT = 8;
    private static final boolean GOLDEN_APPLE_RECIPE_DEFAULT = true;
    private static final int CHAIN_MULTIPLIER_DEFAULT = 2;
    private static final boolean CHAINMAIL_RECIPES_DEFAULT = true;

    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 64;
    private static final int MIN_MULTIPLIER = 1;
    private static final int MAX_MULTIPLIER = 64;

    private static final String LABEL_PREFIX = "survivaloptimization.configuration.";

    private static final Map<String, Supplier<Object>> VALUES = new HashMap<>();

    private SurvivalOptimizationConfig() {
    }

    public static ModConfigSpec build() {
        VALUES.clear();
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push(SECTION_DROPS);
        label(builder, SECTION_DROPS, BLAZE_DROPS);
        builder.comment("Blazes drop their loot and experience at the feet of the player that killed them.");
        VALUES.put(BLAZE_DROPS, value(builder.define(BLAZE_DROPS, BLAZE_DROPS_DEFAULT), BLAZE_DROPS_DEFAULT));
        label(builder, SECTION_DROPS, GHAST_DROPS);
        builder.comment("Ghasts drop their loot and experience at the feet of the player that killed them.");
        VALUES.put(GHAST_DROPS, value(builder.define(GHAST_DROPS, GHAST_DROPS_DEFAULT), GHAST_DROPS_DEFAULT));
        label(builder, SECTION_DROPS, PHANTOM_DROPS);
        builder.comment("Phantoms drop their loot and experience at the feet of the player that killed them.");
        VALUES.put(PHANTOM_DROPS, value(builder.define(PHANTOM_DROPS, PHANTOM_DROPS_DEFAULT), PHANTOM_DROPS_DEFAULT));
        builder.pop();

        builder.push(SECTION_STACKING);
        label(builder, SECTION_STACKING, BOWL_STACK);
        builder.comment("Lets bowl food such as mushroom stew stack.");
        VALUES.put(BOWL_STACK, value(builder.define(BOWL_STACK, BOWL_STACK_DEFAULT), BOWL_STACK_DEFAULT));
        label(builder, SECTION_STACKING, BOWL_STACK_SIZE);
        builder.comment("Stack limit used for bowl food.");
        VALUES.put(BOWL_STACK_SIZE, value(builder.defineInRange(BOWL_STACK_SIZE, BOWL_STACK_SIZE_DEFAULT,
                MIN_SIZE, MAX_SIZE), BOWL_STACK_SIZE_DEFAULT));
        label(builder, SECTION_STACKING, POTION_STACK);
        builder.comment("Lets normal, splash and lingering potions stack.");
        VALUES.put(POTION_STACK, value(builder.define(POTION_STACK, POTION_STACK_DEFAULT), POTION_STACK_DEFAULT));
        label(builder, SECTION_STACKING, POTION_STACK_SIZE);
        builder.comment("Stack limit used for normal potions.");
        VALUES.put(POTION_STACK_SIZE, value(builder.defineInRange(POTION_STACK_SIZE, POTION_STACK_SIZE_DEFAULT,
                MIN_SIZE, MAX_SIZE), POTION_STACK_SIZE_DEFAULT));
        label(builder, SECTION_STACKING, SPLASH_POTION_STACK_SIZE);
        builder.comment("Stack limit used for splash potions.");
        VALUES.put(SPLASH_POTION_STACK_SIZE, value(builder.defineInRange(SPLASH_POTION_STACK_SIZE,
                SPLASH_POTION_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE), SPLASH_POTION_STACK_SIZE_DEFAULT));
        label(builder, SECTION_STACKING, LINGERING_POTION_STACK_SIZE);
        builder.comment("Stack limit used for lingering potions.");
        VALUES.put(LINGERING_POTION_STACK_SIZE, value(builder.defineInRange(LINGERING_POTION_STACK_SIZE,
                LINGERING_POTION_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE), LINGERING_POTION_STACK_SIZE_DEFAULT));
        builder.pop();

        builder.push(SECTION_RECIPES);
        label(builder, SECTION_RECIPES, GOLDEN_APPLE_RECIPE);
        builder.comment("Adds the old crafting recipe for the enchanted golden apple.");
        VALUES.put(GOLDEN_APPLE_RECIPE, value(builder.define(GOLDEN_APPLE_RECIPE, GOLDEN_APPLE_RECIPE_DEFAULT),
                GOLDEN_APPLE_RECIPE_DEFAULT));
        label(builder, SECTION_RECIPES, CHAIN_MULTIPLIER);
        builder.comment("Items produced by the iron chain and copper chain recipes. Counts above the stack size are capped when crafting.");
        VALUES.put(CHAIN_MULTIPLIER, value(builder.defineInRange(CHAIN_MULTIPLIER, CHAIN_MULTIPLIER_DEFAULT,
                MIN_MULTIPLIER, MAX_MULTIPLIER), CHAIN_MULTIPLIER_DEFAULT));
        label(builder, SECTION_RECIPES, CHAINMAIL_RECIPES);
        builder.comment("Adds chainmail armour recipes that use iron chains.");
        VALUES.put(CHAINMAIL_RECIPES, value(builder.define(CHAINMAIL_RECIPES, CHAINMAIL_RECIPES_DEFAULT),
                CHAINMAIL_RECIPES_DEFAULT));
        builder.pop();

        return builder.build();
    }

    public static boolean blazeDrops() {
        return flag(BLAZE_DROPS, BLAZE_DROPS_DEFAULT);
    }

    public static boolean ghastDrops() {
        return flag(GHAST_DROPS, GHAST_DROPS_DEFAULT);
    }

    public static boolean phantomDrops() {
        return flag(PHANTOM_DROPS, PHANTOM_DROPS_DEFAULT);
    }

    public static boolean bowlStack() {
        return flag(BOWL_STACK, BOWL_STACK_DEFAULT);
    }

    public static int bowlStackSize() {
        return number(BOWL_STACK_SIZE, BOWL_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE);
    }

    public static boolean potionStack() {
        return flag(POTION_STACK, POTION_STACK_DEFAULT);
    }

    public static int potionStackSize() {
        return number(POTION_STACK_SIZE, POTION_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE);
    }

    public static int splashPotionStackSize() {
        return number(SPLASH_POTION_STACK_SIZE, SPLASH_POTION_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE);
    }

    public static int lingeringPotionStackSize() {
        return number(LINGERING_POTION_STACK_SIZE, LINGERING_POTION_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE);
    }

    public static boolean goldenAppleRecipe() {
        return flag(GOLDEN_APPLE_RECIPE, GOLDEN_APPLE_RECIPE_DEFAULT);
    }

    public static int chainMultiplier() {
        return number(CHAIN_MULTIPLIER, CHAIN_MULTIPLIER_DEFAULT, MIN_MULTIPLIER, MAX_MULTIPLIER);
    }

    public static boolean chainmailRecipes() {
        return flag(CHAINMAIL_RECIPES, CHAINMAIL_RECIPES_DEFAULT);
    }

    private static void label(ModConfigSpec.Builder builder, String section, String key) {
        builder.translation(LABEL_PREFIX + section + "." + key);
    }

    // A value only answers after the config is loaded; until then the caller sees the default.
    private static Supplier<Object> value(ModConfigSpec.ConfigValue<?> configValue, Object fallback) {
        return () -> {
            try {
                return configValue.get();
            } catch (IllegalStateException notLoaded) {
                return fallback;
            }
        };
    }

    private static Object read(String key) {
        Supplier<Object> supplier = VALUES.get(key);
        if (supplier == null) {
            return null;
        }
        try {
            return supplier.get();
        } catch (Throwable unavailable) {
            return null;
        }
    }

    private static boolean flag(String key, boolean fallback) {
        Object raw = read(key);
        return raw instanceof Boolean value ? value : fallback;
    }

    // A hand-edited file can hold values outside the intended range.
    private static int number(String key, int fallback, int min, int max) {
        Object raw = read(key);
        int value = raw instanceof Number number ? number.intValue() : fallback;
        return Math.max(min, Math.min(max, value));
    }
}
