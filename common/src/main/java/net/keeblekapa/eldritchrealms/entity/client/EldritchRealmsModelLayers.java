package net.keeblekapa.eldritchrealms.entity.client;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class EldritchRealmsModelLayers {

    public static final ModelLayerLocation GLOOM_SPORE =
            new ModelLayerLocation(
                    new ResourceLocation(EldritchRealms.MOD_ID, "gloom_spore"),
                    "main"
            );

    public static final ModelLayerLocation GLIMMER_SPORE =
            new ModelLayerLocation(
                    new ResourceLocation(EldritchRealms.MOD_ID, "glimmer_spore"),
                    "main"
            );
}