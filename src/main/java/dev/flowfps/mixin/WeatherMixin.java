package dev.flowfps.mixin;

import dev.flowfps.Config;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherRendering.class)
public class WeatherMixin {
    @Inject(method = "renderPrecipitation(Lnet/minecraft/world/World;Lnet/minecraft/client/render/VertexConsumerProvider;IFLnet/minecraft/util/math/Vec3d;)V",
            at = @At("HEAD"), cancellable = true)
    private void flowfps$weather(World world, VertexConsumerProvider consumers, int ticks, float delta,
                                 Vec3d pos, CallbackInfo ci) {
        if (Config.INSTANCE.enabled && Config.INSTANCE.hideWeather) ci.cancel();
    }
}
