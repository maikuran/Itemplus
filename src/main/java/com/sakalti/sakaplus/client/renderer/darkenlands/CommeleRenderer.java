
package com.sakalti.sakaplus.client.renderer.darkenlands;

import com.sakalti.sakaplus.entity.darkenlands.CommeleEntity;
import com.sakalti.sakaplus.client.model.darkenlands.CommeleModel;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class CommeleRenderer extends MobEntityRenderer<CommeleEntity, CommeleModel> {

    private static final Identifier TEXTURE =
        new Identifier("sakaplus", "textures/entity/darkenlands/commele.png");

    public static final EntityModelLayer MODEL_LAYER =
        new EntityModelLayer(
            new Identifier("sakaplus", "commele"),
            "main"
        );

    public CommeleRenderer(EntityRendererFactory.Context context) {
        super(
            context,
            new CommeleModel(context.getPart(MODEL_LAYER)),
            0.4F
        );
    }

    @Override
    public Identifier getTexture(CommeleEntity entity) {
        return TEXTURE;
    }
}
