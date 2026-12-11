package net.keeblekapa.eldritchrealms.entity.client.GlimmerSpore;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.entity.client.EldritchRealmsModelLayers;
import net.keeblekapa.eldritchrealms.entity.custom.GlimmerSporeEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GlimmerSporeRenderer
        extends MobRenderer<GlimmerSporeEntity, GlimmerSporeModel> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(
            EldritchRealms.MOD_ID,
            "textures/entity/glimmer_spore.png"
    );

    public GlimmerSporeRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new GlimmerSporeModel(
                        context.bakeLayer(EldritchRealmsModelLayers.GLIMMER_SPORE)
                ),
                0.0F
        );

        this.addLayer(new GlimmerSporeMembraneRenderer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(GlimmerSporeEntity entity) {
        return TEXTURE;
    }
}