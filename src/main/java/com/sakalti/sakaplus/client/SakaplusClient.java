package com.sakalti.sakaplus.client;

import com.sakalti.sakaplus.client.model.*;
import com.sakalti.sakaplus.client.model.darkenlands.*;
import com.sakalti.sakaplus.client.item.*;
import com.sakalti.sakaplus.effect.*;
import com.sakalti.sakaplus.client.renderer.*;
import com.sakalti.sakaplus.client.renderer.darkenlands.*;
import com.sakalti.sakaplus.registry.*;
import com.sakalti.sakaplus.block.ModBlocks2;
import com.sakalti.sakaplus.player.skill.SkillUI;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.object.builder.v1.client.model.FabricModelPredicateProviderRegistry;

import net.minecraft.block.Block;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.entity.ai.RangedAttackMob;
import net.minecraft.item.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class SakaplusClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerClientSystems();
        registerAllBowPredicates();
        registerBlockRenderLayers();
        registerEntityRenderers();
        registerModelLayers();
    }

    private void registerClientSystems() {
        GunRecoil.register();
        FighterScopeOverlay.register(ModItems.FIGHTER);
        KruziRifleScopeOverlay.register(ModItems.KRUZI_RIFLE);
        CryoPulseScopeOverlay.register(ModItems.CRYO_PULSE);
        LockOnScopeOverlay.register(ModItems.LOCK_ON);
        SkillUI.registerClientNetworking();
        KruziRifleKeybind.register();
        new ParalyzeHandler().onInitializeClient();
        HealthBarHud.register();
        new LightBlockOverlay().onInitializeClient();
    }

    private void registerAllBowPredicates() {
        for (Item item : Registry.ITEM) {
            if (!(item instanceof BowItem)) continue;

            Identifier itemId = Registry.ITEM.getId(item);
            if (itemId == null || "minecraft".equals(itemId.getNamespace())) continue;

            FabricModelPredicateProviderRegistry.register(item, new Identifier("pulling"),
                (stack, world, entity, seed) ->
                    entity != null && entity.isUsingItem()
                    && ItemStack.areEqual(entity.getActiveItem(), stack) ? 1.0F : 0.0F);

            FabricModelPredicateProviderRegistry.register(item, new Identifier("pull"),
                (stack, world, entity, seed) -> {
                    if (entity == null || !entity.isUsingItem()
                        || !ItemStack.areEqual(entity.getActiveItem(), stack)) return 0.0F;

                    int elapsed = stack.getMaxUseTime() - entity.getItemUseTimeLeft();
                    return BowItem.getPullProgress(elapsed);
                });
        }
    }

    private void registerBlockRenderLayers() {
        registerCutout(
            ModBlocks2.GREENY_LEAVES,
            ModBlocks2.GREENY_SAPLING,
            ModBlocks2.GREENY_DOOR,
            ModBlocks2.GREENY_TRAPDOOR,

            ModBlocks2.DAWNWOOD_LEAVES,
            ModBlocks2.DAWNWOOD_SAPLING,
            ModBlocks2.DAWNWOOD_DOOR,
            ModBlocks2.DAWNWOOD_TRAPDOOR,

            ModBlocks2.KRUB,
            ModBlocks2.KROVE
        );
    }

    private void registerCutout(Block... blocks) {
        for (Block block : blocks) {
            BlockRenderLayerMap.INSTANCE.putBlock(block, RenderLayer.getCutout());
        }
    }

    private void registerEntityRenderers() {
        EntityRendererRegistry.register(ModBeamEntities.BEAM_PROJECTILE, BeamProjectileRenderer::new);
        EntityRendererRegistry.register(ModBeamEntities.LONG_KNIFE_PROJECTILE, LongKnifeRenderer::new);

        EntityRendererRegistry.register(ModEntities333.SCORCHER, ScorcherRenderer::new);
        EntityRendererRegistry.register(ModEntities333.SHYRON, ShyronRenderer::new);
        EntityRendererRegistry.register(ModEntities333.ARSE, ArseRenderer::new);
        EntityRendererRegistry.register(ModEntities333.EMBERE, EmbereRenderer::new);
        EntityRendererRegistry.register(ModEntities333.VOLCANIC_KING, VolcanicKingRenderer::new);
        EntityRendererRegistry.register(ModEntities333.COMMELE, CommeleRenderer::new);
        EntityRendererRegistry.register(ModEntities333.BUSHBEAST, BushBeastRenderer::new);
        EntityRendererRegistry.register(ModEntities333.XXENA, XxenaRenderer::new);
        EntityRendererRegistry.register(ModEntities333.SOULEN, SoulenRenderer::new);
        EntityRendererRegistry.register(ModEntities333.CRYOFREEZER, CryofreezerRenderer::new);
        EntityRendererRegistry.register(ModEntities333.CRYOMAGE, CryomageRenderer::new);
        EntityRendererRegistry.register(ModEntities333.CRYOWARRIOR, CryowarriorRenderer::new);
        EntityRendererRegistry.register(ModEntities333.PERIDOTEH, PeridotehRenderer::new);
        EntityRendererRegistry.register(ModEntities333.CRYOBEAST, CryobeastRenderer::new);
        EntityRendererRegistry.register(ModEntities333.SAVANNU, SavannuRenderer::new);
        EntityRendererRegistry.register(ModEntities333.CRYOSNAKE, CryoSnakeRenderer::new);
        EntityRendererRegistry.register(ModEntities333.GOBLIN, GoblinRenderer::new);
        EntityRendererRegistry.register(ModEntities333.CRYOPTERYX, CryopteryxRenderer::new);
        EntityRendererRegistry.register(ModEntities333.KULOOGIE, KuloogieRenderer::new);
        EntityRendererRegistry.register(ModEntities333.STALKER, StalkerRenderer::new);
        EntityRendererRegistry.register(ModEntities333.QUARTZEH, QuartzehRenderer::new);
        EntityRendererRegistry.register(ModEntities333.KUR_BRUTE, KurBruteRenderer::new);
        EntityRendererRegistry.register(ModEntities333.WARPERDUN, WarperdunRenderer::new);
        EntityRendererRegistry.register(ModEntities333.NYANKO, NyankoRenderer::new);
        EntityRendererRegistry.register(ModEntities333.BATTLE_NYANKO, BattleNyankoRenderer::new);
        EntityRendererRegistry.register(ModEntities333.KRUZI_ANT, KruziAntRenderer::new);
        EntityRendererRegistry.register(ModEntities333.OGANESON, OganesonRenderer::new);
        EntityRendererRegistry.register(ModEntities333.KRYOSON, KryosonRenderer::new);
        EntityRendererRegistry.register(ModEntities333.RISKISK, RiskiskRenderer::new);
        EntityRendererRegistry.register(ModEntities333.BASILISK, BasiliskRenderer::new);
        EntityRendererRegistry.register(ModEntities333.PHOSPHORAN, PhosphoranRenderer::new);
        EntityRendererRegistry.register(ModEntities333.SULFAN, SulfanRenderer::new);
    }

    private void registerModelLayers() {
        registerLayer(ScorcherRenderer.MODEL_LAYER, ScorcherModel::getTexturedModelData);
        registerLayer(BushBeastRenderer.MODEL_LAYER, BushBeastModel::getTexturedModelData);
        registerLayer(KuloogieRenderer.MODEL_LAYER, KuloogieModel::getTexturedModelData);
        registerLayer(KurBruteRenderer.MODEL_LAYER, KurBruteModel::getTexturedModelData);
        registerLayer(WarperdunRenderer.MODEL_LAYER, WarperdunModel::getTexturedModelData);
        registerLayer(KruziAntRenderer.MODEL_LAYER, KruziAntModel::getTexturedModelData);
        registerLayer(NyankoRenderer.MODEL_LAYER, NyankoModel::getTexturedModelData);
        registerLayer(CommeleRenderer.MODEL_LAYER, CommeleModel::getTexturedModelData);
        registerLayer(BattleNyankoRenderer.MODEL_LAYER, BattleNyankoModel::getTexturedModelData);
        registerLayer(OganesonRenderer.MODEL_LAYER, OganesonModel::getTexturedModelData);

        registerLayer(CryofreezerRenderer.MODEL_LAYER, CryofreezerModel::getTexturedModelData);
        registerLayer(CryomageRenderer.MODEL_LAYER, CryoHumanoidModel::getTexturedModelData);
        registerLayer(CryowarriorRenderer.MODEL_LAYER, CryoHumanoidModel::getTexturedModelData);
        registerLayer(CryobeastRenderer.MODEL_LAYER, CryobeastModel::getTexturedModelData);
        registerLayer(CryoSnakeRenderer.MODEL_LAYER, CryoSnakeModel::getTexturedModelData);
        registerLayer(CryopteryxRenderer.MODEL_LAYER, CryopteryxModel::getTexturedModelData);

        registerLayer(ShyronRenderer.MODEL_LAYER, ShyronModel::getTexturedModelData);
        registerLayer(EmbereRenderer.MODEL_LAYER, EmbereModel::getTexturedModelData);
        registerLayer(StalkerRenderer.MODEL_LAYER, StalkerModel::getTexturedModelData);
        registerLayer(XxenaRenderer.MODEL_LAYER, XxenaModel::getTexturedModelData);
        registerLayer(ArseRenderer.MODEL_LAYER, ArseModel::getTexturedModelData);
        registerLayer(KryosonRenderer.MODEL_LAYER, KryosonModel::getTexturedModelData);
        registerLayer(PhosphoranRenderer.MODEL_LAYER, PhosphoranModel::getTexturedModelData);
        registerLayer(PeridotehRenderer.MODEL_LAYER, PeridotehModel::getTexturedModelData);
        registerLayer(RiskiskRenderer.MODEL_LAYER, RiskiskModel::getTexturedModelData);
        registerLayer(BasiliskRenderer.MODEL_LAYER, BasiliskModel::getTexturedModelData);
        registerLayer(GoblinRenderer.MODEL_LAYER, GoblinModel::getTexturedModelData);
        registerLayer(SavannuRenderer.MODEL_LAYER, SavannuModel::getTexturedModelData);

        registerLayer(LongKnifeRenderer.LAYER, LongKnifeModel::getTexturedModelData);
        registerLayer(VolcanicKingRenderer.MODEL_LAYER, VolcanicKingModel::getTexturedModelData);
        registerLayer(QuartzehRenderer.MODEL_LAYER, QuartzehModel::getTexturedModelData);
        registerLayer(SulfanRenderer.MODEL_LAYER, SulfanModel::getTexturedModelData);
        registerLayer(SoulenRenderer.MODEL_LAYER, SoulenModel::getTexturedModelData);
    }

    private void registerLayer(
        EntityModelLayer layer,
        EntityModelLayerRegistry.TexturedModelDataProvider provider
    ) {
        EntityModelLayerRegistry.registerModelLayer(layer, provider);
    }
}
