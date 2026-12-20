package com.huziyang520.survivaloptimization;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Builds this mod's own config file. The same builder types come from NeoForge on that loader and
 * from Forge Config API Port on Fabric, so the file layout is identical on both sides.
 */
public final class SurvivalOptimizationConfig {

    public static final String SECTION_DROPS = "drops";
    public static final String SECTION_STACKING = "stacking";
    public static final String SECTION_FARMING = "farming";
    public static final String SECTION_PLAYERS = "players";
    public static final String SECTION_COMPOSTING = "composting";
    public static final String SECTION_BREEDING = "breeding";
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
    public static final String EGG_STACK = "egg_stack";
    public static final String EGG_STACK_SIZE = "egg_stack_size";
    public static final String FARMLAND_TRAMPLE_PROTECTION = "farmland_trample_protection";
    public static final String PREVENT_PLAYER_PUSHING_PLAYERS = "prevent_player_pushing_players";
    public static final String COMPOSTABLE_HEADS = "compostable_heads";
    public static final String BREEDING_COOLDOWN = "breeding_cooldown";
    public static final String BREEDING_COOLDOWN_BASE_SECONDS = "breeding_cooldown_base_seconds";
    public static final String BREEDING_COOLDOWN_OVERRIDES = "breeding_cooldown_overrides";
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
    private static final boolean EGG_STACK_DEFAULT = true;
    private static final int EGG_STACK_SIZE_DEFAULT = 64;
    private static final boolean FARMLAND_TRAMPLE_PROTECTION_DEFAULT = true;
    private static final boolean PREVENT_PLAYER_PUSHING_PLAYERS_DEFAULT = false;
    private static final boolean COMPOSTABLE_HEADS_DEFAULT = true;
    private static final boolean BREEDING_COOLDOWN_DEFAULT = true;
    private static final int BREEDING_COOLDOWN_BASE_SECONDS_DEFAULT = 180;
    private static final boolean GOLDEN_APPLE_RECIPE_DEFAULT = true;
    private static final int CHAIN_MULTIPLIER_DEFAULT = 2;
    private static final boolean CHAINMAIL_RECIPES_DEFAULT = true;

    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 64;
    private static final int MIN_MULTIPLIER = 1;
    private static final int MAX_MULTIPLIER = 64;
    private static final int MIN_COOLDOWN_SECONDS = 0;
    private static final int MAX_COOLDOWN_SECONDS = 600;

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
        label(builder, SECTION_STACKING, EGG_STACK);
        builder.comment("Lets eggs stack.");
        VALUES.put(EGG_STACK, value(builder.define(EGG_STACK, EGG_STACK_DEFAULT), EGG_STACK_DEFAULT));
        label(builder, SECTION_STACKING, EGG_STACK_SIZE);
        builder.comment("Stack limit used for eggs.");
        VALUES.put(EGG_STACK_SIZE, value(builder.defineInRange(EGG_STACK_SIZE, EGG_STACK_SIZE_DEFAULT,
                MIN_SIZE, MAX_SIZE), EGG_STACK_SIZE_DEFAULT));
        builder.pop();

        builder.push(SECTION_FARMING);
        label(builder, SECTION_FARMING, FARMLAND_TRAMPLE_PROTECTION);
        builder.comment("Stops players and villagers from trampling farmland.");
        VALUES.put(FARMLAND_TRAMPLE_PROTECTION, value(builder.define(FARMLAND_TRAMPLE_PROTECTION,
                FARMLAND_TRAMPLE_PROTECTION_DEFAULT), FARMLAND_TRAMPLE_PROTECTION_DEFAULT));
        builder.pop();

        builder.push(SECTION_PLAYERS);
        label(builder, SECTION_PLAYERS, PREVENT_PLAYER_PUSHING_PLAYERS);
        builder.comment("Stops players from pushing other players. Only applies between players.");
        VALUES.put(PREVENT_PLAYER_PUSHING_PLAYERS, value(builder.define(PREVENT_PLAYER_PUSHING_PLAYERS,
                PREVENT_PLAYER_PUSHING_PLAYERS_DEFAULT), PREVENT_PLAYER_PUSHING_PLAYERS_DEFAULT));
        builder.pop();

        builder.push(SECTION_COMPOSTING);
        label(builder, SECTION_COMPOSTING, COMPOSTABLE_HEADS);
        builder.comment("Lets heads be composted. Each head always adds a full layer. Takes effect when the world loads.");
        VALUES.put(COMPOSTABLE_HEADS, value(builder.define(COMPOSTABLE_HEADS, COMPOSTABLE_HEADS_DEFAULT),
                COMPOSTABLE_HEADS_DEFAULT));
        builder.pop();

        builder.push(SECTION_BREEDING);
        label(builder, SECTION_BREEDING, BREEDING_COOLDOWN);
        builder.comment("Lets the breeding cooldown be configured. When off, the vanilla five minute cooldown is used.");
        VALUES.put(BREEDING_COOLDOWN, value(builder.define(BREEDING_COOLDOWN, BREEDING_COOLDOWN_DEFAULT),
                BREEDING_COOLDOWN_DEFAULT));
        label(builder, SECTION_BREEDING, BREEDING_COOLDOWN_BASE_SECONDS);
        builder.comment("Breeding cooldown in seconds for mobs without a per-entity override. 0 disables the cooldown; maximum 600.");
        VALUES.put(BREEDING_COOLDOWN_BASE_SECONDS, value(builder.defineInRange(BREEDING_COOLDOWN_BASE_SECONDS,
                BREEDING_COOLDOWN_BASE_SECONDS_DEFAULT, MIN_COOLDOWN_SECONDS, MAX_COOLDOWN_SECONDS),
                BREEDING_COOLDOWN_BASE_SECONDS_DEFAULT));
        label(builder, SECTION_BREEDING, BREEDING_COOLDOWN_OVERRIDES);
        builder.comment("Per-entity breeding cooldown overrides in seconds, written as \"<entity id>=<seconds>\" (for example \"minecraft:cow=120\"). Entries outside 0..600 are clamped.");
        VALUES.put(BREEDING_COOLDOWN_OVERRIDES, value(
                builder.<String>defineListAllowEmpty(BREEDING_COOLDOWN_OVERRIDES, List.of(), element -> element instanceof String),
                List.of()));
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

    public static boolean eggStack() {
        return flag(EGG_STACK, EGG_STACK_DEFAULT);
    }

    public static int eggStackSize() {
        return number(EGG_STACK_SIZE, EGG_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE);
    }

    public static boolean farmlandTrampleProtection() {
        return flag(FARMLAND_TRAMPLE_PROTECTION, FARMLAND_TRAMPLE_PROTECTION_DEFAULT);
    }

    public static boolean preventPlayerPushingPlayers() {
        return flag(PREVENT_PLAYER_PUSHING_PLAYERS, PREVENT_PLAYER_PUSHING_PLAYERS_DEFAULT);
    }

    public static boolean compostableHeads() {
        return flag(COMPOSTABLE_HEADS, COMPOSTABLE_HEADS_DEFAULT);
    }

    public static boolean breedingCooldown() {
        return flag(BREEDING_COOLDOWN, BREEDING_COOLDOWN_DEFAULT);
    }

    public static int breedingCooldownBaseSeconds() {
        return number(BREEDING_COOLDOWN_BASE_SECONDS, BREEDING_COOLDOWN_BASE_SECONDS_DEFAULT,
                MIN_COOLDOWN_SECONDS, MAX_COOLDOWN_SECONDS);
    }

    public static List<String> breedingCooldownOverrides() {
        Object raw = read(BREEDING_COOLDOWN_OVERRIDES);
        if (!(raw instanceof List<?> entries)) {
            return List.of();
        }
        List<String> overrides = new ArrayList<>();
        for (Object entry : entries) {
            if (entry instanceof String text) {
                overrides.add(text);
            }
        }
        return overrides;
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
