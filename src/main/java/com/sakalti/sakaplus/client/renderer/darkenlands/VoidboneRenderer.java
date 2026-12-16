package com.sakalti.sakaplus.client.renderer.darkenlands;

import com.sakalti.sakaplus.entity.darkenlands.VoidboneEntity;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.util.Identifier;

public class VoidboneRenderer extends MobEntityRenderer<VoidboneEntity, BipedEntityModel<VoidboneEntity>> {

    private static final Identifier TEXTURE =
        new Identifier("sakaplus", "textures/entity/darkenlands/voidbone.png");

    public VoidboneRenderer(EntityRendererFactory.Context context) {
        super(
            context,
            new BipedEntityModel<>(
                context.getPart(EntityModelLayers.SKELETON)
            ),
            0.5F
        );
    }

    @Override
    public Identifier getTexture(VoidboneEntity entity) {
        return TEXTURE;
    }
}
