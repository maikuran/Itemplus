
package com.sakalti.sakaplus.client.item;

import net.minecraft.item.Item;
import net.minecraft.util.Identifier;

public final class LockOnScopeOverlay {

    private LockOnScopeOverlay() {
    }

    public static final double MAX_ZOOM_MULTIPLIER = 3.0;

    private static final Identifier SCOPE_TEXTURE =
            new Identifier(
                    "sakaplus",
                    "textures/gui/lock_on_scope.png"
            );

    public static void register(Item rifleItem) {
        GunScopeOverlay.register(
                rifleItem,
                SCOPE_TEXTURE,
                MAX_ZOOM_MULTIPLIER
        );
    }
}
