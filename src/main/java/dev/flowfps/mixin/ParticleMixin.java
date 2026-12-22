package dev.flowfps.mixin;

import dev.flowfps.Config;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleManager.class)
public class ParticleMixin {
    @Unique
    private int flowfps$added;

    @Inject(method = "tick()V", at = @At("HEAD"))
    private void flowfps$reset(CallbackInfo ci) {
        flowfps$added = 0;
    }

    @Inject(method = "addParticle(Lnet/minecraft/client/particle/Particle;)V", at = @At("HEAD"), cancellable = true)
    private void flowfps$limit(Particle particle, CallbackInfo ci) {
        Config c = Config.INSTANCE;
        if (c.enabled && ++flowfps$added > c.particlesPerTick) ci.cancel();
    }
}
