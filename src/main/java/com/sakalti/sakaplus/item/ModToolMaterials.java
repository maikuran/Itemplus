package com.sakalti.sakaplus.item;

import com.sakalti.sakaplus.registry.ModItems;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import java.util.function.Supplier;

public enum ModToolMaterials implements ToolMaterial {

    PYRONIUM(4, 1835, 9.0F, 9.0F, 15,
            () -> Ingredient.ofItems(ModItems.PYRONIUM_INGOT)),


    SULFUR(4, 1171, 19.0F, 16.0F, 10,
            () -> Ingredient.ofItems(ModItems.SULFUR_INGOT)),
    VOIDSTONE(4, 2210, 12.0F, 11.5F, 10,
            () -> Ingredient.ofItems(ModItems.VOIDSTONE_INGOT)),

    DANDELITE(3, 400, 5.5F, 5.5F, 12,
            () -> Ingredient.ofItems(ModItems.DANDELITE_INGOT)),

    ROSITE(4, 1125, 6.5F, 6.5F, 18,
            () -> Ingredient.ofItems(ModItems.ROSITE_INGOT));

    private final int miningLevel;
    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Supplier<Ingredient> repairIngredient;

    ModToolMaterials(int miningLevel, int itemDurability,
                     float miningSpeed, float attackDamage,
                     int enchantability,
                     Supplier<Ingredient> repairIngredient) {
        this.miningLevel = miningLevel;
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getDurability() {
        return this.itemDurability;
    }

    @Override
    public float getMiningSpeedMultiplier() {
        return this.miningSpeed;
    }

    @Override
    public float getAttackDamage() {
        return this.attackDamage;
    }

    @Override
    public int getMiningLevel() {
        return this.miningLevel;
    }

    @Override
    public int getEnchantability() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }
}
