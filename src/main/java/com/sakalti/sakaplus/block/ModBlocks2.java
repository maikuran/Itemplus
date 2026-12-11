
package com.sakalti.sakaplus.block;

import com.sakalti.sakaplus.world.GreenySaplingGenerator;
import com.sakalti.sakaplus.world.DawnwoodSaplingGenerator;
import com.sakalti.sakaplus.registry.ModFoods;
import com.sakalti.sakaplus.registry.ModTabs;

import net.minecraft.world.BlockView;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.block.*;
import net.minecraft.item.*;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

import java.lang.reflect.Constructor;

public final class ModBlocks2 {
    private ModBlocks2() {}

    // ==========================================
    // Registration
    // ==========================================

    private static Block register(String name, Block block, Item.Settings settings) {
        Identifier id = new Identifier("sakaplus", name);
        Registry.register(Registry.BLOCK, id, block);
        Registry.register(Registry.ITEM, id, new BlockItem(block, settings));
        return block;
    }

    private static Item.Settings normal() {
        return new FabricItemSettings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB);
    }

    private static Item.Settings food() {
        return normal().food(ModFoods.BLOOMSQUER).maxCount(16);
    }

    private static Item.Settings volcanic() {
        return new FabricItemSettings().group(ModTabs.VOLCANOS_TAB);
    }

    private static Item.Settings darkenlands() {
        return new FabricItemSettings().group(ModTabs.DARKENLANDS_TAB);
    }

    private static Block reg(String n, Block b) {
        return register(n, b, normal());
    }

    private static Block regFood(String n, Block b) {
        return register(n, b, food());
    }

    private static Block regVolcanos(String n, Block b) {
        return register(n, b, volcanic());
    }

    private static Block regDarkenlands(String n, Block b) {
        return register(n, b, darkenlands());
    }

    // ==========================================
    // Settings
    // ==========================================

    private static AbstractBlock.Settings stone(float h, float r) {
        return AbstractBlock.Settings.of(Material.STONE).strength(h, r);
    }

    private static AbstractBlock.Settings wood(float h, float r) {
        return AbstractBlock.Settings.of(Material.WOOD)
            .strength(h, r).sounds(BlockSoundGroup.WOOD);
    }

    private static AbstractBlock.Settings darkenStone() {
        return AbstractBlock.Settings.of(Material.STONE)
            .strength(3.0f, 8.0f).requiresTool()
            .sounds(BlockSoundGroup.STONE);
    }

    // ==========================================
    // Building blocks
    // ==========================================

    private static Block stairs(String n, Block b) {
        return reg(n, new StairsBlock(b.getDefaultState(), AbstractBlock.Settings.copy(b)));
    }

    private static Block slab(String n, AbstractBlock.Settings s) {
        return reg(n, new SlabBlock(s));
    }

    private static Block wall(String n, AbstractBlock.Settings s) {
        return reg(n, new WallBlock(s));
    }

    private static Block darkenStairs(String n, Block b) {
        return regDarkenlands(n, new StairsBlock(b.getDefaultState(), AbstractBlock.Settings.copy(b)));
    }

    private static Block darkenSlab(String n, AbstractBlock.Settings s) {
        return regDarkenlands(n, new SlabBlock(s));
    }

    private static Block darkenWall(String n, AbstractBlock.Settings s) {
        return regDarkenlands(n, new WallBlock(s));
    }

    // ==========================================
    // Wooden button
    // ==========================================

    private static Block button(AbstractBlock.Settings s) {
        try {
            Constructor<WoodenButtonBlock> c =
                WoodenButtonBlock.class.getDeclaredConstructor(AbstractBlock.Settings.class);
            c.setAccessible(true);
            return c.newInstance(s);
        } catch (Exception e) {
            throw new RuntimeException("Wooden Button creation failed", e);
        }
    }

    // ==========================================
    // Reusable wood set
    // ==========================================

    private static void woodSet(String id, Block log, Block wood, Block strippedLog,
                                Block strippedWood, Block planks) {
        // This method is intentionally used for shared wood-set construction.
    }

    private static Block[] registerWoodSet(String id, GreenySaplingGenerator generator) {
        Block log = reg(id + "_log", new PillarBlock(wood(2.5f, 4)));
        Block woodBlock = reg(id + "_wood", new PillarBlock(wood(2.5f, 4)));
        Block strippedLog = reg("stripped_" + id + "_log", new PillarBlock(wood(2.5f, 4)));
        Block strippedWood = reg("stripped_" + id + "_wood", new PillarBlock(wood(2.5f, 4)));
        Block planks = reg(id + "_planks", new Block(wood(2.5f, 4)));

        Block stairs = stairs(id + "_stairs", planks);
        Block slab = slab(id + "_slab", AbstractBlock.Settings.copy(planks));
        Block fence = reg(id + "_fence", new FenceBlock(AbstractBlock.Settings.copy(planks)));
        Block gate = reg(id + "_fence_gate", new FenceGateBlock(AbstractBlock.Settings.copy(planks)));
        Block wall = wall(id + "_wall", AbstractBlock.Settings.copy(planks));

        Block leaves = reg(id + "_leaves", new LeavesBlock(
            AbstractBlock.Settings.of(Material.LEAVES).strength(0.2f)
                .ticksRandomly().nonOpaque().sounds(BlockSoundGroup.GRASS)
        ));

        Block sapling = reg(id + "_sapling", new SaplingBlock(generator,
            AbstractBlock.Settings.of(Material.PLANT).noCollision()
                .breakInstantly().sounds(BlockSoundGroup.GRASS)));

        Block door = reg(id + "_door", new DoorBlock(
            AbstractBlock.Settings.of(Material.WOOD).strength(3)
                .nonOpaque().sounds(BlockSoundGroup.WOOD)));

        Block trapdoor = reg(id + "_trapdoor", new TrapdoorBlock(
            AbstractBlock.Settings.of(Material.WOOD).strength(3)
                .nonOpaque().sounds(BlockSoundGroup.WOOD)));

        Block pressurePlate = reg(id + "_pressure_plate", new PressurePlateBlock(
            PressurePlateBlock.ActivationRule.EVERYTHING,
            AbstractBlock.Settings.of(Material.WOOD).noCollision()
                .strength(0.5f).sounds(BlockSoundGroup.WOOD)));

        Block button = reg(id + "_button", ModBlocks2.button(
            AbstractBlock.Settings.of(Material.WOOD).noCollision()
                .strength(0.5f).sounds(BlockSoundGroup.WOOD)));

        return new Block[] {
            log, woodBlock, strippedLog, strippedWood, planks,
            stairs, slab, fence, gate, wall, leaves, sapling,
            door, trapdoor, pressurePlate, button
        };
    }

    // ==========================================
    // Basic blocks
    // ==========================================

    public static final Block IRON_SCAFFOLD =
        reg("iron_scaffold", new IronScaffoldBlock());

    public static final Block BLOOMSQUER =
        regFood("bloomsquer", new Block(wood(1.8f, 3)));

    public static final Block KRUZI_STONE =
        reg("kruzi_stone", new Block(stone(2, 6)));

    public static final Block PYRONIUM_ORE =
        reg("pyronium_ore", new Block(stone(2, 6)));

    public static final Block KRUZI_BRICKS =
        reg("kruzi_bricks", new Block(stone(2, 6)));

    // ==========================================
    // Dandelite
    // ==========================================

    public static final Block DANDELITE_ORE =
        reg("dandelite_ore", new Block(stone(3, 6).requiresTool()));

    public static final Block DANDELITE_BLOCK =
        reg("dandelite_block", new Block(
            AbstractBlock.Settings.of(Material.METAL).strength(5, 6)
                .requiresTool().sounds(BlockSoundGroup.METAL)));

    // ==========================================
    // Rosite
    // ==========================================

    public static final Block ROSITE_ORE =
        reg("rosite_ore", new Block(stone(4, 6).requiresTool()));

    public static final Block ROSITE_BLOCK =
        reg("rosite_block", new Block(
            AbstractBlock.Settings.of(Material.METAL).strength(6, 8)
                .requiresTool().sounds(BlockSoundGroup.METAL)));

    // ==========================================
    // Sulfur
    // ==========================================

    public static final Block SULFUR_ORE =
        regVolcanos("sulfur_ore", new Block(stone(5, 6.5f).requiresTool()));

    public static final Block SULFUR_BLOCK =
        regVolcanos("sulfur_block", new Block(
            AbstractBlock.Settings.of(Material.METAL).strength(9, 12.5f)
                .requiresTool().sounds(BlockSoundGroup.METAL)));

    // ==========================================
    // Kruzi grass
    // ==========================================

    public static final Block KRUZI_GRASS =
        reg("kruzi_grass", new Block(
            AbstractBlock.Settings.of(Material.SOIL).strength(0.6f)));

    public static final Block KRUZI_GRASS_STAIRS = stairs("kruzi_grass_stairs", KRUZI_GRASS);
    public static final Block KRUZI_GRASS_SLAB = slab("kruzi_grass_slab", AbstractBlock.Settings.copy(KRUZI_GRASS));
    public static final Block KRUZI_GRASS_WALL = wall("kruzi_grass_wall", AbstractBlock.Settings.copy(KRUZI_GRASS));

    // ==========================================
    // Kruzi bricks
    // ==========================================

    public static final Block KRUZI_BRICK_STAIRS =
        reg("kruzi_brick_stairs", new StairsBlock(KRUZI_BRICKS.getDefaultState(), stone(2, 6)));

    public static final Block KRUZI_BRICK_SLAB = slab("kruzi_brick_slab", stone(2, 6));
    public static final Block KRUZI_BRICK_WALL = wall("kruzi_brick_wall", stone(2, 6));

    public static final Block CHISELED_KRUZI_BRICKS =
        reg("chiseled_kruzi_bricks", new PillarBlock(stone(2, 6)));

    // ==========================================
    // Greeny wood
    // ==========================================

    public static final Block[] GREENY_WOOD_SET =
        registerWoodSet("greeny", new GreenySaplingGenerator());

    public static final Block GREENY_LOG = GREENY_WOOD_SET[0];
    public static final Block GREENY_WOOD = GREENY_WOOD_SET[1];
    public static final Block STRIPPED_GREENY_LOG = GREENY_WOOD_SET[2];
    public static final Block STRIPPED_GREENY_WOOD = GREENY_WOOD_SET[3];
    public static final Block GREENY_PLANKS = GREENY_WOOD_SET[4];
    public static final Block GREENY_STAIRS = GREENY_WOOD_SET[5];
    public static final Block GREENY_SLAB = GREENY_WOOD_SET[6];
    public static final Block GREENY_FENCE = GREENY_WOOD_SET[7];
    public static final Block GREENY_FENCE_GATE = GREENY_WOOD_SET[8];
    public static final Block GREENY_WALL = GREENY_WOOD_SET[9];
    public static final Block GREENY_LEAVES = GREENY_WOOD_SET[10];
    public static final Block GREENY_SAPLING = GREENY_WOOD_SET[11];
    public static final Block GREENY_DOOR = GREENY_WOOD_SET[12];
    public static final Block GREENY_TRAPDOOR = GREENY_WOOD_SET[13];
    public static final Block GREENY_PRESSURE_PLATE = GREENY_WOOD_SET[14];
    public static final Block GREENY_BUTTON = GREENY_WOOD_SET[15];

    // ==========================================
    // Dawnwood
    // ==========================================

    public static final Block[] DAWNWOOD_WOOD_SET =
        registerWoodSet("dawnwood", new DawnwoodSaplingGenerator());

    public static final Block DAWNWOOD_LOG = DAWNWOOD_WOOD_SET[0];
    public static final Block DAWNWOOD_WOOD = DAWNWOOD_WOOD_SET[1];
    public static final Block STRIPPED_DAWNWOOD_LOG = DAWNWOOD_WOOD_SET[2];
    public static final Block STRIPPED_DAWNWOOD_WOOD = DAWNWOOD_WOOD_SET[3];
    public static final Block DAWNWOOD_PLANKS = DAWNWOOD_WOOD_SET[4];
    public static final Block DAWNWOOD_STAIRS = DAWNWOOD_WOOD_SET[5];
    public static final Block DAWNWOOD_SLAB = DAWNWOOD_WOOD_SET[6];
    public static final Block DAWNWOOD_FENCE = DAWNWOOD_WOOD_SET[7];
    public static final Block DAWNWOOD_FENCE_GATE = DAWNWOOD_WOOD_SET[8];
    public static final Block DAWNWOOD_WALL = DAWNWOOD_WOOD_SET[9];
    public static final Block DAWNWOOD_LEAVES = DAWNWOOD_WOOD_SET[10];
    public static final Block DAWNWOOD_SAPLING = DAWNWOOD_WOOD_SET[11];
    public static final Block DAWNWOOD_DOOR = DAWNWOOD_WOOD_SET[12];
    public static final Block DAWNWOOD_TRAPDOOR = DAWNWOOD_WOOD_SET[13];
    public static final Block DAWNWOOD_PRESSURE_PLATE = DAWNWOOD_WOOD_SET[14];
    public static final Block DAWNWOOD_BUTTON = DAWNWOOD_WOOD_SET[15];

    // ==========================================
    // Kruzivilim weeds
    // ==========================================

    public static class KruzivilimWeedBlock extends PlantBlock {
        public KruzivilimWeedBlock(AbstractBlock.Settings settings) {
            super(settings);
        }

        @Override
        protected boolean canPlantOnTop(BlockState floor, BlockView world,
                                        net.minecraft.util.math.BlockPos pos) {
            return true;
        }
    }

    private static Block weed(String name) {
        return reg(name, new KruzivilimWeedBlock(
            AbstractBlock.Settings.of(Material.PLANT).noCollision()
                .breakInstantly().sounds(BlockSoundGroup.GRASS).ticksRandomly()));
    }

    public static final Block KRUB = weed("krub");
    public static final Block KROVE = weed("krove");

    // ==========================================
    // Special blocks
    // ==========================================

    public static final Block KRUZI_STRUCTURE_BLOCK =
        reg("kruzi_structure_block", new Block(stone(3, 9)));

    public static final Block ANT_HIVE =
        reg("ant_hive", new Block(
            AbstractBlock.Settings.of(Material.WOOD).strength(0.2f, 0.2f)
                .sounds(BlockSoundGroup.WOOD)));

    public static final Block PYRONIUM_BLOCK =
        reg("pyronium_block", new Block(
            AbstractBlock.Settings.of(Material.METAL).strength(17, 14)
                .requiresTool().sounds(BlockSoundGroup.METAL)));

    // ==========================================
    // Darkenlands blocks
    // ==========================================

    public static final Block DARKEN_STONE =
        regDarkenlands("darken_stone", new Block(darkenStone()));

    public static final Block DARKEN_BRICKS =
        regDarkenlands("darken_bricks", new Block(darkenStone()));

    public static final Block DARKEN_GRASS =
        regDarkenlands("darken_grass", new Block(
            AbstractBlock.Settings.of(Material.SOIL).strength(0.8f, 2.0f)
                .sounds(BlockSoundGroup.GRAVEL)));

    public static final Block DARKEN_STONE_STAIRS = darkenStairs("darken_stone_stairs", DARKEN_STONE);
    public static final Block DARKEN_STONE_SLAB = darkenSlab("darken_stone_slab", AbstractBlock.Settings.copy(DARKEN_STONE));
    public static final Block DARKEN_STONE_WALL = darkenWall("darken_stone_wall", AbstractBlock.Settings.copy(DARKEN_STONE));

    public static final Block DARKEN_BRICK_STAIRS = darkenStairs("darken_brick_stairs", DARKEN_BRICKS);
    public static final Block DARKEN_BRICK_SLAB = darkenSlab("darken_brick_slab", AbstractBlock.Settings.copy(DARKEN_BRICKS));
    public static final Block DARKEN_BRICK_WALL = darkenWall("darken_brick_wall", AbstractBlock.Settings.copy(DARKEN_BRICKS));

    // ==========================================
    // Registration entry point
    // ==========================================

    public static void registerBlocks() {}
}
