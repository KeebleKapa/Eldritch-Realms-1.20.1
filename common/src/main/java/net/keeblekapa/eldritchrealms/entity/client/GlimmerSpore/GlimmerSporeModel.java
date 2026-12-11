package net.keeblekapa.eldritchrealms.entity.client.GlimmerSpore;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.keeblekapa.eldritchrealms.entity.custom.GlimmerSporeEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.LightTexture;

public class GlimmerSporeModel extends EntityModel<GlimmerSporeEntity> {

    private final ModelPart GlimmerSpore;
    private final ModelPart membrane;
    private final ModelPart core;

    public GlimmerSporeModel(ModelPart root) {
        this.GlimmerSpore = root.getChild("GlimmerSpore");
        this.membrane = this.GlimmerSpore.getChild("membrane");
        this.core = this.GlimmerSpore.getChild("core");
    }
    public static LayerDefinition getTexturedModelData() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();
        PartDefinition GlimmerSpore = modelPartData.addOrReplaceChild("GlimmerSpore", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition membrane = GlimmerSpore.addOrReplaceChild("membrane", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -4.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition core = GlimmerSpore.addOrReplaceChild("core", CubeListBuilder.create().texOffs(0, 8).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(modelData, 16, 16);
    }
    @Override
    public void setupAnim(GlimmerSporeEntity entity,
                          float limbSwing,
                          float limbSwingAmount,
                          float ageInTicks,
                          float netHeadYaw,
                          float headPitch) {

        float pulse = 1.0F +
                (float) Math.sin(ageInTicks * 0.12F) * 0.08F;

        // Pulsate the outer membrane
        this.membrane.xScale = pulse;
        this.membrane.yScale = pulse;
        this.membrane.zScale = pulse;

        // Slight vertical bobbing
        this.GlimmerSpore.y = 24.0F +
                (float) Math.sin(ageInTicks * 0.08F) * 0.4F;
    }
    @Override
    public void renderToBuffer(PoseStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {

        matrices.pushPose();

        this.GlimmerSpore.translateAndRotate(matrices);

        this.core.render(
                matrices,
                vertexConsumer,
                LightTexture.FULL_BRIGHT,
                overlay,
                red,
                green,
                blue,
                alpha
        );

        matrices.popPose();
    }

    public void renderMembrane(PoseStack matrices, VertexConsumer vertexConsumer, int light, int overlay) {

        matrices.pushPose();

        this.GlimmerSpore.translateAndRotate(matrices);

        this.membrane.render(
                matrices,
                vertexConsumer,
                light,
                overlay,
                1.0F,
                1.0F,
                1.0F,
                1.0F
        );

        matrices.popPose();
    }
}