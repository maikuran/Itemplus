package com.sakalti.thesolar.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public final class AresSoldierEntity extends SolarHostileEntity {
    private int spearShotCooldown = 96;

    public AresSoldierEntity(EntityType<? extends SolarHostileEntity> type, Level level) {
        super(type, level);
    }

    @Override protected boolean usesRangedCombat() { return true; }

    @Override
    protected void tickSpecialAbility() {
        LivingEntity target = combatTarget();
        if (--spearShotCooldown <= 0) {
            if (target != null && distanceToSqr(target) <= 22.0 * 22.0) {
                fireShot(ModEntities.ARES_SHOT, target, 8.0, 1.6F, 1.2F);
            }
            spearShotCooldown = 105;
        }
    }
}
