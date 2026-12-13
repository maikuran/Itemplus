
package com.sakalti.sakaplus.client.model.darkenlands;

import com.sakalti.sakaplus.entity.darkenlands.RiskiskEntity;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class RiskiskModel extends SinglePartEntityModel<RiskiskEntity> {

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart tail;

    public RiskiskModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.jaw = head.getChild("jaw");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.tail = body.getChild("tail");
    }

    public static TexturedModelData getTexturedModelData() {

        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        // HEAD - Beast skull
        ModelPartData head = root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-4.5F, -5, -5, 9, 8, 8)

                // Brow armor
                .uv(0, 18)
                .cuboid(-5, -4, -5.5F, 10, 3, 4)

                // Side horns
                .uv(36, 0)
                .cuboid(-6, -5, -1, 3, 4, 3)
                .uv(36, 0)
                .cuboid(3, -5, -1, 3, 4, 3)

                // Upper muzzle
                .uv(0, 28)
                .cuboid(-3.5F, -1, -8, 7, 4, 5)

                // Nose
                .uv(24, 28)
                .cuboid(-2, 0, -9, 4, 2, 2)

                // Eyes
                .uv(40, 20)
                .cuboid(-4, -3, -6, 2, 2, 1)
                .cuboid(2, -3, -6, 2, 2, 1)

                // Crown horns
                .uv(52, 0)
                .cuboid(-4, -10, -1, 2, 6, 2)
                .cuboid(2, -10, -1, 2, 6, 2),

            ModelTransform.pivot(0, -1, -3)
        );

        // LOWER JAW
        head.addChild(
            "jaw",
            ModelPartBuilder.create()
                .uv(32, 28)
                .cuboid(-3, 0, -7, 6, 3, 6)

                // Lower teeth
                .uv(56, 20)
                .cuboid(-2.5F, -1, -6.5F, 1, 2, 2)
                .cuboid(1.5F, -1, -6.5F, 1, 2, 2)

                // Chin
                .uv(56, 28)
                .cuboid(-2, 2, -6, 4, 2, 3),

            ModelTransform.pivot(0, 2, -1)
        );

        // BODY - Massive beast torso
        ModelPartData body = root.addChild(
            "body",
            ModelPartBuilder.create()
                .uv(0, 42)
                .cuboid(-5, -3, -5, 10, 12, 12)

                // Chest muscles
                .uv(44, 42)
                .cuboid(-5.5F, -2, -6, 11, 7, 5)

                // Abdomen
                .uv(76, 42)
                .cuboid(-4, 5, -2, 8, 6, 7)

                // Back armor
                .uv(0, 68)
                .cuboid(-4, -5, 1, 8, 3, 6),

            ModelTransform.of(0, 3, 1, 0.35F, 0, 0)
        );

        // BACK SPIKES
        body.addChild(
            "spike_1",
            ModelPartBuilder.create()
                .uv(32, 68)
                .cuboid(-1.5F, -4, 0, 3, 5, 3),
            ModelTransform.of(0, -4, 0, -0.5F, 0, 0)
        );

        body.addChild(
            "spike_2",
            ModelPartBuilder.create()
                .uv(44, 68)
                .cuboid(-1, -3, 0, 2, 4, 3),
            ModelTransform.of(-2.5F, -3, 2, -0.4F, 0, -0.2F)
        );

        body.addChild(
            "spike_3",
            ModelPartBuilder.create()
                .uv(54, 68)
                .cuboid(-1, -3, 0, 2, 4, 3),
            ModelTransform.of(2.5F, -3, 2, -0.4F, 0, 0.2F)
        );

        body.addChild(
            "spike_4",
            ModelPartBuilder.create()
                .uv(64, 68)
                .cuboid(-1, -3, 0, 2, 4, 3),
            ModelTransform.of(0, -2, 5, -0.4F, 0, 0)
        );

        // TAIL
        body.addChild(
            "tail",
            ModelPartBuilder.create()
                .uv(76, 68)
                .cuboid(-2, -1, 0, 4, 5, 8)

                .uv(100, 68)
                .cuboid(-1.5F, 0, 7, 3, 3, 5)

                // Tail spikes
                .uv(116, 68)
                .cuboid(-1, -1, 10, 2, 3, 3),

            ModelTransform.pivot(0, 5, 6)
        );

        // RIGHT ARM - Heavy claw
        root.addChild(
            "right_arm",
            ModelPartBuilder.create()
                .uv(0, 84)
                .cuboid(-3, -2, -3, 6, 10, 6)

                // Shoulder
                .uv(24, 84)
                .cuboid(-4, -3, -3.5F, 8, 5, 7)

                // Forearm
                .uv(54, 84)
                .cuboid(-3.5F, 6, -3, 7, 6, 5)

                // Claws
                .uv(80, 84)
                .cuboid(-3, 11, -5, 2, 4, 3)
                .cuboid(-1, 12, -5, 2, 4, 3)
                .cuboid(1, 11, -5, 2, 4, 3),

            ModelTransform.pivot(-6, 1, -2)
        );

        // LEFT ARM
        root.addChild(
            "left_arm",
            ModelPartBuilder.create()
                .uv(0, 104)
                .cuboid(-3, -2, -3, 6, 10, 6)

                .uv(24, 104)
                .cuboid(-4, -3, -3.5F, 8, 5, 7)

                .uv(54, 104)
                .cuboid(-3.5F, 6, -3, 7, 6, 5)

                // Claws
                .uv(80, 104)
                .cuboid(-3, 11, -5, 2, 4, 3)
                .cuboid(-1, 12, -5, 2, 4, 3)
                .cuboid(1, 11, -5, 2, 4, 3),

            ModelTransform.pivot(6, 1, -2)
        );

        // RIGHT LEG - Digitigrade
        root.addChild(
            "right_leg",
            ModelPartBuilder.create()
                .uv(0, 120)
                .cuboid(-2.5F, -1, -3, 5, 7, 6)

                .uv(22, 120)
                .cuboid(-2, 4, 1, 4, 6, 4)

                .uv(40, 120)
                .cuboid(-2.5F, 9, -4, 5, 3, 7)

                // Claws
                .uv(64, 120)
                .cuboid(-2, 11, -6, 1, 2, 2)
                .cuboid(-0.5F, 11, -6, 1, 2, 2)
                .cuboid(1, 11, -6, 1, 2, 2),

            ModelTransform.pivot(-3, 10, 2)
        );

        // LEFT LEG
        root.addChild(
            "left_leg",
            ModelPartBuilder.create()
                .uv(0, 120)
                .cuboid(-2.5F, -1, -3, 5, 7, 6)

                .uv(22, 120)
                .cuboid(-2, 4, 1, 4, 6, 4)

                .uv(40, 120)
                .cuboid(-2.5F, 9, -4, 5, 3, 7)

                .uv(64, 120)
                .cuboid(-2, 11, -6, 1, 2, 2)
                .cuboid(-0.5F, 11, -6, 1, 2, 2)
                .cuboid(1, 11, -6, 1, 2, 2),

            ModelTransform.pivot(3, 10, 2)
        );

        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(
        RiskiskEntity entity,
        float limbAngle,
        float limbDistance,
        float animationProgress,
        float headYaw,
        float headPitch
    ) {

        head.yaw = headYaw * ((float) Math.PI / 180F);
        head.pitch = headPitch * ((float) Math.PI / 180F);

        float walk = MathHelper.cos(
            limbAngle * 0.6662F
        ) * 1.0F * limbDistance;

        rightLeg.pitch = walk;
        leftLeg.pitch = -walk;

        rightArm.pitch =
            -0.45F + MathHelper.cos(
                limbAngle * 0.6662F + (float) Math.PI
            ) * 0.55F * limbDistance;

        leftArm.pitch =
            -0.45F + MathHelper.cos(
                limbAngle * 0.6662F
            ) * 0.55F * limbDistance;

        // Body breathing
        body.pitch = 0.35F
            + MathHelper.sin(animationProgress * 0.08F) * 0.025F;

        body.yaw = MathHelper.sin(
            limbAngle * 0.3331F
        ) * 0.06F * limbDistance;

        // Tail movement
        tail.yaw = MathHelper.sin(
            animationProgress * 0.12F
        ) * 0.18F;

        tail.pitch = MathHelper.sin(
            animationProgress * 0.09F
        ) * 0.06F;

        // Head idle
        head.pivotY = -1
            + MathHelper.sin(animationProgress * 0.07F) * 0.35F;

        // Jaw movement
        jaw.pitch = MathHelper.sin(
            animationProgress * 0.1F
        ) * 0.025F;

        // Arm idle
        rightArm.roll = -0.12F;
        leftArm.roll = 0.12F;

        // Attack animation
        float swing = entity.getHandSwingProgress(0.0F);

        if (swing > 0.0F) {

            float s = MathHelper.sin(
                swing * (float) Math.PI
            );

            body.yaw += MathHelper.sin(
                MathHelper.sqrt(swing) * ((float) Math.PI * 2F)
            ) * 0.3F;

            rightArm.pitch -= s * 1.7F;
            leftArm.pitch -= s * 1.7F;

            rightArm.roll -= s * 0.25F;
            leftArm.roll += s * 0.25F;

            head.pitch -= s * 0.2F;
            jaw.pitch -= s * 0.15F;
        }
    }
}
