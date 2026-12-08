
package com.sakalti.sakaplus.dimension;

import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;
import net.minecraft.util.registry.RegistryKey;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SakaplusDimensions {

    public static final Logger LOGGER = LoggerFactory.getLogger("Sakaplus");
    public static final String MOD_ID = "sakaplus";

    // ==========================================
    // 1. ディメンション関連のキー
    // ==========================================

    public static final RegistryKey<World> KRUZIVILIM_DIMENSION_KEY =
            registerWorldKey("kruzivilim");
    public static final RegistryKey<DimensionType> KRUZIVILIM_DIMENSION_TYPE_KEY =
            registerDimensionTypeKey("kruzivilim");

    public static final RegistryKey<World> VOLCANOS_DIMENSION_KEY =
            registerWorldKey("volcanos");
    public static final RegistryKey<DimensionType> VOLCANOS_DIMENSION_TYPE_KEY =
            registerDimensionTypeKey("volcanos");

    public static final RegistryKey<World> CRYOVILIM_DIMENSION_KEY =
            registerWorldKey("cryovilim");
    public static final RegistryKey<DimensionType> CRYOVILIM_DIMENSION_TYPE_KEY =
            registerDimensionTypeKey("cryovilim");

    // Darkenlands
    public static final RegistryKey<World> DARKENLANDS_DIMENSION_KEY =
            registerWorldKey("darkenlands");
    public static final RegistryKey<DimensionType> DARKENLANDS_DIMENSION_TYPE_KEY =
            registerDimensionTypeKey("darkenlands");

    // ==========================================
    // 2. バイオーム関連のキー
    // ==========================================

    public static final RegistryKey<Biome> KRUZIVILIM_BIOME_KEY =
            registerBiomeKey("kruzivilim_biome");

    public static final RegistryKey<Biome> GREENFOREST_BIOME_KEY =
            registerBiomeKey("greenforest");

    public static final RegistryKey<Biome> CRYOLAND_BIOME_KEY =
            registerBiomeKey("cryoland");

    public static final RegistryKey<Biome> VOLCANOS_BIOME_KEY =
            registerBiomeKey("volcanos");

    // Darkenlands biome (単一バイオーム)
    public static final RegistryKey<Biome> DARKENLANDS_BIOME_KEY =
            registerBiomeKey("darkenlands_biome");

    // ==========================================
    // 3. ノイズ設定（チャンク生成）用のキー
    // ==========================================

    public static final RegistryKey<ChunkGeneratorSettings> KRUZIVILIM_NOISE_SETTINGS_KEY =
            registerNoiseSettingsKey("kruzivilim_noise");

    public static final RegistryKey<ChunkGeneratorSettings> VOLCANOS_NOISE_SETTINGS_KEY =
            registerNoiseSettingsKey("volcanos_noise");

    public static final RegistryKey<ChunkGeneratorSettings> CRYOLAND_NOISE_SETTINGS_KEY =
            registerNoiseSettingsKey("cryoland_noise");

    // Darkenlands noise settings
    public static final RegistryKey<ChunkGeneratorSettings> DARKENLANDS_NOISE_SETTINGS_KEY =
            registerNoiseSettingsKey("darkenlands_noise");

    // ==========================================
    // キー生成用の共通関数
    // ==========================================

    private static RegistryKey<World> registerWorldKey(String path) {
        return RegistryKey.of(
                Registry.WORLD_KEY,
                new Identifier(MOD_ID, path)
        );
    }

    private static RegistryKey<DimensionType> registerDimensionTypeKey(String path) {
        return RegistryKey.of(
                Registry.DIMENSION_TYPE_KEY,
                new Identifier(MOD_ID, path)
        );
    }

    private static RegistryKey<Biome> registerBiomeKey(String path) {
        return RegistryKey.of(
                Registry.BIOME_KEY,
                new Identifier(MOD_ID, path)
        );
    }

    private static RegistryKey<ChunkGeneratorSettings> registerNoiseSettingsKey(String path) {
        return RegistryKey.of(
                Registry.CHUNK_GENERATOR_SETTINGS_KEY,
                new Identifier(MOD_ID, path)
        );
    }

    // ==========================================
    // 初期化処理
    // ==========================================

    public static void register() {
        LOGGER.info("Registering Sakaplus Dimension, Biome, and Noise Keys...");

        LOGGER.info("Kruzivilim Dimension initialized.");
        LOGGER.info("Volcanos Dimension initialized.");
        LOGGER.info("Cryovilim Dimension initialized.");
        LOGGER.info("Darkenlands Dimension initialized.");

        LOGGER.info("Sakaplus Dimensions initialized successfully.");
    }
}
