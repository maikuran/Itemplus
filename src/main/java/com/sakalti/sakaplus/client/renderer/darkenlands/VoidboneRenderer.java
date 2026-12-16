
package com.sakalti.sakaplus.client.renderer.darkenlands;

import com.sakalti.sakaplus.entity.darkenlands.VoidboneEntity;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SkeletonEntityModel;
import net.minecraft.util.Identifier;

public class VoidboneRenderer extends MobEntityRenderer<VoidboneEntity, SkeletonEntityModel<VoidboneEntity>> {

    private static final Identifier TEXTURE =
        new Identifier("sakaplus", "textures/entity/darkenlands/voidbone.png");

    public VoidboneRenderer(EntityRendererFactory.Context context) {
        super(
            context,
            new SkeletonEntityModel<>(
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
