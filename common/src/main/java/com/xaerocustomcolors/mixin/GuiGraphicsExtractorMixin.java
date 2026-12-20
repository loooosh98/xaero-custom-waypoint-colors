package com.xaerocustomcolors.mixin;

import com.xaerocustomcolors.state.MouseOverrideState;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GuiGraphicsExtractor.class)
public class GuiGraphicsExtractorMixin {

    @Shadow private boolean mouseSuppressed;

    @Inject(method = "mouseX", at = @At("HEAD"), cancellable = true)
    private void xcwc_overrideMouseX(CallbackInfoReturnable<Integer> cir) {
        if (MouseOverrideState.active && !mouseSuppressed) cir.setReturnValue(MouseOverrideState.x);
    }

    @Inject(method = "mouseY", at = @At("HEAD"), cancellable = true)
    private void xcwc_overrideMouseY(CallbackInfoReturnable<Integer> cir) {
        if (MouseOverrideState.active && !mouseSuppressed) cir.setReturnValue(MouseOverrideState.y);
    }
}
