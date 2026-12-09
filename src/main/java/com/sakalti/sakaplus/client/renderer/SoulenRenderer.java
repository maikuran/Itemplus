
package com.sakalti.sakaplus.client.renderer;

import com.sakalti.sakaplus.entity.SoulenEntity;
import com.sakalti.sakaplus.client.model.SoulenModel;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class SoulenRenderer extends MobEntityRenderer<SoulenEntity, SoulenModel> {

    private static final Identifier TEXTURE = new Identifier(
            "sakaplus",
            "textures/entity/soulen.png"
    );

    public static final EntityModelLayer MODEL_LAYER = new EntityModelLayer(
            new Identifier("sakaplus", "soulen"),
            "main"
    );

    public SoulenRenderer(EntityRendererFactory.Context context) {
        super(
                context,
                new SoulenModel(context.getPart(MODEL_LAYER)),
                0.5F
        );
    }

    @Override
    public Identifier getTexture(SoulenEntity entity) {
        return TEXTURE;
    }
}
