package com.huziyang520.survivaloptimization;

import com.huziyang520.keenlib.config.KeenConfig;
import com.huziyang520.keenlib.config.KeenConfigApi;
import com.huziyang520.keenlib.text.KeenText;
import net.minecraft.network.chat.Component;

import java.util.List;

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
    private static final KeenConfig FILE = KeenConfig.create(Constants.MOD_ID);

    private SurvivalOptimizationConfig() {
    }

    public static void register() {
        KeenConfigApi.business(Constants.MOD_ID,
                        KeenText.trans(LABEL_PREFIX + "title", Constants.MOD_NAME))
                .category(SECTION_DROPS, section(SECTION_DROPS, "Drops"))
                .booleanToggle(BLAZE_DROPS, BLAZE_DROPS_DEFAULT,
                        label(SECTION_DROPS, BLAZE_DROPS, "Blaze drops at the killer"),
                        tooltip(SECTION_DROPS, BLAZE_DROPS,
                                "Blazes drop their loot and experience at the feet of the player that killed them."))
                .booleanToggle(GHAST_DROPS, GHAST_DROPS_DEFAULT,
                        label(SECTION_DROPS, GHAST_DROPS, "Ghast drops at the killer"),
                        tooltip(SECTION_DROPS, GHAST_DROPS,
                                "Ghasts drop their loot and experience at the feet of the player that killed them."))
                .booleanToggle(PHANTOM_DROPS, PHANTOM_DROPS_DEFAULT,
                        label(SECTION_DROPS, PHANTOM_DROPS, "Phantom drops at the killer"),
                        tooltip(SECTION_DROPS, PHANTOM_DROPS,
                                "Phantoms drop their loot and experience at the feet of the player that killed them."))

                .category(SECTION_STACKING, section(SECTION_STACKING, "Stacking"))
                .booleanToggle(BOWL_STACK, BOWL_STACK_DEFAULT,
                        label(SECTION_STACKING, BOWL_STACK, "Bowl food stacking"),
                        tooltip(SECTION_STACKING, BOWL_STACK, "Lets bowl food such as mushroom stew stack."))
                .intSlider(BOWL_STACK_SIZE, BOWL_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE,
                        label(SECTION_STACKING, BOWL_STACK_SIZE, "Bowl food max stack size"),
                        tooltip(SECTION_STACKING, BOWL_STACK_SIZE, "Stack limit used for bowl food."))
                .booleanToggle(POTION_STACK, POTION_STACK_DEFAULT,
                        label(SECTION_STACKING, POTION_STACK, "Potion stacking"),
                        tooltip(SECTION_STACKING, POTION_STACK,
                                "Lets normal, splash and lingering potions stack."))
                .intSlider(POTION_STACK_SIZE, POTION_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE,
                        label(SECTION_STACKING, POTION_STACK_SIZE, "Potion max stack size"),
                        tooltip(SECTION_STACKING, POTION_STACK_SIZE, "Stack limit used for normal potions."))
                .intSlider(SPLASH_POTION_STACK_SIZE, SPLASH_POTION_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE,
                        label(SECTION_STACKING, SPLASH_POTION_STACK_SIZE, "Splash potion max stack size"),
                        tooltip(SECTION_STACKING, SPLASH_POTION_STACK_SIZE,
                                "Stack limit used for splash potions."))
                .intSlider(LINGERING_POTION_STACK_SIZE, LINGERING_POTION_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE,
                        label(SECTION_STACKING, LINGERING_POTION_STACK_SIZE, "Lingering potion max stack size"),
                        tooltip(SECTION_STACKING, LINGERING_POTION_STACK_SIZE,
                                "Stack limit used for lingering potions."))
                .booleanToggle(EGG_STACK, EGG_STACK_DEFAULT,
                        label(SECTION_STACKING, EGG_STACK, "Egg stacking"),
                        tooltip(SECTION_STACKING, EGG_STACK, "Lets eggs stack."))
                .intSlider(EGG_STACK_SIZE, EGG_STACK_SIZE_DEFAULT, MIN_SIZE, MAX_SIZE,
                        label(SECTION_STACKING, EGG_STACK_SIZE, "Egg max stack size"),
                        tooltip(SECTION_STACKING, EGG_STACK_SIZE, "Stack limit used for eggs."))

                .category(SECTION_FARMING, section(SECTION_FARMING, "Farming"))
                .booleanToggle(FARMLAND_TRAMPLE_PROTECTION, FARMLAND_TRAMPLE_PROTECTION_DEFAULT,
                        label(SECTION_FARMING, FARMLAND_TRAMPLE_PROTECTION, "Farmland trample protection"),
                        tooltip(SECTION_FARMING, FARMLAND_TRAMPLE_PROTECTION,
                                "Stops players and villagers from trampling farmland."))

                .category(SECTION_PLAYERS, section(SECTION_PLAYERS, "Players"))
                .booleanToggle(PREVENT_PLAYER_PUSHING_PLAYERS, PREVENT_PLAYER_PUSHING_PLAYERS_DEFAULT,
                        label(SECTION_PLAYERS, PREVENT_PLAYER_PUSHING_PLAYERS,
                                "Prevent players pushing players"),
                        tooltip(SECTION_PLAYERS, PREVENT_PLAYER_PUSHING_PLAYERS,
                                "Stops players from pushing other players. Only applies between players."))

                .category(SECTION_COMPOSTING, section(SECTION_COMPOSTING, "Composting"))
                .booleanToggle(COMPOSTABLE_HEADS, COMPOSTABLE_HEADS_DEFAULT,
                        label(SECTION_COMPOSTING, COMPOSTABLE_HEADS, "Compostable heads"),
                        tooltip(SECTION_COMPOSTING, COMPOSTABLE_HEADS,
                                "Lets heads be composted. Each head always adds a full layer. Takes effect when the world loads."))

                .category(SECTION_BREEDING, section(SECTION_BREEDING, "Breeding"))
                .booleanToggle(BREEDING_COOLDOWN, BREEDING_COOLDOWN_DEFAULT,
                        label(SECTION_BREEDING, BREEDING_COOLDOWN, "Breeding cooldown"),
                        tooltip(SECTION_BREEDING, BREEDING_COOLDOWN,
                                "Lets the breeding cooldown be configured. When off, the vanilla five minute cooldown is used."))
                .intSlider(BREEDING_COOLDOWN_BASE_SECONDS, BREEDING_COOLDOWN_BASE_SECONDS_DEFAULT,
                        MIN_COOLDOWN_SECONDS, MAX_COOLDOWN_SECONDS,
                        label(SECTION_BREEDING, BREEDING_COOLDOWN_BASE_SECONDS,
                                "Breeding cooldown base (seconds)"),
                        tooltip(SECTION_BREEDING, BREEDING_COOLDOWN_BASE_SECONDS,
                                "Breeding cooldown in seconds for mobs without a per-entity override. 0 disables the cooldown; maximum 600."))
                .stringList(BREEDING_COOLDOWN_OVERRIDES, List.of(),
                        label(SECTION_BREEDING, BREEDING_COOLDOWN_OVERRIDES,
                                "Breeding cooldown overrides (entity=seconds)"),
                        tooltip(SECTION_BREEDING, BREEDING_COOLDOWN_OVERRIDES,
                                "Per-entity breeding cooldown overrides in seconds, written as \"<entity id>=<seconds>\" (for example \"minecraft:cow=120\"). Entries outside 0..600 are clamped."))

                .category(SECTION_RECIPES, section(SECTION_RECIPES, "Recipes"))
                .booleanToggle(GOLDEN_APPLE_RECIPE, GOLDEN_APPLE_RECIPE_DEFAULT,
                        label(SECTION_RECIPES, GOLDEN_APPLE_RECIPE, "Enchanted golden apple recipe"),
                        tooltip(SECTION_RECIPES, GOLDEN_APPLE_RECIPE,
                                "Adds the old crafting recipe for the enchanted golden apple."))
                .intSlider(CHAIN_MULTIPLIER, CHAIN_MULTIPLIER_DEFAULT, MIN_MULTIPLIER, MAX_MULTIPLIER,
                        label(SECTION_RECIPES, CHAIN_MULTIPLIER, "Chain recipe result multiplier"),
                        tooltip(SECTION_RECIPES, CHAIN_MULTIPLIER,
                                "Items produced by the iron chain and copper chain recipes. Counts above the stack size are capped when crafting."))
                .booleanToggle(CHAINMAIL_RECIPES, CHAINMAIL_RECIPES_DEFAULT,
                        label(SECTION_RECIPES, CHAINMAIL_RECIPES, "Chainmail armour recipes"),
                        tooltip(SECTION_RECIPES, CHAINMAIL_RECIPES,
                                "Adds chainmail armour recipes that use iron chains."))
                .submit();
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
        return FILE.getStringList(BREEDING_COOLDOWN_OVERRIDES, List.of());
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

    private static Component section(String section, String fallback) {
        return KeenText.trans(LABEL_PREFIX + section, fallback);
    }

    private static Component label(String section, String key, String fallback) {
        return KeenText.trans(LABEL_PREFIX + section + "." + key, fallback);
    }

    private static Component tooltip(String section, String key, String fallback) {
        return KeenText.trans(LABEL_PREFIX + section + "." + key + ".tooltip", fallback);
    }

    private static boolean flag(String key, boolean fallback) {
        return FILE.getBoolean(key, fallback);
    }

    private static int number(String key, int fallback, int min, int max) {
        int value = FILE.getInt(key, fallback);
        return Math.max(min, Math.min(max, value));
    }
}