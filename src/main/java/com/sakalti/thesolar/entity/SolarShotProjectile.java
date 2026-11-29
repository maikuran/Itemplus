package com.sakalti.thesolar.entity;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.level.Level;

/** Shared arrow-like projectile implementation; every ranged species has its own Shot entity type. */
public final class SolarShotProjectile extends Arrow {
    public SolarShotProjectile(EntityType<? extends Arrow> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (!(level() instanceof ServerLevel server) || tickCount % 2 != 0 || isRemoved()) return;
        server.sendParticles(trailParticle(), getX(), getY(), getZ(), 1, 0.015, 0.015, 0.015, 0.0);
    }

    private ParticleOptions trailParticle() {
        if (getType() == ModEntities.ASTRAL_SHOT) return ParticleTypes.WITCH;
        if (getType() == ModEntities.SENTINEL_SHOT) return ParticleTypes.SOUL_FIRE_FLAME;
        if (getType() == ModEntities.SCOUT_SHOT) return ParticleTypes.ELECTRIC_SPARK;
        if (getType() == ModEntities.CRIMSON_SHOT) return ParticleTypes.FLAME;
        if (getType() == ModEntities.SELENE_SHOT) return ParticleTypes.END_ROD;
        if (getType() == ModEntities.ARES_SHOT) return ParticleTypes.DRAGON_BREATH;
        return ParticleTypes.CRIT;
    }
}
