
package com.sakalti.sakaplus.entity.darkenlands;

import java.util.EnumSet;
import java.util.Comparator;

import com.sakalti.sakaplus.sound.SakaplusSounds;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.world.World;

import java.util.List;

public class CommeleEntity extends HostileEntity {

    public CommeleEntity(
            EntityType<? extends HostileEntity> entityType,
            World world
    ) {
        super(entityType, world);
        this.experiencePoints = 5;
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
                new LookAtEntityGoal(this, LivingEntity.class, 8.0F)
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

        // 仲間のCommeleとターゲットを共有
        this.targetSelector.add(
                3,
                new ShareCommeleTargetGoal(this)
        );

        // 敵対Mob以外も攻撃対象にする
        this.targetSelector.add(
                4,
                new ActiveTargetGoal<>(
                        this,
                        MobEntity.class,
                        10,
                        true,
                        false,
                        target ->
                                !(target instanceof HostileEntity)
                                && !(target instanceof CommeleEntity)
                )
        );
    }

    /**
     * 近くのCommeleが攻撃している相手を共有するGoal
     */
    private static class ShareCommeleTargetGoal extends Goal {

        private final CommeleEntity commele;
        private LivingEntity sharedTarget;

        public ShareCommeleTargetGoal(CommeleEntity commele) {
            this.commele = commele;
            this.setControls(EnumSet.of(Control.TARGET));
        }

        @Override
        public boolean canStart() {

            if (this.commele.getTarget() != null
                    && this.commele.getTarget().isAlive()) {
                return false;
            }

            List<CommeleEntity> allies =
                    this.commele.world.getEntitiesByClass(
                            CommeleEntity.class,
                            this.commele.getBoundingBox().expand(16.0D),
                            ally ->
                                    ally != this.commele
                                    && ally.isAlive()
                                    && ally.getTarget() != null
                                    && ally.getTarget().isAlive()
                    );

            CommeleEntity ally = allies.stream()
                    .min(Comparator.comparingDouble(
                            this.commele::squaredDistanceTo
                    ))
                    .orElse(null);

            if (ally == null) {
                return false;
            }

            this.sharedTarget = ally.getTarget();

            return this.sharedTarget != null
                    && this.sharedTarget.isAlive()
                    && this.commele.canTarget(this.sharedTarget);
        }

        @Override
        public boolean shouldContinue() {
            return this.sharedTarget != null
                    && this.sharedTarget.isAlive()
                    && this.commele.getTarget() == this.sharedTarget;
        }

        @Override
        public void start() {
            this.commele.setTarget(this.sharedTarget);
        }

        @Override
        public void stop() {
            this.sharedTarget = null;
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SakaplusSounds.DarkAmbient;
    }

    @Override
    protected SoundEvent getHurtSound(
            net.minecraft.entity.damage.DamageSource source
    ) {
        return SakaplusSounds.DarkHurt;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SakaplusSounds.DarkDeath;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 36.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.19D)
                .add(EntityAttributes.GENERIC_ARMOR, 0.0D)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 25.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6.0D)
                .add(EntityAttributes.GENERIC_ATTACK_SPEED, 0.8D);
    }
}
