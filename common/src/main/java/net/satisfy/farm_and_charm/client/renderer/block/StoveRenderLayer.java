package net.satisfy.farm_and_charm.client.renderer.block;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.satisfy.farm_and_charm.core.block.entity.StoveBlockEntity;

@FunctionalInterface
public interface StoveRenderLayer {
    void render(StoveBlockEntity stove, PoseStack poseStack, MultiBufferSource bufferSource);
}
