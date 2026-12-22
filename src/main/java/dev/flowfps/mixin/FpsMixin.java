package dev.flowfps.mixin;

import dev.flowfps.Config;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.InactivityFpsLimiter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InactivityFpsLimiter.class)
public class FpsMixin {
    @Inject(method = "update", at = @At("RETURN"), cancellable = true)
    private void flowfps$background(CallbackInfoReturnable<Integer> cir) {
        Config c = Config.INSTANCE;
        if (c.enabled && !MinecraftClient.getInstance().isWindowFocused()) {
            cir.setReturnValue(Math.min(cir.getReturnValueI(), c.backgroundFps));
        }
    }
}
