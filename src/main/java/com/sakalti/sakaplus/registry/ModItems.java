
package com.sakalti.sakaplus.registry;

import net.minecraft.item.*;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;
import com.sakalti.sakaplus.item.*;

public class ModItems {
    public static final Item HP_PLUS = new HPPlusItem(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).maxCount(6));
    public static final Item LIGHT_BERRY_CHEESE = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.LIGHT_BERRY_CHEESE));
    public static final Item GLOW_BERRY_BREAD = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.GLOW_BERRY_BREAD));
    public static final Item HACHIWARI_MANJU = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.HACHIWARI_MANJU));
    public static final Item LIGHT_BERRY = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.LIGHT_BERRY));
    public static final Item CHOCOLATE_BAR = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.CHOCOLATE_BAR));
    public static final Item SWEET_BERRY_PIE = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.SWEET_BERRY_PIE));
    public static final Item GLOW_BERRY_DONUT = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.GLOW_BERRY_DONUT));
    public static final Item KUR_BRUTE_MEAT = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.KUR_BRUTE_MEAT));
    public static final Item TOUFU_A = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.TOUFU_A));
    public static final Item HACHIWARI_MANJU_CHOCO = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB).food(ModFoods.HACHIWARI_MANJU_CHOCO));
    public static final Item LIGHT_STONE = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item CRYOCRYSTAL = new Item(new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item OBSIDIAN_ROD = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item PHOSPHORUS = new Item(new Item.Settings().group(ModTabs.VOLCANOS_TAB));

    public static final Item OVERSHOT = new Overshot(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item IGNITER = new Igniter(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item FIGHTER = new Fighter(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item DANSITE_BOW = new DansiteBowItem(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item VOLCANIC_BOW = new VolcanicBow(new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item LOCK_ON = new LockOn(new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item CRYO_PULSE = new CryoPulse(new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item FORCIS = new Forcis(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item ICY_BOW = new IcyBow(new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item PHOSPHORE = new Phosphore(new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item SULFUR_RIFLE = new SulfurRifle(new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item CRYO_RIFLE = new CryoRifle(new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item CRYOSHOT = new Cryoshot(new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item CRYO_CANNON = new Cryocannon(new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item VOID_BLASTER = new VoidBlaster(new Item.Settings().group(ModTabs.DARKENLANDS_TAB));
    public static final Item KRUZI_RIFLE = new KruziRifle(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item LEATHERGRIP = new Leathergrip(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item CANNON = new Cannon(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));

    public static final Item RAW_PYRONIUM = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item PYRONIUM_INGOT = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item CLOTH = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item VOLC_SHOT = new VolcShot(new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item PERIDOTSHOT = new Peridotshot(new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item PYRONIUM_SWORD = new SwordItem(ModToolMaterials.PYRONIUM, 3, -2.4F, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item PYRONIUM_PICKAXE = new PickaxeItem(ModToolMaterials.PYRONIUM, 1, -2.8F, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));

    public static final Item DANDELITE_INGOT = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item DANDELITE_SWORD = new SwordItem(ModToolMaterials.DANDELITE, 0, -2.4F, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item DANDELITE_PICKAXE = new PickaxeItem(ModToolMaterials.DANDELITE, -2, -2.8F, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));

    public static final Item ROSITE_INGOT = new Item(new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item ROSITE_SWORD = new SwordItem(ModToolMaterials.ROSITE, 0, -2.4F, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item ROSITE_PICKAXE = new PickaxeItem(ModToolMaterials.ROSITE, -2, -2.8F, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));

    public static final Item SULFUR_INGOT = new Item(new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item VOIDSTONE_INGOT = new Item(new Item.Settings().group(ModTabs.DARKENLANDS_TAB));
    public static final Item DARK_POWDER = new Item(new Item.Settings().group(ModTabs.DARKENLANDS_TAB));
    public static final Item SULFUR_SWORD = new SwordItem(ModToolMaterials.SULFUR, 0, -2.4F, new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item SULFUR_PICKAXE = new PickaxeItem(ModToolMaterials.SULFUR, -2, -2.8F, new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item VOIDSTONE_SWORD = new SwordItem(ModToolMaterials.VOIDSTONE, 0, -2.4F, new Item.Settings().group(ModTabs.DARKENLANDS_TAB));
    public static final Item VOIDSTONE_PICKAXE = new PickaxeItem(ModToolMaterials.VOIDSTONE, -2, -2.8F, new Item.Settings().group(ModTabs.DARKENLANDS_TAB));

    public static final Item PYRONIUM_HELMET = new ArmorItem(ModArmorMaterials.PYRONIUM, EquipmentSlot.HEAD, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item PYRONIUM_CHESTPLATE = new ArmorItem(ModArmorMaterials.PYRONIUM, EquipmentSlot.CHEST, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item PYRONIUM_LEGGINGS = new ArmorItem(ModArmorMaterials.PYRONIUM, EquipmentSlot.LEGS, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item PYRONIUM_BOOTS = new ArmorItem(ModArmorMaterials.PYRONIUM, EquipmentSlot.FEET, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));

    public static final Item AMETHOND_HELMET = new ArmorItem(ModArmorMaterials.AMETHOND, EquipmentSlot.HEAD, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item AMETHOND_CHESTPLATE = new ArmorItem(ModArmorMaterials.AMETHOND, EquipmentSlot.CHEST, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item AMETHOND_LEGGINGS = new ArmorItem(ModArmorMaterials.AMETHOND, EquipmentSlot.LEGS, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item AMETHOND_BOOTS = new ArmorItem(ModArmorMaterials.AMETHOND, EquipmentSlot.FEET, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));

    public static final Item CRYSTALLINE_HELMET = new CrystallineArmorItem(ModArmorMaterials.CRYSTALLINE, EquipmentSlot.HEAD, new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item CRYSTALLINE_CHESTPLATE = new CrystallineArmorItem(ModArmorMaterials.CRYSTALLINE, EquipmentSlot.CHEST, new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item CRYSTALLINE_LEGGINGS = new CrystallineArmorItem(ModArmorMaterials.CRYSTALLINE, EquipmentSlot.LEGS, new Item.Settings().group(ModTabs.CYROVILIM_TAB));
    public static final Item CRYSTALLINE_BOOTS = new CrystallineArmorItem(ModArmorMaterials.CRYSTALLINE, EquipmentSlot.FEET, new Item.Settings().group(ModTabs.CYROVILIM_TAB));

    public static final Item VOLCANIC_HELMET = new VolcanicArmorItem(ModArmorMaterials.VOLCANIC, EquipmentSlot.HEAD, new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item VOLCANIC_CHESTPLATE = new VolcanicArmorItem(ModArmorMaterials.VOLCANIC, EquipmentSlot.CHEST, new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item VOLCANIC_LEGGINGS = new VolcanicArmorItem(ModArmorMaterials.VOLCANIC, EquipmentSlot.LEGS, new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item VOLCANIC_BOOTS = new VolcanicArmorItem(ModArmorMaterials.VOLCANIC, EquipmentSlot.FEET, new Item.Settings().group(ModTabs.VOLCANOS_TAB));

    public static final Item INFERNAL_HELMET = new InfernalArmorItem(ModArmorMaterials.INFERNAL, EquipmentSlot.HEAD, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item INFERNAL_CHESTPLATE = new InfernalArmorItem(ModArmorMaterials.INFERNAL, EquipmentSlot.CHEST, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item INFERNAL_LEGGINGS = new InfernalArmorItem(ModArmorMaterials.INFERNAL, EquipmentSlot.LEGS, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));
    public static final Item INFERNAL_BOOTS = new InfernalArmorItem(ModArmorMaterials.INFERNAL, EquipmentSlot.FEET, new Item.Settings().group(ModTabs.STARTER_AND_KRUZIVILIM_TAB));

    public static final Item SULFUR_HELMET = new SulfurArmorItem(ModArmorMaterials.SULFUR, EquipmentSlot.HEAD, new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item SULFUR_CHESTPLATE = new SulfurArmorItem(ModArmorMaterials.SULFUR, EquipmentSlot.CHEST, new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item SULFUR_LEGGINGS = new SulfurArmorItem(ModArmorMaterials.SULFUR, EquipmentSlot.LEGS, new Item.Settings().group(ModTabs.VOLCANOS_TAB));
    public static final Item SULFUR_BOOTS = new SulfurArmorItem(ModArmorMaterials.SULFUR, EquipmentSlot.FEET, new Item.Settings().group(ModTabs.VOLCANOS_TAB));

    private static void registerItem(String name, Item item) {
        Registry.register(Registry.ITEM, new Identifier("sakaplus", name), item);
    }

    public static void register() {
        registerItem("light_berry_cheese", LIGHT_BERRY_CHEESE);
        registerItem("hachiwari_manju", HACHIWARI_MANJU);
        registerItem("glow_berry_bread", GLOW_BERRY_BREAD);
        registerItem("light_berry", LIGHT_BERRY);
        registerItem("kur_brute_meat", KUR_BRUTE_MEAT);
        registerItem("chocolate_bar", CHOCOLATE_BAR);
        registerItem("sweet_berry_pie", SWEET_BERRY_PIE);
        registerItem("glow_berry_donut", GLOW_BERRY_DONUT);
        registerItem("hp_plus", HP_PLUS);
        registerItem("icy_bow", ICY_BOW);
        registerItem("light_stone", LIGHT_STONE);
        registerItem("cryocrystal", CRYOCRYSTAL);
        registerItem("toufu_a", TOUFU_A);
        registerItem("hachiwari_manju_choco", HACHIWARI_MANJU_CHOCO);
        registerItem("overshot", OVERSHOT);
        registerItem("leathergrip", LEATHERGRIP);
        registerItem("kruzi_rifle", KRUZI_RIFLE);
        registerItem("cryo_rifle", CRYO_RIFLE);
        registerItem("raw_pyronium", RAW_PYRONIUM);
        registerItem("pyronium_ingot", PYRONIUM_INGOT);
        registerItem("cloth", CLOTH);
        registerItem("obsidian_rod", OBSIDIAN_ROD);
        registerItem("pyronium_sword", PYRONIUM_SWORD);
        registerItem("pyronium_pickaxe", PYRONIUM_PICKAXE);
        registerItem("pyronium_helmet", PYRONIUM_HELMET);
        registerItem("pyronium_chestplate", PYRONIUM_CHESTPLATE);
        registerItem("pyronium_leggings", PYRONIUM_LEGGINGS);
        registerItem("phosphore", PHOSPHORE);
        registerItem("pyronium_boots", PYRONIUM_BOOTS);
        registerItem("dansite_bow", DANSITE_BOW);
        registerItem("amethond_helmet", AMETHOND_HELMET);
        registerItem("amethond_chestplate", AMETHOND_CHESTPLATE);
        registerItem("amethond_leggings", AMETHOND_LEGGINGS);
        registerItem("amethond_boots", AMETHOND_BOOTS);
        registerItem("crystalline_helmet", CRYSTALLINE_HELMET);
        registerItem("crystalline_chestplate", CRYSTALLINE_CHESTPLATE);
        registerItem("crystalline_leggings", CRYSTALLINE_LEGGINGS);
        registerItem("crystalline_boots", CRYSTALLINE_BOOTS);
        registerItem("volcanic_helmet", VOLCANIC_HELMET);
        registerItem("volcanic_chestplate", VOLCANIC_CHESTPLATE);
        registerItem("volcanic_leggings", VOLCANIC_LEGGINGS);
        registerItem("volcanic_boots", VOLCANIC_BOOTS);
        registerItem("dandelite_ingot", DANDELITE_INGOT);
        registerItem("dandelite_sword", DANDELITE_SWORD);
        registerItem("dandelite_pickaxe", DANDELITE_PICKAXE);
        registerItem("sulfur_ingot", SULFUR_INGOT);
        registerItem("cryo_cannon", CRYO_CANNON);
        registerItem("dark_powder", DARK_POWDER);
        registerItem("fighter", FIGHTER);
        registerItem("igniter", IGNITER);
        registerItem("volc_shot", VOLC_SHOT);
        registerItem("cryoshot", CRYOSHOT);
        registerItem("cryo_pulse", CRYO_PULSE);
        registerItem("lock_on", LOCK_ON);
        registerItem("sulfur_rifle", SULFUR_RIFLE);
        registerItem("phosphorus", PHOSPHORUS);
        registerItem("sulfur_sword", SULFUR_SWORD);
        registerItem("forcis", FORCIS);
        registerItem("peridotshot", PERIDOTSHOT);
        registerItem("volcanic_bow", VOLCANIC_BOW);
        registerItem("cannon", CANNON);
        registerItem("void_blaster", VOID_BLASTER);
        registerItem("sulfur_pickaxe", SULFUR_PICKAXE);
        registerItem("rosite_ingot", ROSITE_INGOT);
        registerItem("rosite_sword", ROSITE_SWORD);
        registerItem("rosite_pickaxe", ROSITE_PICKAXE);
        registerItem("voidstone_ingot", VOIDSTONE_INGOT);
        registerItem("voidstone_sword", VOIDSTONE_SWORD);
        registerItem("voidstone_pickaxe", VOIDSTONE_PICKAXE);
        registerItem("infernal_helmet", INFERNAL_HELMET);
        registerItem("infernal_chestplate", INFERNAL_CHESTPLATE);
        registerItem("infernal_leggings", INFERNAL_LEGGINGS);
        registerItem("infernal_boots", INFERNAL_BOOTS);
        registerItem("sulfur_helmet", SULFUR_HELMET);
        registerItem("sulfur_chestplate", SULFUR_CHESTPLATE);
        registerItem("sulfur_leggings", SULFUR_LEGGINGS);
        registerItem("sulfur_boots", SULFUR_BOOTS);
    }
}
