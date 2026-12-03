
package com.sakalti.sakaplus.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.damage.DamageSource;

public class IgniteEffect extends StatusEffect {

    public IgniteEffect() {
        super(StatusEffectCategory.HARMFUL, 0xFF5500);
    }

    @Override
    public String getTranslationKey() {
        return "effect.sakaplus.ignite";
    }

    @Override
    public void applyUpdateEffect(LivingEntity entity, int amplifier) {

        if (!entity.getWorld().isClient) {

            // 炎上状態にする
            entity.setOnFireFor(2);

            // 20tickごとに火ダメージ
            if (entity.age % 20 == 0) {

                // レベルごとにダメージ増加
                float damage = 1.0F + amplifier;

                entity.damage(
                    DamageSource.ON_FIRE,
                    damage
                );
            }
        }

        super.applyUpdateEffect(entity, amplifier);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }
}
