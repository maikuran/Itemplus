package com.sakalti.sakaplus.client.renderer;

import com.sakalti.sakaplus.entity.EmbereEntity;
import com.sakalti.sakaplus.client.model.EmbereModel;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.entity.model.EntityModelLayer;

public class EmbereRenderer extends MobEntityRenderer<EmbereEntity, EmbereModel> {

    private static final Identifier TEXTURE =
        new Identifier("sakaplus", "textures/entity/embere.png");

    public static final EntityModelLayer MODEL_LAYER =
        new EntityModelLayer(
            new Identifier("sakaplus", "embere"),
            "main"
        );

    public EmbereRenderer(EntityRendererFactory.Context context) {
        super(
            context,
            new EmbereModel(context.getPart(MODEL_LAYER)),
            0.5F
        );
    }

    @Override
    public Identifier getTexture(EmbereEntity entity) {
        return TEXTURE;
    }
}
