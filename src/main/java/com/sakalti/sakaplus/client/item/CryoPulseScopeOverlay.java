
package com.sakalti.sakaplus.client.item;

import net.minecraft.item.Item;
import net.minecraft.util.Identifier;

public final class CryoPulseScopeOverlay {

    private CryoPulseScopeOverlay() {
    }

    public static final double MAX_ZOOM_MULTIPLIER = 4.25;

    private static final Identifier SCOPE_TEXTURE =
            new Identifier(
                    "sakaplus",
                    "textures/gui/kruzi_rifle_scoop.png"
            );

    public static void register(Item rifleItem) {
        GunScopeOverlay.register(
                rifleItem,
                SCOPE_TEXTURE,
                MAX_ZOOM_MULTIPLIER
        );
    }
}
