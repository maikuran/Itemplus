
package com.sakalti.sakaplus.entity.darkenlands;

import com.sakalti.sakaplus.sound.SakaplusSounds;

import net.minecraft.entity.EntityType;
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

public class RiskiskEntity extends HostileEntity {

    private boolean strengthActivated = false;

    public RiskiskEntity(
            EntityType<? extends HostileEntity> entityType,
            World world
    ) {
        super(entityType, world);
        this.experiencePoints = 7;
    }

    @Override
    protected void initGoals() {

        // 近接攻撃
        this.goalSelector.add(
                1,
                new MeleeAttackGoal(this, 0.8D, false)
        );

        // 歩行
        this.goalSelector.add(
                2,
                new WanderAroundFarGoal(this, 0.8D)
        );

        // 周囲を見る
        this.goalSelector.add(
                3,
                new LookAtEntityGoal(this, PlayerEntity.class, 8.0F)
        );

        this.goalSelector.add(
                4,
                new LookAroundGoal(this)
        );

        // プレイヤーを攻撃対象にする
        this.targetSelector.add(
                1,
                new ActiveTargetGoal<>(
                        this,
                        PlayerEntity.class,
                        true
                )
        );

        // 攻撃されたら反撃
        this.targetSelector.add(
                2,
                new RevengeGoal(this)
        );

        // 敵対Mob以外も攻撃対象にする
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
                                && !(target instanceof RiskiskEntity)
                )
        );
    }

    // HPが半分以下になるとStrength III
    @Override
    public void tick() {
        super.tick();

        if (!this.world.isClient
                && !this.strengthActivated
                && this.isAlive()
                && this.getHealth() <= 34.0F) {

            this.strengthActivated = true;

            this.addStatusEffect(
                    new StatusEffectInstance(
                            StatusEffects.STRENGTH,
                            Integer.MAX_VALUE,
                            2,
                            false,
                            true
                    )
            );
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
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 68.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.29D)
                .add(EntityAttributes.GENERIC_ARMOR, 0.0D)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 25.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 7.5D)
                .add(EntityAttributes.GENERIC_ATTACK_SPEED, 0.8D);
    }
}
