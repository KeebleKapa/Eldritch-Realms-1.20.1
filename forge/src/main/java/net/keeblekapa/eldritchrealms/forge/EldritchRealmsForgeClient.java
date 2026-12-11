package net.keeblekapa.eldritchrealms.forge;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.EldritchRealmsClient;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsFluids;
import net.keeblekapa.eldritchrealms.entity.EldritchRealmsEntities;
import net.keeblekapa.eldritchrealms.entity.client.EldritchRealmsModelLayers;
import net.keeblekapa.eldritchrealms.entity.client.GlimmerSpore.GlimmerSporeModel;
import net.keeblekapa.eldritchrealms.entity.client.GlimmerSpore.GlimmerSporeRenderer;
import net.keeblekapa.eldritchrealms.entity.client.GloomSpore.GloomSporeModel;
import net.keeblekapa.eldritchrealms.entity.client.GloomSpore.GloomSporeRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = EldritchRealms.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class EldritchRealmsForgeClient {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(EldritchRealmsModelLayers.GLOOM_SPORE, GloomSporeModel::getTexturedModelData);
        event.registerLayerDefinition(EldritchRealmsModelLayers.GLIMMER_SPORE, GlimmerSporeModel::getTexturedModelData);
    }
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EldritchRealmsEntities.GLOOM_SPORE.get(), GloomSporeRenderer::new);
        event.registerEntityRenderer(EldritchRealmsEntities.GLIMMER_SPORE.get(), GlimmerSporeRenderer::new);
    }
    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {

            EldritchRealmsClient.registerRenderLayers();

            var extensions = IClientFluidTypeExtensions.of(
                    EldritchRealmsFluids.STILL_EERIE_WATER.get()
            );

            EldritchRealms.LOGGER.info(
                    "Eerie Water Still Texture: {}",
                    extensions.getStillTexture()
            );

            EldritchRealms.LOGGER.info(
                    "Eerie Water Flowing Texture: {}",
                    extensions.getFlowingTexture()
            );

            EldritchRealms.LOGGER.info(
                    "Eerie Water Overlay Texture: {}",
                    extensions.getOverlayTexture()
            );
        });
    }
}
