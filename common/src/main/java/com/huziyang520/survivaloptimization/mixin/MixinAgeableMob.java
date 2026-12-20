package com.huziyang520.survivaloptimization.mixin;

import com.huziyang520.survivaloptimization.SurvivalRules;
import net.minecraft.world.entity.AgeableMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Replaces the vanilla five minute breeding cooldown with the configured value.
 */
@Mixin(AgeableMob.class)
public abstract class MixinAgeableMob {

    @ModifyVariable(method = "setAge(I)V", at = @At("HEAD"), argsOnly = true)
    private int survivaloptimization$breedingCooldown(int age) {
        if (age != SurvivalRules.VANILLA_BREEDING_COOLDOWN_TICKS) {
            return age;
        }
        return SurvivalRules.breedingCooldownTicks(((AgeableMob) (Object) this).getType());
    }
}