package com.huziyang520.survivaloptimization.mixin;

import com.huziyang520.survivaloptimization.SurvivalOptimizationConfig;
import com.huziyang520.survivaloptimization.SurvivalRules;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.ShapedRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Scales the result of the iron chain and copper chain recipes. Both are shaped recipes whose result
 * count lives inside the recipe, so the multiplier is applied on the stack this method hands back.
 */
@Mixin(ShapedRecipe.class)
public class MixinShapedRecipe {

    // ShapedRecipe carries two assemble overloads (the typed one and the interface bridge), so the
    // descriptor is spelled out instead of leaving Mixin to pick.
    @Inject(method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;)Lnet/minecraft/world/item/ItemStack;",
            at = @At("RETURN"), cancellable = true)
    private void survivaloptimization$scaleChainResult(CraftingInput input, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack result = cir.getReturnValue();
        if (result == null || result.isEmpty() || !SurvivalRules.isChain(result.getItem())) {
            return;
        }
        int multiplier = SurvivalOptimizationConfig.chainMultiplier();
        if (multiplier <= 1) {
            return;
        }
        cir.setReturnValue(result.copyWithCount(Math.min(result.getCount() * multiplier, result.getMaxStackSize())));
    }
}
