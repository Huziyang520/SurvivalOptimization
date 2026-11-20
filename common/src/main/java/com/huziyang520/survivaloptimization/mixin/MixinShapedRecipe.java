package com.huziyang520.survivaloptimization.mixin;

import com.huziyang520.survivaloptimization.SurvivalRules;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapedCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

/**
 * Scales the iron chain and copper chain recipes. Crafting reads the count from assemble, while the
 * recipe book, the crafting table preview and recipe viewers read it from display, so both are scaled.
 */
@Mixin(ShapedRecipe.class)
public class MixinShapedRecipe {

    // ShapedRecipe carries two assemble overloads (the typed one and the interface bridge), so the
    // descriptor is spelled out instead of leaving Mixin to pick.
    @Inject(method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;)Lnet/minecraft/world/item/ItemStack;",
            at = @At("RETURN"), cancellable = true)
    private void survivaloptimization$scaleChainResult(CraftingInput input, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack result = cir.getReturnValue();
        ItemStack scaled = SurvivalRules.scaleChainResult(result);
        if (scaled != result) {
            cir.setReturnValue(scaled);
        }
    }

    @Inject(method = "display()Ljava/util/List;", at = @At("RETURN"), cancellable = true)
    private void survivaloptimization$scaleChainDisplay(CallbackInfoReturnable<List<RecipeDisplay>> cir) {
        List<RecipeDisplay> displays = cir.getReturnValue();
        List<RecipeDisplay> scaled = null;
        for (int i = 0; i < displays.size(); i++) {
            RecipeDisplay display = displays.get(i);
            if (!(display instanceof ShapedCraftingRecipeDisplay shaped)
                    || !(shaped.result() instanceof SlotDisplay.ItemStackSlotDisplay result)) {
                continue;
            }
            ItemStack stack = SurvivalRules.scaleChainResult(result.stack().create());
            if (stack.getCount() == result.stack().count()) {
                continue;
            }
            if (scaled == null) {
                scaled = new ArrayList<>(displays);
            }
            scaled.set(i, new ShapedCraftingRecipeDisplay(shaped.width(), shaped.height(), shaped.ingredients(),
                    new SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate.fromNonEmptyStack(stack)),
                    shaped.craftingStation()));
        }
        if (scaled != null) {
            cir.setReturnValue(scaled);
        }
    }
}
