package com.huziyang520.survivaloptimization;

import com.huziyang520.keenlib.datafilter.KeenDataFilters;
import com.huziyang520.keenlib.drops.KeenDropOrigin;
import com.huziyang520.keenlib.stack.KeenStackLimits;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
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

/**
 * Wires this mod's config switches into the KeenLib feature points. KeenLib owns the hooks; this class
 * only decides which stacks, drops and recipe entries the switches apply to.
 */
public final class SurvivalRules {

    private static final String OWNER = Constants.MOD_ID;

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
        // The rule is evaluated every time the server rebuilds its recipe manager, so the switch keeps working.
        KeenDataFilters.register(OWNER, Registries.RECIPE, SurvivalRules::hiddenRecipe);
    }

    // Returning 0 means "no opinion", which leaves the vanilla limit in place.
    private static int maxStackSize(ItemStack stack) {
        Item item = stack.getItem();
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

    // Null means "keep the vanilla position". Each mob family has its own switch.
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

    /** True for the iron chain and for every weathering stage of the copper chain. */
    public static boolean isChain(Item item) {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        if (id == null) {
            return false;
        }
        String path = id.getPath();
        return "iron_chain".equals(path) || path.endsWith("copper_chain");
    }

    /** Returns the chain craft scaled by the switch, or the very same stack when it does not apply. */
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

    // Bowl food is detected through the remainder component so modded stews are covered too.
    private static boolean isBowlFood(ItemStack stack) {
        UseRemainder remainder = stack.get(DataComponents.USE_REMAINDER);
        return remainder != null && remainder.convertInto().item().value() == Items.BOWL;
    }

    private static ResourceKey<Recipe<?>> recipe(String path) {
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(Constants.MOD_ID, path));
    }
}
