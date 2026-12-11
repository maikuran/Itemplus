
package com.sakalti.sakaplus.world;

import net.minecraft.block.sapling.SaplingGenerator;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.registry.RegistryEntry;
import net.minecraft.world.gen.feature.ConfiguredFeature;

public class DawnwoodSaplingGenerator extends SaplingGenerator {

    @Override
    protected RegistryEntry<? extends ConfiguredFeature<?, ?>> getTreeFeature(
            Random random,
            boolean bees
    ) {
        return DawnwoodFeatures.getConfiguredTreeEntry();
    }
}
