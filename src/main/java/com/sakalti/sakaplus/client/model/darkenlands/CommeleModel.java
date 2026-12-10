
package com.sakalti.sakaplus.client.model.darkenlands;

import com.sakalti.sakaplus.entity.darkenlands.CommeleEntity;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class CommeleModel extends SinglePartEntityModel<CommeleEntity> {

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public CommeleModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        // HEAD - Broad alien skull
        root.addChild("head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-4, -7, -4, 8, 6, 7)
                .uv(0, 14)
                .cuboid(-3, -4, -6, 6, 3, 4)
                .uv(20, 0)
                .cuboid(-5, -6, -2, 2, 4, 4)
                .uv(20, 8)
                .cuboid(3, -6, -2, 2, 4, 4)
                .uv(32, 0)
                .cuboid(-3, -2, -5, 6, 2, 4)
                // Eye sockets
                .uv(32, 8)
                .cuboid(-3, -5, -6.1F, 2, 2, 1)
                .uv(32, 8)
                .cuboid(1, -5, -6.1F, 2, 2, 1)
                // Crown horns
                .uv(42, 0)
                .cuboid(-4, -10, -1, 2, 4, 2)
                .uv(42, 0)
                .cuboid(2, -10, -1, 2, 4, 2),
            ModelTransform.pivot(0, -3, -1)
        );

        // BODY - Segmented thorax
        ModelPartData body = root.addChild("body",
            ModelPartBuilder.create()
                .uv(0, 26)
                .cuboid(-3.5F, -1, -2.5F, 7, 9, 5)
                .uv(26, 26)
                .cuboid(-4, 1, -3, 8, 4, 6)
                // Lower abdomen
                .uv(54, 26)
                .cuboid(-3, 7, -2, 6, 5, 4)
                // Back armor
                .uv(54, 36)
                .cuboid(-2.5F, 0, 2, 5, 7, 2)
                // Chest plates
                .uv(72, 26)
                .cuboid(-3, 2, -3.5F, 6, 3, 1),
            ModelTransform.pivot(0, 1, 0)
        );

        // Back segmented spikes
        body.addChild("back_spike_1",
            ModelPartBuilder.create()
                .uv(0, 48)
                .cuboid(-1, -3, 0, 2, 4, 3),
            ModelTransform.of(0, 0, 3, -0.55F, 0, 0)
        );

        body.addChild("back_spike_2",
            ModelPartBuilder.create()
                .uv(10, 48)
                .cuboid(-1, -3, 0, 2, 4, 3),
            ModelTransform.of(-1.5F, 3, 3, -0.5F, 0, -0.2F)
        );

        body.addChild("back_spike_3",
            ModelPartBuilder.create()
                .uv(20, 48)
                .cuboid(-1, -3, 0, 2, 4, 3),
            ModelTransform.of(1.5F, 3, 3, -0.5F, 0, 0.2F)
        );

        // RIGHT ARM - Heavy hooked claw
        root.addChild("right_arm",
            ModelPartBuilder.create()
                .uv(32, 48)
                .cuboid(-2.5F, -2, -2.5F, 5, 9, 5)
                .uv(52, 48)
                .cuboid(-3, -3, -3, 6, 4, 6)
                .uv(76, 48)
                .cuboid(-2, 6, -2, 4, 5, 4)
                // Hook
                .uv(92, 48)
                .cuboid(-1, 10, -3, 2, 4, 2)
                .uv(100, 48)
                .cuboid(-1, 12, -4, 2, 3, 2),
            ModelTransform.pivot(-5.5F, 1, 0)
        );

        // LEFT ARM - Thin elongated claw
        root.addChild("left_arm",
            ModelPartBuilder.create()
                .uv(0, 64)
                .cuboid(-2, -2, -2, 4, 9, 4)
                .uv(16, 64)
                .cuboid(-2.5F, -3, -2.5F, 5, 4, 5)
                .uv(36, 64)
                .cuboid(-1.5F, 6, -1.5F, 3, 6, 3)
                .uv(50, 64)
                .cuboid(-1, 11, -2, 2, 4, 2),
            ModelTransform.pivot(5.5F, 1, 0)
        );

        // RIGHT LEG - Digitigrade
        root.addChild("right_leg",
            ModelPartBuilder.create()
                .uv(64, 64)
                .cuboid(-2, 0, -2, 4, 7, 4)
                .uv(80, 64)
                .cuboid(-1.5F, 6, -1.5F, 3, 5, 3)
                .uv(94, 64)
                .cuboid(-2, 10, -3, 4, 2, 5)
                // Claw
                .uv(112, 64)
                .cuboid(-1, 11, -5, 2, 2, 2),
            ModelTransform.pivot(-2.5F, 12, 0)
        );

        // LEFT LEG
        root.addChild("left_leg",
            ModelPartBuilder.create()
                .uv(64, 80)
                .cuboid(-2, 0, -2, 4, 7, 4)
                .uv(80, 80)
                .cuboid(-1.5F, 6, -1.5F, 3, 5, 3)
                .uv(94, 80)
                .cuboid(-2, 10, -3, 4, 2, 5)
                .uv(112, 80)
                .cuboid(-1, 11, -5, 2, 2, 2),
            ModelTransform.pivot(2.5F, 12, 0)
        );

        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(
        CommeleEntity entity,
        float limbAngle,
        float limbDistance,
        float animationProgress,
        float headYaw,
        float headPitch
    ) {

        head.yaw = headYaw * ((float) Math.PI / 180F);
        head.pitch = headPitch * ((float) Math.PI / 180F);

        // Independent walking animation
        float walk = MathHelper.cos(
            limbAngle * 0.6662F
        ) * 1.2F * limbDistance;

        rightLeg.pitch = walk;
        leftLeg.pitch = -walk;

        rightArm.pitch =
            -0.35F + MathHelper.cos(
                limbAngle * 0.6662F + (float) Math.PI
            ) * 0.65F * limbDistance;

        leftArm.pitch =
            -0.15F + MathHelper.cos(
                limbAngle * 0.6662F
            ) * 0.65F * limbDistance;

        // Body movement
        body.pitch = 0.22F
            + MathHelper.sin(animationProgress * 0.12F) * 0.035F;

        body.yaw = MathHelper.sin(
            limbAngle * 0.3331F
        ) * 0.08F * limbDistance;

        // Idle
        float idle = MathHelper.sin(
            animationProgress * 0.07F
        ) * 0.04F;

        head.pivotY = -3 + idle * 2.0F;
        head.roll = MathHelper.sin(
            animationProgress * 0.045F
        ) * 0.025F;

        rightArm.roll = -0.12F + idle;
        leftArm.roll = 0.18F - idle;

        // Attack animation
        float swing = entity.getHandSwingProgress(0.0F);

        if (swing > 0.0F) {
            float s = MathHelper.sin(
                swing * (float) Math.PI
            );

            body.yaw += MathHelper.sin(
                MathHelper.sqrt(swing) * ((float) Math.PI * 2F)
            ) * 0.22F;

            rightArm.pitch -= s * 1.8F;
            leftArm.pitch -= s * 1.1F;

            rightArm.roll -= s * 0.35F;
            leftArm.roll += s * 0.2F;

            head.pitch -= s * 0.15F;
        }
    }
}
