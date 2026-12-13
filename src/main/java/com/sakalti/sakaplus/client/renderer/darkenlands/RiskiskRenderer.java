
package com.sakalti.sakaplus.client.renderer.darkenlands;

import com.sakalti.sakaplus.entity.darkenlands.RiskiskEntity;
import com.sakalti.sakaplus.client.model.darkenlands.RiskiskModel;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class RiskiskRenderer extends MobEntityRenderer<RiskiskEntity, RiskiskModel> {

    private static final Identifier TEXTURE =
        new Identifier("sakaplus", "textures/entity/darkenlands/riskisk.png");

    public static final EntityModelLayer MODEL_LAYER =
        new EntityModelLayer(
            new Identifier("sakaplus", "riskisk"),
            "main"
        );

    public RiskiskRenderer(EntityRendererFactory.Context context) {
        super(
            context,
            new RiskiskModel(context.getPart(MODEL_LAYER)),
            0.5F
        );
    }

    @Override
    public Identifier getTexture(RiskiskEntity entity) {
        return TEXTURE;
    }
}
