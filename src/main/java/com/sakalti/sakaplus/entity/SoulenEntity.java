
package com.sakalti.sakaplus.entity;

import java.util.EnumSet;

import com.sakalti.sakaplus.sound.SakaplusSounds;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.control.FlightMoveControl;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

public class SoulenEntity extends HostileEntity {

    private static final int BEAM_INTERVAL = 16;
    private static final double BEAM_RANGE = 24.0D;
    private static final int BEAM_COLOR = 0x808080;

    private static final double MIN_FLIGHT_HEIGHT = 16.0D;
    private static final double MAX_FLIGHT_HEIGHT = 24.0D;

    private static final double IDEAL_FLIGHT_HEIGHT = 20.0D;

    private int beamCooldown = 10;
    private int flightUpdateCooldown = 0;
    private int strafeCooldown = 0;

    private double flightTargetY;

    public SoulenEntity(
            EntityType<? extends SoulenEntity> type,
            World world
    ) {
        super(type, world);

        this.moveControl = new FlightMoveControl(this, 10, true);
        this.setNoGravity(true);

        this.experiencePoints = 10;

        this.flightTargetY = this.getY();
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.38D)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 0.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.15D);
    }

    @Override
    protected void initGoals() {

        // プレイヤーを積極的に狙う
        this.targetSelector.add(
                1,
                new ActiveTargetGoal<>(
                        this,
                        PlayerEntity.class,
                        10,
                        true,
                        false,
                        null
                )
        );

        // 敵対モブも攻撃対象
        this.targetSelector.add(
                2,
                new ActiveTargetGoal<>(
                        this,
                        HostileEntity.class,
                        10,
                        true,
                        false,
                        entity -> entity != this
                )
        );

        // 常時飛行・高度維持・追跡・回避
        this.goalSelector.add(
                1,
                new SoulenFlightGoal(this)
        );

        // 遠距離ビーム
        this.goalSelector.add(
                2,
                new SoulenBeamGoal(this)
        );
    }

    // Sounds

    @Override
    protected SoundEvent getAmbientSound() {
        return SakaplusSounds.KryosonAmbient;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SakaplusSounds.KryosonHurt;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SakaplusSounds.KryosonDeath;
    }

    // Navigation

    @Override
    protected EntityNavigation createNavigation(World world) {
        return new BirdNavigation(this, world);
    }

    @Override
    public boolean canBreatheInWater() {
        return true;
    }

    // Flight physics

    @Override
    public void travel(Vec3d movementInput) {

        if (this.isTouchingWater()) {
            this.setNoGravity(false);
            super.travel(movementInput);
            this.setNoGravity(true);
        } else {
            this.setNoGravity(true);
            super.travel(movementInput);
        }
    }

    @Override
    public void tick() {
        super.tick();

        this.setNoGravity(true);

        if (this.getWorld().isClient) {
            return;
        }

        if (beamCooldown > 0) {
            beamCooldown--;
        }

        if (flightUpdateCooldown > 0) {
            flightUpdateCooldown--;
        }

        if (strafeCooldown > 0) {
            strafeCooldown--;
        }
    }

    // Ground height

    private double getGroundY() {

        BlockPos pos = this.getBlockPos();

        return this.getWorld().getTopY(
                Heightmap.Type.MOTION_BLOCKING,
                pos.getX(),
                pos.getZ()
        );
    }

    // No melee attack

    @Override
    public boolean tryAttack(Entity target) {
        return false;
    }

    // Gray beam

    private void fireGrayBeam(LivingEntity target) {

        if (this.getWorld().isClient
                || target == null
                || !target.isAlive()) {
            return;
        }

        BeamAttack.shootAt(
                this,
                target,
                4.0F,
                16.0F,
                BEAM_COLOR
        );

        beamCooldown = BEAM_INTERVAL;
    }

    // Flight Goal

    private static class SoulenFlightGoal extends Goal {

        private final SoulenEntity mob;

        private int moveCooldown;
        private int orbitDirection = 1;

        private double orbitDistance = 11.0D;

        private SoulenFlightGoal(SoulenEntity mob) {
            this.mob = mob;

            this.setControls(
                    EnumSet.of(
                            Goal.Control.MOVE,
                            Goal.Control.LOOK
                    )
            );
        }

        @Override
        public boolean canStart() {
            return true;
        }

        @Override
        public boolean shouldContinue() {
            return true;
        }

        @Override
        public void start() {
            this.moveCooldown = 0;
            this.orbitDirection = mob.random.nextBoolean() ? 1 : -1;
        }

        @Override
        public void tick() {

            LivingEntity target = mob.getTarget();

            if (moveCooldown > 0) {
                moveCooldown--;
            }

            // 地形の表面を基準に高度を計算
            double groundY = mob.getGroundY();

            double currentHeight = mob.getY() - groundY;

            // 16～24ブロックの飛行高度
            double desiredHeight = IDEAL_FLIGHT_HEIGHT;

            if (currentHeight < MIN_FLIGHT_HEIGHT) {
                desiredHeight = MIN_FLIGHT_HEIGHT + 2.0D;
            } else if (currentHeight > MAX_FLIGHT_HEIGHT) {
                desiredHeight = MAX_FLIGHT_HEIGHT - 2.0D;
            }

            double desiredY = groundY + desiredHeight;

            // ターゲットがいる場合は空中から追跡
            if (target != null && target.isAlive()) {

                mob.getLookControl().lookAt(
                        target,
                        30.0F,
                        30.0F
                );

                double distance = mob.distanceTo(target);

                // 近づきすぎず、遠距離から周回する
                orbitDistance = distance < 9.0D
                        ? 13.0D
                        : distance > 20.0D
                        ? 9.0D
                        : 11.0D;

                if (moveCooldown <= 0) {

                    double dx = mob.getX() - target.getX();
                    double dz = mob.getZ() - target.getZ();

                    double length = Math.sqrt(dx * dx + dz * dz);

                    if (length < 0.01D) {
                        length = 1.0D;
                    }

                    dx /= length;
                    dz /= length;

                    // 円を描くように飛行
                    double sideX = -dz * orbitDirection;
                    double sideZ = dx * orbitDirection;

                    double destinationX =
                            target.getX()
                            + dx * orbitDistance
                            + sideX * 5.0D;

                    double destinationZ =
                            target.getZ()
                            + dz * orbitDistance
                            + sideZ * 5.0D;

                    // ターゲットが高い場所にいても地上基準の高度を優先
                    mob.getMoveControl().moveTo(
                            destinationX,
                            desiredY,
                            destinationZ,
                            1.15D
                    );

                    moveCooldown = 35;

                    if (mob.random.nextInt(5) == 0) {
                        orbitDirection *= -1;
                    }
                }

            } else {

                // ターゲットがいない場合も飛行を続ける
                if (moveCooldown <= 0) {

                    double angle = mob.random.nextDouble()
                            * Math.PI * 2.0D;

                    double radius = 8.0D
                            + mob.random.nextDouble() * 10.0D;

                    double destinationX =
                            mob.getX() + Math.cos(angle) * radius;

                    double destinationZ =
                            mob.getZ() + Math.sin(angle) * radius;

                    mob.getMoveControl().moveTo(
                            destinationX,
                            desiredY,
                            destinationZ,
                            0.85D
                    );

                    moveCooldown = 50;
                }
            }

            // 高度が外れた場合は即座に補正
            if (currentHeight < MIN_FLIGHT_HEIGHT - 1.0D
                    || currentHeight > MAX_FLIGHT_HEIGHT + 1.0D) {

                mob.getMoveControl().moveTo(
                        mob.getX(),
                        desiredY,
                        mob.getZ(),
                        1.2D
                );
            }
        }
    }

    // Beam Goal

    private static class SoulenBeamGoal extends Goal {

        private final SoulenEntity mob;

        private SoulenBeamGoal(SoulenEntity mob) {
            this.mob = mob;

            this.setControls(
                    EnumSet.of(Goal.Control.LOOK)
            );
        }

        @Override
        public boolean canStart() {

            LivingEntity target = mob.getTarget();

            return target != null
                    && target.isAlive()
                    && mob.squaredDistanceTo(target)
                    <= BEAM_RANGE * BEAM_RANGE;
        }

        @Override
        public boolean shouldContinue() {

            LivingEntity target = mob.getTarget();

            return target != null
                    && target.isAlive()
                    && mob.squaredDistanceTo(target)
                    <= BEAM_RANGE * BEAM_RANGE;
        }

        @Override
        public void tick() {

            LivingEntity target = mob.getTarget();

            if (target == null || !target.isAlive()) {
                return;
            }

            mob.getLookControl().lookAt(
                    target,
                    30.0F,
                    30.0F
            );

            if (mob.beamCooldown <= 0
                    && mob.squaredDistanceTo(target)
                    <= BEAM_RANGE * BEAM_RANGE) {

                mob.fireGrayBeam(target);
            }
        }
    }
}
