
package com.sakalti.sakaplus.client.renderer;

import com.sakalti.sakaplus.client.model.StalkerModel;
import com.sakalti.sakaplus.entity.StalkerEntity;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class StalkerRenderer extends MobEntityRenderer<
        StalkerEntity,
        StalkerModel
> {

    public static final EntityModelLayer MODEL_LAYER =
            new EntityModelLayer(
                    new Identifier("sakaplus", "stalker"),
                    "main"
            );

    private static final Identifier TEXTURE =
            new Identifier(
                    "sakaplus",
                    "textures/entity/stalker.png"
            );

    public StalkerRenderer(EntityRendererFactory.Context context) {
        super(
                context,
                new StalkerModel(
                        context.getPart(MODEL_LAYER)
                ),
                0.6F
        );
    }

    @Override
    public Identifier getTexture(StalkerEntity entity) {
        return TEXTURE;
    }
}
