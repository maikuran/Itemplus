package com.sakalti.thesolar;

import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

/** Materials and complete tool/armor families used by the Overworld, Moon and Mars. */
public final class SolarMaterials {
    private SolarMaterials() {}

    private record Spec(String id, int oreHardness, int oreResistance, int toolDurability,
                        float speed, float damage, int enchantability, int armorDurability,
                        int helmet, int chest, int legs, int boots, float toughness,
                        float knockback, int blockHardness, int blockResistance) {}

    private static final Spec[] ALL = {
        new Spec("cobalt",3,8,430,7.0F,2.0F,16,15,2,6,5,2,0.0F,0.0F,5,15),
        new Spec("limonite",4,10,560,7.5F,2.5F,18,17,2,6,5,2,0.0F,0.0F,6,18),
        new Spec("jade",5,13,680,8.0F,3.0F,20,19,2,7,5,2,0.5F,0.0F,7,25),
        new Spec("ruby",7,18,850,8.5F,3.5F,22,21,3,8,6,3,1.0F,0.0F,8,35),
        new Spec("krillul",9,30,1100,9.5F,4.0F,25,23,3,8,6,3,1.5F,0.05F,10,45),
        new Spec("sitherian",13,65,1350,10.0F,4.5F,26,25,3,9,7,3,2.0F,0.05F,13,65),
        new Spec("hellphyros_remnantius_forgotina",16,80,1900,11.5F,5.5F,30,29,4,10,8,4,3.0F,0.10F,16,80),
        new Spec("selenite",4,10,720,8.2F,3.0F,24,24,3,7,6,3,1.5F,0.10F,4,12),
        new Spec("lunarium",5,13,1450,10.8F,4.8F,30,32,4,9,7,4,3.5F,0.25F,5,18),
        // Martian tool progression: Ferrite -> Blood Crystal -> Ares.
        new Spec("ferrite",3,8,680,8.2F,3.4F,20,23,3,8,6,3,1.0F,0.05F,6,18),
        new Spec("blood_crystal",4,10,950,9.2F,4.1F,24,26,3,9,7,3,2.0F,0.10F,7,25),
        new Spec("ares",5,13,1450,10.6F,5.0F,28,29,4,10,8,4,3.0F,0.15F,9,35)
    };

    public static ToolMaterial LUNARIUM_TOOL;
    public static ToolMaterial ARES_TOOL;

    public static void registerAll() {
        for (Spec spec : ALL) register(spec);
    }

    public static void addIngredients(net.minecraft.world.item.CreativeModeTab.Output out) {
        for (Spec spec : ALL) {
            out.accept(DimensionMod.itemById(spec.id() + "_raw"));
            out.accept(DimensionMod.itemById(spec.id() + "_ingot"));
        }
    }

    public static void addCombat(net.minecraft.world.item.CreativeModeTab.Output out) {
        for (Spec spec : ALL) {
            for (String part : new String[]{"_sword", "_helmet", "_chestplate", "_leggings", "_boots"}) {
                out.accept(DimensionMod.itemById(spec.id() + part));
            }
        }
    }

    public static void addTools(net.minecraft.world.item.CreativeModeTab.Output out) {
        for (Spec spec : ALL) {
            for (String part : new String[]{"_pickaxe", "_axe", "_shovel", "_hoe"}) {
                out.accept(DimensionMod.itemById(spec.id() + part));
            }
        }
    }

    public static void addOres(net.minecraft.world.item.CreativeModeTab.Output out) {
        for (Spec spec : ALL) {
                out.accept(DimensionMod.itemById(spec.id() + "_ore"));
            out.accept(DimensionMod.itemById(spec.id() + "_block"));
        }
    }

    private static void register(Spec spec) {
        String name = spec.id();
        boolean moonMaterial = name.equals("selenite") || name.equals("lunarium");
        boolean martianOreAlreadyRegistered = name.equals("ferrite")
                || name.equals("blood_crystal") || name.equals("ares");

        if (!moonMaterial) {
            if (!martianOreAlreadyRegistered) {
                DimensionMod.registerOreBlock(name + "_ore", spec.oreHardness(), spec.oreResistance(),
                        name.equals("sitherian") || name.equals("hellphyros_remnantius_forgotina")
                                ? SoundType.NETHER_ORE : SoundType.STONE);
            }
        }
        // Every ingot-tier material has a metallic storage block, including Moon and Mars materials.
        DimensionMod.registerBlock(name + "_block", spec.blockHardness(), spec.blockResistance(), SoundType.METAL);

        DimensionMod.registerItem(name + "_raw");
        if (!name.equals("lunarium")) DimensionMod.registerItem(name + "_ingot");

        TagKey<Block> incorrect = TagKey.create(BuiltInRegistries.BLOCK.key(), DimensionMod.id("incorrect_for_" + name + "_tool"));
        TagKey<Item> repair = TagKey.create(BuiltInRegistries.ITEM.key(), DimensionMod.id("repairs_" + name + "_equipment"));
        ToolMaterial tool = new ToolMaterial(incorrect, spec.toolDurability(), spec.speed(), spec.damage(), spec.enchantability(), repair);
        if (name.equals("lunarium")) LUNARIUM_TOOL = tool;
        if (name.equals("ares")) ARES_TOOL = tool;

        DimensionMod.registerItem(name + "_sword", new Item.Properties().sword(tool, 3.0F, -2.4F));
        DimensionMod.registerItem(name + "_pickaxe", new Item.Properties().pickaxe(tool, 1.0F, -2.8F));
        DimensionMod.registerItem(name + "_axe", new Item.Properties().axe(tool, 5.0F, -3.0F));
        DimensionMod.registerItem(name + "_shovel", new Item.Properties().shovel(tool, 1.5F, -3.0F));
        DimensionMod.registerItem(name + "_hoe", new Item.Properties().hoe(tool, 0.0F, -3.0F));

        ResourceKey<EquipmentAsset> asset = ResourceKey.create(EquipmentAssets.ROOT_ID, DimensionMod.id(name));
        ArmorMaterial armor = new ArmorMaterial(spec.armorDurability(), Map.of(
                ArmorType.HELMET, spec.helmet(), ArmorType.CHESTPLATE, spec.chest(),
                ArmorType.LEGGINGS, spec.legs(), ArmorType.BOOTS, spec.boots()),
                spec.enchantability(), SoundEvents.ARMOR_EQUIP_IRON, spec.toughness(), spec.knockback(), repair, asset);
        DimensionMod.registerItem(name + "_helmet", new Item.Properties().humanoidArmor(armor, ArmorType.HELMET)
                .durability(ArmorType.HELMET.getDurability(spec.armorDurability())));
        DimensionMod.registerItem(name + "_chestplate", new Item.Properties().humanoidArmor(armor, ArmorType.CHESTPLATE)
                .durability(ArmorType.CHESTPLATE.getDurability(spec.armorDurability())));
        DimensionMod.registerItem(name + "_leggings", new Item.Properties().humanoidArmor(armor, ArmorType.LEGGINGS)
                .durability(ArmorType.LEGGINGS.getDurability(spec.armorDurability())));
        DimensionMod.registerItem(name + "_boots", new Item.Properties().humanoidArmor(armor, ArmorType.BOOTS)
                .durability(ArmorType.BOOTS.getDurability(spec.armorDurability())));
    }
}
