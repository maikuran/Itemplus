package com.sakalti.sakaplus.client.model;

import com.sakalti.sakaplus.entity.EmbereEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class EmbereModel extends SinglePartEntityModel<EmbereEntity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart[] legs = new ModelPart[4];
    private final ModelPart[] ears = new ModelPart[2];
    private final ModelPart tail;
    private final ModelPart[] flames = new ModelPart[5];

    public EmbereModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");

        legs[0] = root.getChild("leg_fl");
        legs[1] = root.getChild("leg_fr");
        legs[2] = root.getChild("leg_bl");
        legs[3] = root.getChild("leg_br");

        ears[0] = root.getChild("ear_l");
        ears[1] = root.getChild("ear_r");

        tail = root.getChild("tail");

        for (int i = 0; i < flames.length; i++) {
            flames[i] = root.getChild("flame_" + i);
        }
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        // 胴体
        root.addChild("body",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-6.5F, -13F, -6.5F, 13, 13, 13)
                .uv(0, 42)
                .cuboid(-5F, -11F, -7.5F, 10, 9, 1),
            ModelTransform.pivot(0, 13, 0)
        );

        // 四本の脚
        root.addChild("leg_fl", ModelPartBuilder.create()
            .uv(0, 26).cuboid(-1.5F, 0F, -1.5F, 3, 3, 3),
            ModelTransform.pivot(-5F, 13F, -5F));

        root.addChild("leg_fr", ModelPartBuilder.create()
            .uv(12, 26).cuboid(-1.5F, 0F, -1.5F, 3, 3, 3),
            ModelTransform.pivot(5F, 13F, -5F));

        root.addChild("leg_bl", ModelPartBuilder.create()
            .uv(24, 26).cuboid(-1.5F, 0F, -1.5F, 3, 3, 3),
            ModelTransform.pivot(-5F, 13F, 5F));

        root.addChild("leg_br", ModelPartBuilder.create()
            .uv(36, 26).cuboid(-1.5F, 0F, -1.5F, 3, 3, 3),
            ModelTransform.pivot(5F, 13F, 5F));

        // 耳
        root.addChild("ear_l", ModelPartBuilder.create()
            .uv(0, 32).cuboid(-1F, -3F, -1F, 2, 3, 2),
            ModelTransform.pivot(-3F, 0F, -5F));

        root.addChild("ear_r", ModelPartBuilder.create()
            .uv(8, 32).cuboid(-1F, -3F, -1F, 2, 3, 2),
            ModelTransform.pivot(3F, 0F, -5F));

        // 額の角
        root.addChild("horn_l", ModelPartBuilder.create()
            .uv(16, 32).cuboid(-1F, -5F, -1F, 2, 5, 2),
            ModelTransform.pivot(-4F, 0F, -4F));

        root.addChild("horn_r", ModelPartBuilder.create()
            .uv(24, 32).cuboid(-1F, -5F, -1F, 2, 5, 2),
            ModelTransform.pivot(4F, 0F, -4F));

        // 背中の炎の装飾 5本
        root.addChild("flame_0", ModelPartBuilder.create()
            .uv(32, 32).cuboid(-1.5F, -6F, -1F, 3, 6, 2),
            ModelTransform.pivot(0F, 1F, 3F));

        root.addChild("flame_1", ModelPartBuilder.create()
            .uv(42, 32).cuboid(-1F, -5F, -1F, 2, 5, 2),
            ModelTransform.pivot(-3F, 1F, 2F));

        root.addChild("flame_2", ModelPartBuilder.create()
            .uv(50, 32).cuboid(-1F, -5F, -1F, 2, 5, 2),
            ModelTransform.pivot(3F, 1F, 2F));

        root.addChild("flame_3", ModelPartBuilder.create()
            .uv(32, 42).cuboid(-1F, -4F, -1F, 2, 4, 2),
            ModelTransform.pivot(-5F, 2F, 0F));

        root.addChild("flame_4", ModelPartBuilder.create()
            .uv(40, 42).cuboid(-1F, -4F, -1F, 2, 4, 2),
            ModelTransform.pivot(5F, 2F, 0F));

        // 尻尾
        root.addChild("tail", ModelPartBuilder.create()
            .uv(48, 42)
            .cuboid(-1.5F, -1F, 0F, 3, 3, 7)
            .uv(48, 52)
            .cuboid(-1F, -1.5F, 6F, 2, 2, 3),
            ModelTransform.pivot(0F, 9F, 6F));

        return TexturedModelData.of(data, 64, 64);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(
        EmbereEntity entity,
        float limbAngle,
        float limbDistance,
        float animationProgress,
        float headYaw,
        float headPitch
    ) {
        float speed = 1.0F;
        float degree = 1.0F;

        legs[0].pitch = MathHelper.cos(limbAngle * speed)
            * degree * limbDistance;

        legs[1].pitch = MathHelper.cos(limbAngle * speed + (float)Math.PI)
            * degree * limbDistance;

        legs[2].pitch = MathHelper.cos(limbAngle * speed + (float)Math.PI)
            * degree * limbDistance;

        legs[3].pitch = MathHelper.cos(limbAngle * speed)
            * degree * limbDistance;

        // 尻尾の揺れ
        tail.yaw = MathHelper.sin(animationProgress * 0.12F) * 0.25F;
        tail.pitch = MathHelper.sin(animationProgress * 0.1F) * 0.12F;

        // 背中の炎の揺らめき
        for (int i = 0; i < flames.length; i++) {
            flames[i].pitch =
                MathHelper.sin(animationProgress * 0.2F + i * 0.8F) * 0.12F;

            flames[i].roll =
                MathHelper.cos(animationProgress * 0.16F + i) * 0.1F;
        }

        // 胴体の呼吸
        body.pivotY = 13F
            + MathHelper.sin(animationProgress * 0.15F) * 0.2F;

        // 耳の動き
        ears[0].roll = MathHelper.sin(animationProgress * 0.1F) * 0.08F;
        ears[1].roll = -MathHelper.sin(animationProgress * 0.1F) * 0.08F;
    }
}
