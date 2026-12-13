
package com.sakalti.sakaplus.client.renderer.darkenlands;

import com.sakalti.sakaplus.entity.darkenlands.BasiliskEntity;
import com.sakalti.sakaplus.client.model.darkenlands.BasiliskModel;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class BasiliskRenderer extends MobEntityRenderer<BasiliskEntity, BasiliskModel> {

    private static final Identifier TEXTURE =
        new Identifier("sakaplus", "textures/entity/darkenlands/basilisk.png");

    public static final EntityModelLayer MODEL_LAYER =
        new EntityModelLayer(
            new Identifier("sakaplus", "basilisk"),
            "main"
        );

    public BasiliskRenderer(EntityRendererFactory.Context context) {
        super(
            context,
            new BasiliskModel(context.getPart(MODEL_LAYER)),
            0.5F
        );
    }

    @Override
    public Identifier getTexture(BasiliskEntity entity) {
        return TEXTURE;
    }
}
