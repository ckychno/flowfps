package dev.flowfps.mixin;

import dev.flowfps.Config;
import net.minecraft.block.entity.BeaconBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntityRenderDispatcher.class)
public class BlockEntityMixin {
    @Inject(method = "render(Lnet/minecraft/block/entity/BlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V",
            at = @At("HEAD"), cancellable = true)
    private void flowfps$cull(BlockEntity be, float tickDelta, MatrixStack matrices,
                              VertexConsumerProvider consumers, CallbackInfo ci) {
        Config c = Config.INSTANCE;
        MinecraftClient client = MinecraftClient.getInstance();
        if (!c.enabled || client.player == null || be instanceof BeaconBlockEntity) return;
        double max = (double) c.blockEntityDistance * c.blockEntityDistance;
        if (be.getPos().getSquaredDistance(client.gameRenderer.getCamera().getPos()) > max) ci.cancel();
    }
}
