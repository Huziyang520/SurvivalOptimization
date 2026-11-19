package com.huziyang520.survivaloptimization;

import com.huziyang520.keenlib.datafilter.KeenDataFilters;
import com.huziyang520.keenlib.drops.KeenDropOrigin;
import com.huziyang520.keenlib.stack.KeenStackLimits;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Blaze;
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

    public static final ResourceKey<Recipe<?>> LEGACY_GOLDEN_APPLE = ResourceKey.create(Registries.RECIPE,
            Identifier.fromNamespaceAndPath(Constants.MOD_ID, "enchanted_golden_apple"));

    private SurvivalRules() {
    }

    public static void register() {
        KeenStackLimits.register(OWNER, SurvivalRules::maxStackSize);
        KeenDropOrigin.register(OWNER, SurvivalRules::dropOrigin);
        // The rule is evaluated every time the server rebuilds its recipe manager, so the switch keeps working.
        KeenDataFilters.register(OWNER, Registries.RECIPE,
                id -> !SurvivalOptimizationConfig.goldenAppleRecipe()
                        && LEGACY_GOLDEN_APPLE.identifier().equals(id));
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

    // Null means "keep the vanilla position".
    private static Vec3 dropOrigin(LivingEntity dying, Player killer) {
        if (!SurvivalOptimizationConfig.blazeDrops() || !(dying instanceof Blaze)) {
            return null;
        }
        if (killer == null || !killer.isAlive()) {
            return null;
        }
        return killer.position();
    }

    // Bowl food is detected through the remainder component so modded stews are covered too.
    private static boolean isBowlFood(ItemStack stack) {
        UseRemainder remainder = stack.get(DataComponents.USE_REMAINDER);
        return remainder != null && remainder.convertInto().item().value() == Items.BOWL;
    }
}
