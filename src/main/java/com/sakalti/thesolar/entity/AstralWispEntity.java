package com.sakalti.thesolar.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public final class AstralWispEntity extends SolarHostileEntity {
    private int starBoltCooldown = 90;

    public AstralWispEntity(EntityType<? extends SolarHostileEntity> type, Level level) { super(type, level); }

    @Override protected boolean usesRangedCombat() { return true; }

    @Override protected void tickSpecialAbility() {
        LivingEntity target = combatTarget();
        if (--starBoltCooldown <= 0) {
            if (target != null && distanceToSqr(target) <= 18.0 * 18.0) {
                fireShot(ModEntities.ASTRAL_SHOT, target, 5.5, 1.55F, 1.0F);
            }
            starBoltCooldown = 100;
        }
    }
}
