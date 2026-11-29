package com.sakalti.thesolar.mixin;

import net.minecraft.world.damagesource.CombatRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** Removes the 80% armor/magic-armor ceiling while retaining a safe 100% maximum. */
@Mixin(CombatRules.class)
public abstract class CombatRulesLimitMixin {
    @ModifyConstant(method = "getDamageAfterAbsorb", constant = @Constant(floatValue = 20.0F), require = 1)
    private static float thesolar$raiseArmorCap(float original) {
        return 25.0F;
    }

    @ModifyConstant(method = "getDamageAfterMagicAbsorb", constant = @Constant(floatValue = 20.0F), require = 1)
    private static float thesolar$raiseMagicArmorCap(float original) {
        return 25.0F;
    }
}
