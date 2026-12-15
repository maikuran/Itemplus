
package com.sakalti.sakaplus.registry;

import java.util.function.Predicate;

import com.sakalti.sakaplus.entity.*;
import com.sakalti.sakaplus.entity.darkenlands.*;

import net.fabricmc.fabric.api.biome.v1.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.*;

import net.minecraft.entity.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.*;
import net.minecraft.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;

public class ModEntities333 {

    private static final String MOD_ID = "sakaplus";

    private static <T extends Entity> EntityType<T> registerEntity(
            String name, SpawnGroup group,
            EntityType.EntityFactory<T> factory,
            float width, float height) {
        return registerEntity(name, group, factory, width, height, 10, 3);
    }

    private static <T extends Entity> EntityType<T> registerEntity(
            String name, SpawnGroup group,
            EntityType.EntityFactory<T> factory,
            float width, float height,
            int tracking, int update) {
        return Registry.register(
                Registry.ENTITY_TYPE,
                new Identifier(MOD_ID, name),
                FabricEntityTypeBuilder.create(group, factory)
                        .dimensions(EntityDimensions.fixed(width, height))
                        .trackRangeBlocks(tracking)
                        .trackedUpdateRate(update)
                        .build()
        );
    }

    // ENTITIES

    public static final EntityType<ScorcherEntity> SCORCHER =
            registerEntity("scorcher", SpawnGroup.MONSTER, ScorcherEntity::new, 0.6F, 1.8F);

    public static final EntityType<PeridotehEntity> PERIDOTEH =
            registerEntity("peridoteh", SpawnGroup.MONSTER, PeridotehEntity::new, 0.9F, 0.9F);

    public static final EntityType<VolcanicKingEntity> VOLCANIC_KING =
            registerEntity("volcanic_king", SpawnGroup.MONSTER, VolcanicKingEntity::new, 2.0F, 2.0F);
    public static final EntityType<CommeleEntity> COMMELE =
            registerEntity("commele", SpawnGroup.MONSTER, CommeleEntity::new, 0.6F, 1.8F);
    public static final EntityType<BasiliskEntity> BASILISK =
            registerEntity("basilisk", SpawnGroup.MONSTER, BasiliskEntity::new, 1.5F, 0.6F);
    public static final EntityType<RiskiskEntity> RISKISK =
            registerEntity("riskisk", SpawnGroup.MONSTER, RiskiskEntity::new, 0.6F, 2.0F);



    public static final EntityType<KuloogieEntity> KULOOGIE =
            registerEntity("kuloogie", SpawnGroup.MONSTER, KuloogieEntity::new, 0.8F, 1.2F);

    public static final EntityType<GoblinEntity> GOBLIN =
            registerEntity("goblin", SpawnGroup.MONSTER, GoblinEntity::new, 1.0F, 1.2F);

    public static final EntityType<KurBruteEntity> KUR_BRUTE =
            registerEntity("kur_brute", SpawnGroup.CREATURE, KurBruteEntity::new, 0.5F, 1.1F);

    public static final EntityType<ArseEntity> ARSE =
            registerEntity("arse", SpawnGroup.MONSTER, ArseEntity::new, 1.2F, 1.8F);

    public static final EntityType<QuartzehEntity> QUARTZEH =
            registerEntity("quartzeh", SpawnGroup.MONSTER, QuartzehEntity::new, 1.4F, 2.8F);

    public static final EntityType<KruziAntEntity> KRUZI_ANT =
            registerEntity("kruzi_ant", SpawnGroup.MONSTER, KruziAntEntity::new, 0.5F, 0.5F, 64, 3);

    public static final EntityType<CryofreezerEntity> CRYOFREEZER =
            registerEntity("cryofreezer", SpawnGroup.MONSTER, CryofreezerEntity::new, 1.5F, 1.5F, 64, 3);
    public static final EntityType<SoulenEntity> SOULEN =
            registerEntity("soulen", SpawnGroup.MONSTER, SoulenEntity::new, 1.5F, 1.5F, 64, 3);
    public static final EntityType<VoidboneEntity> VOIDBONE =
            registerEntity("voidbone", SpawnGroup.MONSTER, VoidboneEntity::new, 0.6F, 1.99F, 64, 3);

    public static final EntityType<CryomageEntity> CRYOMAGE =
            registerEntity("cryomage", SpawnGroup.MONSTER, CryomageEntity::new, 1.5F, 1.5F, 64, 3);

    public static final EntityType<SavannuEntity> SAVANNU =
            registerEntity("savannu", SpawnGroup.MONSTER, SavannuEntity::new, 2.0F, 1.0F, 64, 3);
    public static final EntityType<EmbereEntity> EMBERE =
            registerEntity("embere", SpawnGroup.MONSTER, EmbereEntity::new, 0.8F, 1.2F, 64, 3);
    public static final EntityType<StalkerEntity> STALKER =
            registerEntity("stalker", SpawnGroup.MONSTER, StalkerEntity::new, 0.6F, 1.8F, 64, 3);


    public static final EntityType<CryowarriorEntity> CRYOWARRIOR =
            registerEntity("cryowarrior", SpawnGroup.MONSTER, CryowarriorEntity::new, 0.8F, 2.0F, 64, 3);

    public static final EntityType<CryobeastEntity> CRYOBEAST =
            registerEntity("cryobeast", SpawnGroup.MONSTER, CryobeastEntity::new, 1.2F, 1.8F, 64, 3);

    public static final EntityType<CryoSnakeEntity> CRYOSNAKE =
            registerEntity("cryosnake", SpawnGroup.MONSTER, CryoSnakeEntity::new, 2.0F, 1.2F, 64, 3);

    public static final EntityType<CryopteryxEntity> CRYOPTERYX =
            registerEntity("cryopteryx", SpawnGroup.MONSTER, CryopteryxEntity::new, 2.8F, 2.4F, 128, 1);

    public static final EntityType<WarperdunEntity> WARPERDUN =
            registerEntity("warperdun", SpawnGroup.MONSTER, WarperdunEntity::new, 1.4F, 2.1F);

    public static final EntityType<OganesonEntity> OGANESON =
            registerEntity("oganeson", SpawnGroup.MONSTER, OganesonEntity::new, 0.6F, 1.8F);

    public static final EntityType<NyankoEntity> NYANKO =
            registerEntity("nyanko", SpawnGroup.MONSTER, NyankoEntity::new, 0.8F, 1.2F);

    public static final EntityType<KryosonEntity> KRYOSON =
            registerEntity("kryoson", SpawnGroup.MONSTER, KryosonEntity::new, 2.8F, 2.0F);

    public static final EntityType<BattleNyankoEntity> BATTLE_NYANKO =
            registerEntity("battle_nyanko", SpawnGroup.MONSTER, BattleNyankoEntity::new, 0.8F, 1.2F);

    public static final EntityType<ShyronEntity> SHYRON =
            registerEntity("shyron", SpawnGroup.MONSTER, ShyronEntity::new, 1.5F, 1.5F, 64, 3);

    public static final EntityType<XxenaEntity> XXENA =
            registerEntity("xxena", SpawnGroup.MONSTER, XxenaEntity::new, 1.75F, 1.5F, 64, 3);

    public static final EntityType<BushBeastEntity> BUSHBEAST =
            registerEntity("bushbeast", SpawnGroup.MONSTER, BushBeastEntity::new, 0.8F, 1.2F);

    public static final EntityType<PhosphoranEntity> PHOSPHORAN =
            registerEntity("phosphoran", SpawnGroup.MONSTER, PhosphoranEntity::new, 0.8F, 1.5F, 64, 3);

    public static final EntityType<SulfanEntity> SULFAN =
            registerEntity("sulfan", SpawnGroup.MONSTER, SulfanEntity::new, 1.0F, 1.3F, 64, 3);

    // SPAWN EGGS

    private static Item registerSpawnEgg(
            String name,
            EntityType<? extends MobEntity> type,
            int primary,
            int secondary,
            ItemGroup group) {

        Identifier id = new Identifier(MOD_ID, name);

        if (Registry.ITEM.containsId(id)) {
            throw new IllegalStateException("Duplicate spawn egg registration: " + id);
        }

        return Registry.register(
                Registry.ITEM,
                id,
                new SpawnEggItem(
                        type,
                        primary,
                        secondary,
                        new Item.Settings().group(group)
                )
        );
    }

    public static final Item SCORCHER_SPAWN_EGG =
            registerSpawnEgg("scorcher_spawn_egg", SCORCHER, 0xAA0000, 0xFF5500, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item SAVANNU_SPAWN_EGG =
            registerSpawnEgg("savannu_spawn_egg", SAVANNU, 0x33ff33, 0xcc6600, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item ARSE_SPAWN_EGG =
            registerSpawnEgg("arse_spawn_egg", ARSE, 0xA6A6A6, 0x993300, ModTabs.VOLCANOS_TAB);

    public static final Item PERIDOTEH_SPAWN_EGG =
            registerSpawnEgg("peridoteh_spawn_egg", PERIDOTEH, 0x33cc33, 0x00ff00, ModTabs.VOLCANOS_TAB);

    public static final Item VOLCANIC_KING_SPAWN_EGG =
            registerSpawnEgg("volcanic_king_spawn_egg", VOLCANIC_KING, 0x222222, 0x993300, ModTabs.VOLCANOS_TAB);

    public static final Item WARPERDUN_SPAWN_EGG =
            registerSpawnEgg("warperdun_spawn_egg", WARPERDUN, 0x003366, 0x660099, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item OGANESON_SPAWN_EGG =
            registerSpawnEgg("oganeson_spawn_egg", OGANESON, 0x336699, 0x00FFFF, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item BUSHBEAST_SPAWN_EGG =
            registerSpawnEgg("bushbeast_spawn_egg", BUSHBEAST, 0x33AA33, 0x00AA00, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item NYANKO_SPAWN_EGG =
            registerSpawnEgg("nyanko_spawn_egg", NYANKO, 0xFFFFCC, 0xFF66CC, ModTabs.STARTER_AND_KRUZIVILIM_TAB);
    public static final Item EMBERE_SPAWN_EGG =
            registerSpawnEgg("embere_spawn_egg", EMBERE, 0xFF0000, 0xFF66CC, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item BATTLE_NYANKO_SPAWN_EGG =
            registerSpawnEgg("battle_nyanko_spawn_egg", BATTLE_NYANKO, 0xFFFFCC, 0x999999, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item KUR_BRUTE_SPAWN_EGG =
            registerSpawnEgg("kur_brute_spawn_egg", KUR_BRUTE, 0x999900, 0x999999, ModTabs.STARTER_AND_KRUZIVILIM_TAB);
    public static final Item SOULEN_SPAWN_EGG =
            registerSpawnEgg("soulen_spawn_egg", SOULEN, 0x222222, 0x808080, ModTabs.DARKENLANDS_TAB);
    public static final Item STALKER_SPAWN_EGG =
            registerSpawnEgg("stalker_spawn_egg", STALKER, 0x666666, 0x808080, ModTabs.DARKENLANDS_TAB);
    public static final Item RISKISK_SPAWN_EGG =
            registerSpawnEgg("riskisk_spawn_egg", RISKISK, 0x444444, 0x222222, ModTabs.DARKENLANDS_TAB);
    public static final Item BASILISK_SPAWN_EGG =
            registerSpawnEgg("basilisk_spawn_egg", BASILISK, 0x222222, 0xcccccc, ModTabs.DARKENLANDS_TAB);
    
    public static final Item COMMELE_SPAWN_EGG =
            registerSpawnEgg("commele_spawn_egg", COMMELE, 0x666666, 0xaaaaaa, ModTabs.DARKENLANDS_TAB);


    public static final Item KULOOGIE_SPAWN_EGG =
            registerSpawnEgg("kuloogie_spawn_egg", KULOOGIE, 0x009900, 0x333333, ModTabs.STARTER_AND_KRUZIVILIM_TAB);
    public static final Item VOIDBONE_SPAWN_EGG =
            registerSpawnEgg("voidbone_spawn_egg", VOIDBONE, 0x220022, 0x333333, ModTabs.DARKENLANDS_TAB);

    public static final Item KRUZI_ANT_SPAWN_EGG =
            registerSpawnEgg("kruzi_ant_spawn_egg", KRUZI_ANT, 0xD4AF37, 0xFFD700, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item GOBLIN_SPAWN_EGG =
            registerSpawnEgg("goblin_spawn_egg", GOBLIN, 0x00FF00, 0x009900, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item SHYRON_SPAWN_EGG =
            registerSpawnEgg("shyron_spawn_egg", SHYRON, 0x555577, 0xAAAAAA, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item XXENA_SPAWN_EGG =
            registerSpawnEgg("xxena_spawn_egg", XXENA, 0x8A2BE2, 0xFF66CC, ModTabs.STARTER_AND_KRUZIVILIM_TAB);

    public static final Item CRYOFREEZER_SPAWN_EGG =
            registerSpawnEgg("cryofreezer_spawn_egg", CRYOFREEZER, 0x336699, 0x00FFFF, ModTabs.CYROVILIM_TAB);

    public static final Item CRYOMAGE_SPAWN_EGG =
            registerSpawnEgg("cryomage_spawn_egg", CRYOMAGE, 0x66CCFF, 0x2244AA, ModTabs.CYROVILIM_TAB);

    public static final Item CRYOWARRIOR_SPAWN_EGG =
            registerSpawnEgg("cryowarrior_spawn_egg", CRYOWARRIOR, 0x3366CC, 0x99DDFF, ModTabs.CYROVILIM_TAB);

    public static final Item KRYOSON_SPAWN_EGG =
            registerSpawnEgg("kryoson_spawn_egg", KRYOSON, 0x33CCCC, 0xFFCC00, ModTabs.CYROVILIM_TAB);

    public static final Item CRYOBEAST_SPAWN_EGG =
            registerSpawnEgg("cryobeast_spawn_egg", CRYOBEAST, 0x174B8A, 0xA8E8FF, ModTabs.CYROVILIM_TAB);

    public static final Item CRYOSNAKE_SPAWN_EGG =
            registerSpawnEgg("cryosnake_spawn_egg", CRYOSNAKE, 0x00AA88, 0x55FFCC, ModTabs.CYROVILIM_TAB);

    public static final Item CRYOPTERYX_SPAWN_EGG =
            registerSpawnEgg("cryopteryx_spawn_egg", CRYOPTERYX, 0x66CCFF, 0x112255, ModTabs.CYROVILIM_TAB);

    public static final Item PHOSPHORAN_SPAWN_EGG =
            registerSpawnEgg("phosphoran_spawn_egg", PHOSPHORAN, 0xE6D85C, 0xFF8800, ModTabs.VOLCANOS_TAB);

    public static final Item SULFAN_SPAWN_EGG =
            registerSpawnEgg("sulfan_spawn_egg", SULFAN, 0xD9B52B, 0x553311, ModTabs.VOLCANOS_TAB);

    public static final Item QUARTZEH_SPAWN_EGG =
            registerSpawnEgg("quartzeh_spawn_egg", QUARTZEH, 0xCCCCCC, 0xEEEEEE, ModTabs.VOLCANOS_TAB);

    // ATTRIBUTES

    private static <T extends LivingEntity> void registerAttributes(
            EntityType<T> type,
            DefaultAttributeContainer.Builder attributes) {
        FabricDefaultAttributeRegistry.register(type, attributes);
    }

    private static void registerAllAttributes() {
        registerAttributes(SCORCHER, ScorcherEntity.createAttributes());
        registerAttributes(VOLCANIC_KING, VolcanicKingEntity.createAttributes());
        registerAttributes(SAVANNU, SavannuEntity.createAttributes());
        registerAttributes(KULOOGIE, KuloogieEntity.createAttributes());
        registerAttributes(KUR_BRUTE, KurBruteEntity.createAttributes());
        registerAttributes(KRUZI_ANT, KruziAntEntity.createKruziAntAttributes());
        registerAttributes(CRYOFREEZER, CryofreezerEntity.createAttributes());
        registerAttributes(GOBLIN, GoblinEntity.createAttributes());
        registerAttributes(ARSE, ArseEntity.createAttributes());
        registerAttributes(CRYOMAGE, CryomageEntity.createAttributes());
        registerAttributes(CRYOWARRIOR, CryowarriorEntity.createAttributes());
        registerAttributes(CRYOBEAST, CryobeastEntity.createAttributes());
        registerAttributes(VOIDBONE, VoidboneEntity.createAttributes());
        registerAttributes(CRYOSNAKE, CryoSnakeEntity.createAttributes());
        registerAttributes(CRYOPTERYX, CryopteryxEntity.createAttributes());
        registerAttributes(STALKER, StalkerEntity.createAttributes());
        registerAttributes(WARPERDUN, WarperdunEntity.createAttributes());
        registerAttributes(PERIDOTEH, PeridotehEntity.createAttributes());
        registerAttributes(SOULEN, SoulenEntity.createAttributes());
        registerAttributes(KRYOSON, KryosonEntity.createAttributes());
        registerAttributes(BASILISK, BasiliskEntity.createAttributes());
        registerAttributes(RISKISK, RiskiskEntity.createAttributes());
        registerAttributes(BUSHBEAST, BushBeastEntity.createAttributes());
        registerAttributes(OGANESON, OganesonEntity.createAttributes());
        registerAttributes(NYANKO, NyankoEntity.createAttributes());
        registerAttributes(COMMELE, CommeleEntity.createAttributes());
        registerAttributes(BATTLE_NYANKO, BattleNyankoEntity.createAttributes());
        registerAttributes(SHYRON, ShyronEntity.createAttributes());
        registerAttributes(EMBERE, EmbereEntity.createAttributes());
        registerAttributes(XXENA, XxenaEntity.createAttributes());
        registerAttributes(QUARTZEH, QuartzehEntity.createAttributes());
        registerAttributes(PHOSPHORAN, PhosphoranEntity.createAttributes());
        registerAttributes(SULFAN, SulfanEntity.createAttributes());
    }

    // NATURAL SPAWNING

    private static void registerNaturalSpawn(
            EntityType<? extends MobEntity> entity,
            Predicate<BiomeSelectionContext> selector,
            SpawnGroup group,
            int weight,
            int min,
            int max) {
        BiomeModifications.addSpawn(selector, group, entity, weight, min, max);
    }

    private static Predicate<BiomeSelectionContext> biomeTag(String tagName) {
        TagKey<Biome> tag = TagKey.of(
                Registry.BIOME_KEY,
                new Identifier("minecraft", tagName)
        );
        return BiomeSelectors.tag(tag);
    }

    private static void registerNaturalSpawns() {

        // Crimson Forest
        registerNaturalSpawn(
                SCORCHER,
                BiomeSelectors.includeByKey(BiomeKeys.CRIMSON_FOREST),
                SpawnGroup.MONSTER,
                8, 1, 2
        );
        registerNaturalSpawn(
                EMBERE,
                BiomeSelectors.includeByKey(BiomeKeys.NETHER_WASTES),
                SpawnGroup.MONSTER,
                35, 1, 2
        );

        // Overworld全体
        Predicate<BiomeSelectionContext> overworld = biomeTag("is_overworld");

        // Jungle系
        Predicate<BiomeSelectionContext> jungle = biomeTag("is_jungle");

        // Savanna系
        Predicate<BiomeSelectionContext> savanna = biomeTag("is_savanna");

        registerNaturalSpawn(
                NYANKO,
                overworld,
                SpawnGroup.MONSTER,
                90, 1, 2
        );

        registerNaturalSpawn(
                GOBLIN,
                overworld,
                SpawnGroup.MONSTER,
                95, 1, 2
        );

        registerNaturalSpawn(
                BUSHBEAST,
                jungle,
                SpawnGroup.MONSTER,
                95, 1, 2
        );

        registerNaturalSpawn(
                SAVANNU,
                savanna,
                SpawnGroup.MONSTER,
                95, 1, 2
        );

        // Warped Forest / Crimson Forest
        registerNaturalSpawn(
                OGANESON,
                BiomeSelectors.includeByKey(
                        BiomeKeys.WARPED_FOREST,
                        BiomeKeys.CRIMSON_FOREST
                ),
                SpawnGroup.MONSTER,
                1, 1, 2
        );
    }

    // REGISTER

    public static void register() {
        registerAllAttributes();
        registerNaturalSpawns();
    }
}
