package net.keeblekapa.eldritchrealms.entity.client.GlimmerSpore;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.keeblekapa.eldritchrealms.entity.custom.GlimmerSporeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;

public class GlimmerSporeMembraneRenderer
        extends RenderLayer<GlimmerSporeEntity, GlimmerSporeModel> {

    public GlimmerSporeMembraneRenderer(
            RenderLayerParent<GlimmerSporeEntity, GlimmerSporeModel> context) {
        super(context);
    }

    @Override
    public void render(
            PoseStack matrices,
            MultiBufferSource vertexConsumers,
            int light,
            GlimmerSporeEntity entity,
            float limbAngle,
            float limbDistance,
            float tickDelta,
            float animationProgress,
            float headYaw,
            float headPitch) {

        if (entity.isInvisible()) {
            return;
        }

        VertexConsumer vertexConsumer = vertexConsumers.getBuffer(
                RenderType.entityTranslucentCull(
                        GlimmerSporeRenderer.TEXTURE
                )
        );

        this.getParentModel().renderMembrane(
                matrices,
                vertexConsumer,
                light,
                LivingEntityRenderer.getOverlayCoords(entity, 0.0F)
        );
    }
}