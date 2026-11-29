package com.sakalti.thesolar.mixin;

import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Raises only the vanilla 1024 attribute ceiling; bounded attributes such as knockback resistance stay bounded. */
@Mixin(RangedAttribute.class)
public abstract class RangedAttributeLimitMixin {
    @Shadow @Final @Mutable private double maxValue;

    @Inject(method = "<init>(Ljava/lang/String;DDD)V", at = @At("TAIL"))
    private void thesolar$raise1024Limit(String descriptionId, double defaultValue,
                                         double minValue, double maxValue, CallbackInfo ci) {
        if (this.maxValue == 1024.0D) {
            this.maxValue = 1_000_000.0D;
        }
    }
}
