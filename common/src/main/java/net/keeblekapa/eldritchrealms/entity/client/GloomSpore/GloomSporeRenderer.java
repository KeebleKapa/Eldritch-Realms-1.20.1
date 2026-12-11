package net.keeblekapa.eldritchrealms.entity.client.GloomSpore;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.entity.client.EldritchRealmsModelLayers;
import net.keeblekapa.eldritchrealms.entity.custom.GloomSporeEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GloomSporeRenderer
        extends MobRenderer<GloomSporeEntity, GloomSporeModel> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(
            EldritchRealms.MOD_ID,
            "textures/entity/gloom_spore.png"
    );

    public GloomSporeRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new GloomSporeModel(
                        context.bakeLayer(EldritchRealmsModelLayers.GLOOM_SPORE)
                ),
                0.0F
        );

        this.addLayer(new GloomSporeMembraneRenderer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(GloomSporeEntity entity) {
        return TEXTURE;
    }
}