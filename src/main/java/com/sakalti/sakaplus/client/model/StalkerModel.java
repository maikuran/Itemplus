
package com.sakalti.sakaplus.client.model;

import com.sakalti.sakaplus.entity.StalkerEntity;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class StalkerModel extends SinglePartEntityModel<StalkerEntity> {

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public StalkerModel(ModelPart root) {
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

        // HEAD
        ModelPartData head = root.addChild("head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-3.5F, -7, -3.5F, 7, 7, 7)

                // Sharp skull
                .uv(28, 0)
                .cuboid(-3, -5, -4.5F, 6, 4, 2)

                // Side horns
                .uv(48, 0)
                .cuboid(-5, -7, -1, 2, 5, 2)
                .uv(56, 0)
                .cuboid(3, -7, -1, 2, 5, 2)

                // Jaw
                .uv(64, 0)
                .cuboid(-2.5F, -1, -4, 5, 2, 4)

                // Eyes
                .uv(82, 0)
                .cuboid(-2.5F, -4, -4.7F, 2, 1, 1)
                .uv(82, 0)
                .cuboid(0.5F, -4, -4.7F, 2, 1, 1),

            ModelTransform.pivot(0, -1, -1)
        );

        // BODY
        ModelPartData body = root.addChild("body",
            ModelPartBuilder.create()
                .uv(0, 18)
                .cuboid(-4, 0, -2.5F, 8, 12, 5)

                // Chest armor / muscle
                .uv(28, 18)
                .cuboid(-4.5F, 1, -3, 9, 5, 6)

                // Rib details
                .uv(58, 18)
                .cuboid(-4.5F, 6, -2.8F, 1, 4, 5)
                .uv(58, 18)
                .cuboid(3.5F, 6, -2.8F, 1, 4, 5)

                // Spine
                .uv(72, 18)
                .cuboid(-1, 1, 2.5F, 2, 9, 2),

            ModelTransform.pivot(0, 0, 0)
        );

        // Back spikes
        body.addChild("spike_1",
            ModelPartBuilder.create()
                .uv(0, 40)
                .cuboid(-1, -4, 0, 2, 5, 2),
            ModelTransform.of(0, 3, 3, -0.5F, 0, 0)
        );

        body.addChild("spike_2",
            ModelPartBuilder.create()
                .uv(8, 40)
                .cuboid(-1, -3, 0, 2, 4, 2),
            ModelTransform.of(-2, 6, 3, -0.4F, 0, -0.25F)
        );

        body.addChild("spike_3",
            ModelPartBuilder.create()
                .uv(16, 40)
                .cuboid(-1, -3, 0, 2, 4, 2),
            ModelTransform.of(2, 6, 3, -0.4F, 0, 0.25F)
        );

        // RIGHT ARM - Long claws
        root.addChild("right_arm",
            ModelPartBuilder.create()
                .uv(28, 40)
                .cuboid(-2.5F, -2, -2.5F, 5, 11, 5)

                // Shoulder
                .uv(48, 40)
                .cuboid(-3, -3, -3, 6, 5, 6)

                // Forearm
                .uv(72, 40)
                .cuboid(-2, 7, -2, 4, 5, 4)

                // Claws
                .uv(88, 40)
                .cuboid(-2, 11, -3, 1, 4, 1)
                .uv(88, 40)
                .cuboid(0, 11, -3, 1, 4, 1),

            ModelTransform.pivot(-6.5F, 1, 0)
        );

        // LEFT ARM
        root.addChild("left_arm",
            ModelPartBuilder.create()
                .uv(0, 56)
                .cuboid(-2.5F, -2, -2.5F, 5, 11, 5)

                // Shoulder
                .uv(20, 56)
                .cuboid(-3, -3, -3, 6, 5, 6)

                // Forearm
                .uv(44, 56)
                .cuboid(-2, 7, -2, 4, 5, 4)

                // Claws
                .uv(60, 56)
                .cuboid(-1, 11, -3, 1, 4, 1)
                .uv(68, 56)
                .cuboid(1, 11, -3, 1, 4, 1),

            ModelTransform.pivot(6.5F, 1, 0)
        );

        // RIGHT LEG
        root.addChild("right_leg",
            ModelPartBuilder.create()
                .uv(0, 76)
                .cuboid(-2.5F, 0, -2.5F, 5, 10, 5)

                // Foot
                .uv(20, 76)
                .cuboid(-2.5F, 8, -3.5F, 5, 2, 6)

                // Claws
                .uv(44, 76)
                .cuboid(-2, 9, -4, 1, 2, 2)
                .uv(50, 76)
                .cuboid(1, 9, -4, 1, 2, 2),

            ModelTransform.pivot(-2.5F, 12, 0)
        );

        // LEFT LEG
        root.addChild("left_leg",
            ModelPartBuilder.create()
                .uv(64, 76)
                .cuboid(-2.5F, 0, -2.5F, 5, 10, 5)

                // Foot
                .uv(84, 76)
                .cuboid(-2.5F, 8, -3.5F, 5, 2, 6)

                // Claws
                .uv(108, 76)
                .cuboid(-2, 9, -4, 1, 2, 2)
                .uv(114, 76)
                .cuboid(1, 9, -4, 1, 2, 2),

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
        StalkerEntity entity,
        float limbAngle,
        float limbDistance,
        float animationProgress,
        float headYaw,
        float headPitch
    ) {

        // Head rotation
        head.yaw = headYaw * ((float) Math.PI / 180F);
        head.pitch = headPitch * ((float) Math.PI / 180F);

        // Walking animation
        float walk = MathHelper.cos(
            limbAngle * 0.6662F
        ) * 1.15F * limbDistance;

        rightArm.pitch =
            MathHelper.cos(limbAngle * 0.6662F + (float) Math.PI)
            * 1.1F * limbDistance - 0.25F;

        leftArm.pitch =
            MathHelper.cos(limbAngle * 0.6662F)
            * 1.1F * limbDistance - 0.25F;

        rightLeg.pitch = walk;
        leftLeg.pitch = -walk;

        // Forward leaning posture
        body.pitch = 0.18F;

        // Idle animation
        float idle = MathHelper.sin(
            animationProgress * 0.08F
        ) * 0.045F;

        body.pitch += idle;

        head.pivotY = -1 + idle * 2.0F;

        rightArm.roll = -0.12F + idle;
        leftArm.roll = 0.12F - idle;

        // Arm movement while breathing
        rightArm.yaw = -0.04F;
        leftArm.yaw = 0.04F;

        // Attack animation
        float swing = entity.getHandSwingProgress(0.0F);

        if (swing > 0.0F) {
            float s = MathHelper.sin(
                swing * (float) Math.PI
            );

            body.yaw =
                MathHelper.sin(
                    MathHelper.sqrt(swing) * ((float) Math.PI * 2F)
                ) * 0.16F;

            rightArm.pitch -= s * 1.8F;
            leftArm.pitch -= s * 1.8F;

            rightArm.roll -= s * 0.25F;
            leftArm.roll += s * 0.25F;

            rightLeg.pitch += s * 0.18F;
            leftLeg.pitch += s * 0.18F;

        } else {
            body.yaw = 0.0F;
        }
    }
}
