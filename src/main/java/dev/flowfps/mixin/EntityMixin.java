package dev.flowfps.mixin;

import dev.flowfps.Config;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public class EntityMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void flowfps$cull(Entity entity, Frustum frustum, double x, double y, double z,
                              CallbackInfoReturnable<Boolean> cir) {
        Config c = Config.INSTANCE;
        if (!c.enabled) return;
        boolean minor = entity instanceof ItemEntity || entity instanceof ExperienceOrbEntity
                || entity instanceof ArmorStandEntity || entity instanceof ItemFrameEntity;
        double max = (double) c.entityDistance * c.entityDistance;
        if (minor && entity.squaredDistanceTo(x, y, z) > max) cir.setReturnValue(false);
    }
}
