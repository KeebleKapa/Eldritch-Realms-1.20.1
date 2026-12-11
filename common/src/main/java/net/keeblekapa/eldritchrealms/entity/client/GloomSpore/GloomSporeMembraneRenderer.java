package net.keeblekapa.eldritchrealms.entity.client.GloomSpore;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.keeblekapa.eldritchrealms.entity.custom.GloomSporeEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;

public class GloomSporeMembraneRenderer
        extends RenderLayer<GloomSporeEntity, GloomSporeModel> {

    public GloomSporeMembraneRenderer(
            RenderLayerParent<GloomSporeEntity, GloomSporeModel> context) {
        super(context);
    }

    @Override
    public void render(
            PoseStack matrices,
            MultiBufferSource vertexConsumers,
            int light,
            GloomSporeEntity entity,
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
                        GloomSporeRenderer.TEXTURE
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