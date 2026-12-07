package com.sakalti.sakaplus.mixin;

import com.sakalti.sakaplus.client.item.KruziRifleScopeOverlay;
import com.sakalti.sakaplus.client.item.CryoPulseScopeOverlay;
import com.sakalti.sakaplus.client.item.LockOnScopeOverlay;
import com.sakalti.sakaplus.client.item.FighterScopeOverlay;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class SniperZoomMixin {

    @Inject(
            method = "getFov",
            at = @At("RETURN"),
            cancellable = true
    )
    private void sakaplus$applySniperZoom(
            Camera camera,
            float tickDelta,
            boolean changingFov,
            CallbackInfoReturnable<Double> cir
    ) {
        double zoomMultiplier = 1.0;

        zoomMultiplier = Math.max(zoomMultiplier,
                KruziRifleScopeOverlay.getZoomMultiplier());

        zoomMultiplier = Math.max(zoomMultiplier,
                CryoPulseScopeOverlay.getZoomMultiplier());

        zoomMultiplier = Math.max(zoomMultiplier,
                LockOnScopeOverlay.getZoomMultiplier());

        zoomMultiplier = Math.max(zoomMultiplier,
                FighterScopeOverlay.getZoomMultiplier());

        if (zoomMultiplier <= 1.0) {
            return;
        }

        cir.setReturnValue(cir.getReturnValue() / zoomMultiplier);
    }
}
