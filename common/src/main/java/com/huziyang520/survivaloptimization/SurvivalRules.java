package com.huziyang520.survivaloptimization;

import com.huziyang520.keenlib.breeding.KeenBreedingCooldowns;
import com.huziyang520.keenlib.compost.KeenCompostables;
import com.huziyang520.keenlib.datafilter.KeenDataFilters;
import com.huziyang520.keenlib.drops.KeenDropOrigin;
import com.huziyang520.keenlib.push.KeenPushRules;
import com.huziyang520.keenlib.stack.KeenStackLimits;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.phys.Vec3;

import java.util.Set;

public final class SurvivalRules {

    private static final String OWNER = Constants.MOD_ID;
    private static final int MIN_BREEDING_COOLDOWN_SECONDS = 0;
    private static final int MAX_BREEDING_COOLDOWN_SECONDS = 600;
    private static final Set<Item> COMPOSTABLE_HEADS = Set.of(
            Items.SKELETON_SKULL, Items.WITHER_SKELETON_SKULL, Items.PLAYER_HEAD, Items.ZOMBIE_HEAD,
            Items.CREEPER_HEAD, Items.DRAGON_HEAD, Items.PIGLIN_HEAD);

    public static final ResourceKey<Recipe<?>> LEGACY_GOLDEN_APPLE = recipe("enchanted_golden_apple");
    public static final ResourceKey<Recipe<?>> CHAINMAIL_HELMET = recipe("chainmail_helmet");
    public static final ResourceKey<Recipe<?>> CHAINMAIL_CHESTPLATE = recipe("chainmail_chestplate");
    public static final ResourceKey<Recipe<?>> CHAINMAIL_LEGGINGS = recipe("chainmail_leggings");
    public static final ResourceKey<Recipe<?>> CHAINMAIL_BOOTS = recipe("chainmail_boots");

    private SurvivalRules() {
    }

    public static void register() {
        KeenStackLimits.register(OWNER, SurvivalRules::maxStackSize);
        KeenDropOrigin.register(OWNER, SurvivalRules::dropOrigin);
        KeenDataFilters.register(OWNER, Registries.RECIPE, SurvivalRules::hiddenRecipe);
        KeenBreedingCooldowns.register(OWNER, SurvivalRules::breedingCooldownTicks);
        KeenPushRules.register(OWNER, (pushed, pusher) ->
                SurvivalOptimizationConfig.preventPlayerPushingPlayers()
                        && pushed instanceof Player && pusher instanceof Player);
        KeenCompostables.register(OWNER, item ->
                SurvivalOptimizationConfig.compostableHeads() && COMPOSTABLE_HEADS.contains(item) ? 1 : 0);
    }

    private static int maxStackSize(ItemStack stack) {
        Item item = stack.getItem();
        if (SurvivalOptimizationConfig.eggStack() && item == Items.EGG) {
            return SurvivalOptimizationConfig.eggStackSize();
        }
        if (SurvivalOptimizationConfig.potionStack()) {
            if (item == Items.POTION) {
                return SurvivalOptimizationConfig.potionStackSize();
            }
            if (item == Items.SPLASH_POTION) {
                return SurvivalOptimizationConfig.splashPotionStackSize();
            }
            if (item == Items.LINGERING_POTION) {
                return SurvivalOptimizationConfig.lingeringPotionStackSize();
            }
        }
        if (SurvivalOptimizationConfig.bowlStack() && isBowlFood(stack)) {
            return SurvivalOptimizationConfig.bowlStackSize();
        }
        return 0;
    }

    private static Vec3 dropOrigin(LivingEntity dying, Player killer) {
        boolean enabled;
        if (dying instanceof Blaze) {
            enabled = SurvivalOptimizationConfig.blazeDrops();
        } else if (dying instanceof Ghast) {
            enabled = SurvivalOptimizationConfig.ghastDrops();
        } else if (dying instanceof Phantom) {
            enabled = SurvivalOptimizationConfig.phantomDrops();
        } else {
            return null;
        }
        if (!enabled || killer == null || !killer.isAlive()) {
            return null;
        }
        return killer.position();
    }

    private static boolean hiddenRecipe(Identifier id) {
        if (!Constants.MOD_ID.equals(id.getNamespace())) {
            return false;
        }
        if (!SurvivalOptimizationConfig.goldenAppleRecipe() && LEGACY_GOLDEN_APPLE.identifier().equals(id)) {
            return true;
        }
        return !SurvivalOptimizationConfig.chainmailRecipes() && id.getPath().startsWith("chainmail_");
    }

    public static boolean isChain(Item item) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        if (id == null) {
            return false;
        }
        String path = id.getPath();
        return "iron_chain".equals(path) || path.endsWith("copper_chain");
    }

    public static ItemStack scaleChainResult(ItemStack result) {
        if (result == null || result.isEmpty() || !isChain(result.getItem())) {
            return result;
        }
        int multiplier = SurvivalOptimizationConfig.chainMultiplier();
        if (multiplier <= 1) {
            return result;
        }
        int scaled = Math.min(result.getCount() * multiplier, result.getMaxStackSize());
        return scaled == result.getCount() ? result : result.copyWithCount(scaled);
    }

    private static boolean isBowlFood(ItemStack stack) {
        UseRemainder remainder = stack.get(DataComponents.USE_REMAINDER);
        return remainder != null && remainder.convertInto().item().value() == Items.BOWL;
    }

    public static int breedingCooldownTicks(EntityType<?> type) {
        if (!SurvivalOptimizationConfig.breedingCooldown()) {
            return -1;
        }
        int seconds = SurvivalOptimizationConfig.breedingCooldownBaseSeconds();
        Identifier id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        if (id != null) {
            Integer override = overrideCooldownSeconds(id);
            if (override != null) {
                seconds = override;
            }
        }
        return seconds * 20;
    }

    private static Integer overrideCooldownSeconds(Identifier id) {
        String target = id.toString();
        for (String entry : SurvivalOptimizationConfig.breedingCooldownOverrides()) {
            int separator = entry.indexOf('=');
            if (separator <= 0) {
                continue;
            }
            if (!target.equals(entry.substring(0, separator).trim())) {
                continue;
            }
            try {
                int seconds = Integer.parseInt(entry.substring(separator + 1).trim());
                return Math.clamp(seconds, MIN_BREEDING_COOLDOWN_SECONDS, MAX_BREEDING_COOLDOWN_SECONDS);
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return null;
    }

    private static ResourceKey<Recipe<?>> recipe(String path) {
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(Constants.MOD_ID, path));
    }
}