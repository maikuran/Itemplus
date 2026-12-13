
package com.sakalti.sakaplus.entity.darkenlands;

import com.sakalti.sakaplus.sound.SakaplusSounds;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.sound.SoundEvent;
import net.minecraft.world.World;

public class BasiliskEntity extends HostileEntity {

    private int lavaCooldown = 0;

    public BasiliskEntity(
            EntityType<? extends HostileEntity> entityType,
            World world
    ) {
        super(entityType, world);
        this.experiencePoints = 7;

        // 火炎耐性
        this.addStatusEffect(
                new StatusEffectInstance(
                        StatusEffects.FIRE_RESISTANCE,
                        Integer.MAX_VALUE,
                        0,
                        false,
                        false
                )
        );
    }

    @Override
    protected void initGoals() {

        this.goalSelector.add(
                1,
                new MeleeAttackGoal(this, 0.8D, false)
        );

        this.goalSelector.add(
                2,
                new WanderAroundFarGoal(this, 0.8D)
        );

        this.goalSelector.add(
                3,
                new LookAtEntityGoal(this, PlayerEntity.class, 8.0F)
        );

        this.goalSelector.add(
                4,
                new LookAroundGoal(this)
        );

        this.targetSelector.add(
                1,
                new ActiveTargetGoal<>(
                        this,
                        PlayerEntity.class,
                        true
                )
        );

        this.targetSelector.add(
                2,
                new RevengeGoal(this)
        );

        this.targetSelector.add(
                3,
                new ActiveTargetGoal<>(
                        this,
                        MobEntity.class,
                        10,
                        true,
                        false,
                        target ->
                                !(target instanceof HostileEntity)
                                && !(target instanceof BasiliskEntity)
                )
        );
    }

    @Override
    public void tick() {
        super.tick();

        if (this.world.isClient || !this.isAlive()) {
            return;
        }

        // 火炎耐性を維持
        if (!this.hasStatusEffect(StatusEffects.FIRE_RESISTANCE)) {
            this.addStatusEffect(
                    new StatusEffectInstance(
                            StatusEffects.FIRE_RESISTANCE,
                            Integer.MAX_VALUE,
                            0,
                            false,
                            false
                    )
            );
        }

        if (this.lavaCooldown > 0) {
            this.lavaCooldown--;
        }

        LivingEntity target = this.getTarget();

        if (target == null || !target.isAlive()) {
            return;
        }

        // Tickごとに一定確率で溶岩攻撃
        if (this.lavaCooldown <= 0
                && this.squaredDistanceTo(target) <= 144.0D
                && this.squaredDistanceTo(target) >= 9.0D
                && this.random.nextInt(100) < 2) {

            this.lavaCooldown = 60;

            // ターゲットの位置に溶岩を生成
            if (this.world.isAir(target.getBlockPos())) {
                this.world.setBlockState(
                        target.getBlockPos(),
                        net.minecraft.block.Blocks.LAVA.getDefaultState()
                );
            }
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SakaplusSounds.RiskiskAmbient;
    }

    @Override
    protected SoundEvent getHurtSound(
            net.minecraft.entity.damage.DamageSource source
    ) {
        return SakaplusSounds.RiskiskHurt;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SakaplusSounds.RiskiskDeath;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 66.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.22D)
                .add(EntityAttributes.GENERIC_ARMOR, 0.0D)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 25.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6.5D)
                .add(EntityAttributes.GENERIC_ATTACK_SPEED, 0.8D);
    }
}
