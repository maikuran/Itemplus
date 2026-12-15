
package com.sakalti.sakaplus.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.Box;

import com.sakalti.sakaplus.sound.SakaplusSounds;
import com.sakalti.sakaplus.effect.ModEffects;

public class VoidStaff extends StaffItem {

    public VoidStaff(Item.Settings settings) {
        super(
            settings.maxDamage(576),

            24,

            (world, player, hand) -> {

                // 周囲のモブに貫通IIを10秒付与
                if (!world.isClient) {

                    double radius = 12.0D;

                    Box area = player.getBoundingBox().expand(radius);

                    for (LivingEntity entity : world.getEntitiesByClass(
                        LivingEntity.class,
                        area,
                        entity -> entity.isAlive()
                            && entity != player
                            && !entity.isSpectator()
                    )) {

                        entity.addStatusEffect(
                            new StatusEffectInstance(
                                ModEffects.PIERCE,
                                200,
                                1
                            ),
                            player
                        );
                    }
                }

                // 発動音
                world.playSound(
                    null,
                    player.getX(),
                    player.getY(),
                    player.getZ(),
                    SakaplusSounds.StaffUse,
                    SoundCategory.PLAYERS,
                    1.0F,
                    0.8F
                );
            },

            new CatalystCost(
                CatalystItems.STORM_CATALYST,
                3
            ),

            new CatalystCost(
                CatalystItems.FORCE_CATALYST,
                3
            )
        );
    }
}
