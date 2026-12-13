package com.sakalti.sakaplus.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;

import java.util.UUID;

public class PierceEffect extends StatusEffect {
    // MudoStatusEffectと被らない新しいUUIDを設定
    public static final UUID PIERCE_UUID = UUID.fromString("e4a8f1b2-3c9d-4e7a-8b1f-9d2c5a6e7f01");

    public PierceEffect() {
        // 有害なエフェクト (色は任意で変更してください。例: 鉄や破砕をイメージしたグレー)
        super(StatusEffectCategory.HARMFUL, 0x708090);
    }

    @Override
    public String getTranslationKey() {
        return "effect.sakaplus.pierce";
    }

    @Override
    public void applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (entity.getWorld().isClient()) return;

        // 防具込みの防御力属性を取得
        EntityAttributeInstance attribute = entity.getAttributeInstance(EntityAttributes.GENERIC_ARMOR);
        if (attribute == null) return;

        EntityAttributeModifier existing = attribute.getModifier(PIERCE_UUID);
        // エフェクトレベルは (amplifier + 1) なので、レベル × 2 を計算
        double desiredReduction = (amplifier + 1) * 2.0;

        // すでに同じ減少値が適用されていれば何もしない
        if (existing != null && existing.getValue() == -desiredReduction) {
            return;
        }

        // 既存のデバフを削除
        if (existing != null) {
            attribute.removeModifier(existing);
        }

        // 新規の防御力減少デバフを追加
        EntityAttributeModifier modifier = new EntityAttributeModifier(
                PIERCE_UUID,
                "pierce_armor_penalty",
                -desiredReduction,
                EntityAttributeModifier.Operation.ADDITION
        );
        attribute.addPersistentModifier(modifier);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }

    @Override
    public void onRemoved(LivingEntity entity, AttributeContainer attributes, int amplifier) {
        if (entity.getWorld().isClient()) return;

        EntityAttributeInstance attribute = attributes.getCustomInstance(EntityAttributes.GENERIC_ARMOR);
        if (attribute == null) return;

        EntityAttributeModifier modifier = attribute.getModifier(PIERCE_UUID);
        if (modifier != null) {
            attribute.removeModifier(modifier);
        }
    }
}
