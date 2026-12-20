package com.huziyang520.survivaloptimization.mixin;

import com.huziyang520.survivaloptimization.SurvivalOptimizationConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Cancels collision pushing between two players.
 */
@Mixin(Entity.class)
public abstract class MixinEntityPush {

    @Inject(method = "push(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
    private void survivaloptimization$preventPlayerPush(Entity entity, CallbackInfo ci) {
        if (SurvivalOptimizationConfig.preventPlayerPushingPlayers()
                && (Object) this instanceof Player && entity instanceof Player) {
            ci.cancel();
        }
    }
}