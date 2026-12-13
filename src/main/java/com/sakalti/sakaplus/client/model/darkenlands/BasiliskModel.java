
package com.sakalti.sakaplus.client.model.darkenlands;

import com.sakalti.sakaplus.entity.darkenlands.BasiliskEntity;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class BasiliskModel extends SinglePartEntityModel<BasiliskEntity> {

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart tail;
    private final ModelPart jaw;

    public BasiliskModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
        this.tail = root.getChild("tail");
        this.jaw = head.getChild("jaw");
    }

    public static TexturedModelData getTexturedModelData() {

        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        // CENTRAL BODY - Flattened manta body
        root.addChild(
            "body",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-6, -2, -7, 12, 4, 15)

                // Upper armor
                .uv(0, 20)
                .cuboid(-5, -3, -5, 10, 2, 11)

                // Central ridge
                .uv(42, 20)
                .cuboid(-2, -4, -4, 4, 2, 9)

                // Belly
                .uv(42, 32)
                .cuboid(-4, 2, -5, 8, 2, 10)

                // Side armor
                .uv(80, 0)
                .cuboid(-5, -1, 5, 10, 3, 3),

            ModelTransform.pivot(0, 17, 1)
        );

        // HEAD - Wide manta head
        ModelPartData head = root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 40)
                .cuboid(-5, -2, -7, 10, 4, 7)

                // Broad cephalic lobes
                .uv(34, 40)
                .cuboid(-7, -1, -5, 3, 3, 5)
                .cuboid(4, -1, -5, 3, 3, 5)

                // Forward snout
                .uv(58, 40)
                .cuboid(-3, -1, -10, 6, 3, 4)

                // Eye ridges
                .uv(78, 40)
                .cuboid(-5, -3, -5, 3, 2, 3)
                .cuboid(2, -3, -5, 3, 2, 3)

                // Eyes
                .uv(94, 40)
                .cuboid(-4, -2, -5.5F, 2, 1, 1)
                .cuboid(2, -2, -5.5F, 2, 1, 1),

            ModelTransform.pivot(0, 15, -7)
        );

        // MOUTH / JAW
        head.addChild(
            "jaw",
            ModelPartBuilder.create()
                .uv(0, 52)
                .cuboid(-4, 0, -8, 8, 2, 7)

                // Lower mouth plates
                .uv(30, 52)
                .cuboid(-3, 1, -7, 6, 2, 5),

            ModelTransform.pivot(0, 1, 0)
        );

        // RIGHT WING - Large triangular fin
        root.addChild(
            "right_wing",
            ModelPartBuilder.create()

                // Main wing
                .uv(0, 60)
                .cuboid(-2, -1, -5, 17, 2, 11)

                // Outer pointed section
                .uv(0, 76)
                .cuboid(12, -0.5F, -3, 10, 1, 7)

                // Wing tip
                .uv(44, 76)
                .cuboid(20, -0.5F, -2, 5, 1, 4)

                // Reinforced leading edge
                .uv(44, 60)
                .cuboid(1, -2, -5, 15, 2, 2)

                // Rear fin
                .uv(70, 60)
                .cuboid(5, 0, 3, 13, 1, 4),

            ModelTransform.pivot(-5, 16, -1)
        );

        // LEFT WING
        root.addChild(
            "left_wing",
            ModelPartBuilder.create()

                .uv(0, 60)
                .cuboid(-15, -1, -5, 17, 2, 11)

                .uv(0, 76)
                .cuboid(-22, -0.5F, -3, 10, 1, 7)

                .uv(44, 76)
                .cuboid(-25, -0.5F, -2, 5, 1, 4)

                .uv(44, 60)
                .cuboid(-16, -2, -5, 15, 2, 2)

                .uv(70, 60)
                .cuboid(-18, 0, 3, 13, 1, 4),

            ModelTransform.pivot(5, 16, -1)
        );

        // LONG WHIP TAIL
        root.addChild(
            "tail",
            ModelPartBuilder.create()
                .uv(84, 76)
                .cuboid(-1, -1, 0, 2, 2, 9)

                .uv(104, 76)
                .cuboid(-0.5F, -0.5F, 8, 1, 1, 9)

                // Tail barb
                .uv(112, 60)
                .cuboid(-1.5F, -1, 16, 3, 2, 4),

            ModelTransform.pivot(0, 17, 8)
        );

        // Additional underside fins
        root.addChild(
            "left_fin",
            ModelPartBuilder.create()
                .uv(84, 0)
                .cuboid(-3, 0, -2, 6, 1, 5),
            ModelTransform.pivot(7, 18, 1)
        );

        root.addChild(
            "right_fin",
            ModelPartBuilder.create()
                .uv(84, 0)
                .cuboid(-3, 0, -2, 6, 1, 5),
            ModelTransform.pivot(-7, 18, 1)
        );

        // DORSAL SPIKES
        root.addChild(
            "dorsal_spikes",
            ModelPartBuilder.create()
                .uv(100, 0)
                .cuboid(-1, -5, -3, 2, 5, 2)
                .cuboid(-1, -4, 1, 2, 4, 2)
                .cuboid(-1, -3, 4, 2, 3, 2),
            ModelTransform.pivot(0, 14, 0)
        );

        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(
        BasiliskEntity entity,
        float limbAngle,
        float limbDistance,
        float animationProgress,
        float headYaw,
        float headPitch
    ) {

        head.yaw = headYaw * ((float) Math.PI / 180F);
        head.pitch = headPitch * ((float) Math.PI / 180F);

        // Manta wing movement
        float wingMotion = MathHelper.sin(
            animationProgress * 0.16F
        ) * 0.13F;

        leftWing.roll = -0.08F - wingMotion;
        rightWing.roll = 0.08F + wingMotion;

        leftWing.pitch = MathHelper.sin(
            animationProgress * 0.12F
        ) * 0.045F;

        rightWing.pitch = -leftWing.pitch;

        // Sliding movement
        float movement = limbDistance;

        body.pitch = 0.04F
            + MathHelper.sin(animationProgress * 0.09F) * 0.025F;

        body.yaw = MathHelper.sin(
            limbAngle * 0.3F
        ) * 0.04F * movement;

        // Tail movement
        tail.yaw = MathHelper.sin(
            animationProgress * 0.12F
        ) * 0.22F;

        tail.pitch = MathHelper.sin(
            animationProgress * 0.08F
        ) * 0.06F;

        // Head breathing
        head.pivotY = 15
            + MathHelper.sin(animationProgress * 0.1F) * 0.2F;

        // Jaw movement
        jaw.pitch = MathHelper.sin(
            animationProgress * 0.15F
        ) * 0.04F;

        // Movement animation
        float slide = MathHelper.sin(
            limbAngle * 0.6662F
        ) * limbDistance;

        leftWing.roll -= slide * 0.12F;
        rightWing.roll += slide * 0.12F;

        // Attack animation
        float swing = entity.getHandSwingProgress(0.0F);

        if (swing > 0.0F) {

            float s = MathHelper.sin(
                swing * (float) Math.PI
            );

            head.pitch -= s * 0.3F;

            jaw.pitch -= s * 0.35F;

            leftWing.roll -= s * 0.25F;
            rightWing.roll += s * 0.25F;

            body.pitch -= s * 0.08F;

            tail.yaw += s * 0.15F;
        }
    }
}
