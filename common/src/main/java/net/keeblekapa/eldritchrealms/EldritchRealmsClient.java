package net.keeblekapa.eldritchrealms;

import dev.architectury.registry.client.level.entity.EntityModelLayerRegistry;
import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsFluids;
import net.keeblekapa.eldritchrealms.entity.EldritchRealmsEntities;
import net.keeblekapa.eldritchrealms.entity.client.EldritchRealmsModelLayers;
import net.keeblekapa.eldritchrealms.entity.client.GlimmerSpore.GlimmerSporeModel;
import net.keeblekapa.eldritchrealms.entity.client.GlimmerSpore.GlimmerSporeRenderer;
import net.keeblekapa.eldritchrealms.entity.client.GloomSpore.GloomSporeModel;
import net.keeblekapa.eldritchrealms.entity.client.GloomSpore.GloomSporeRenderer;
import net.minecraft.client.renderer.RenderType;

public final class EldritchRealmsClient {
    public static void registerEntities() {
        EntityModelLayerRegistry.register(EldritchRealmsModelLayers.GLOOM_SPORE, GloomSporeModel::getTexturedModelData);
        EntityModelLayerRegistry.register(EldritchRealmsModelLayers.GLIMMER_SPORE, GlimmerSporeModel::getTexturedModelData);
        EntityRendererRegistry.register(EldritchRealmsEntities.GLOOM_SPORE, GloomSporeRenderer::new);
        EntityRendererRegistry.register(EldritchRealmsEntities.GLIMMER_SPORE, GlimmerSporeRenderer::new);
    }

    public static void registerRenderLayers() {
        RenderTypeRegistry.register(RenderType.cutout(),
                EldritchRealmsBlocks.UMBRAM_OAK_LEAVES.get(),
                EldritchRealmsBlocks.UMBRAM_OAK_SAPLING.get(),
                EldritchRealmsBlocks.UMBRAM_OAK_TRAPDOOR.get(),
                EldritchRealmsBlocks.UMBRAM_OAK_DOOR.get(),
                EldritchRealmsBlocks.PHONTUM_PETALS.get(),
                EldritchRealmsBlocks.PHONTUM_LEAVES.get(),
                EldritchRealmsBlocks.FLOWERING_PHONTUM_LEAVES.get(),
                EldritchRealmsBlocks.PHONTUM_SAPLING.get(),
                EldritchRealmsBlocks.PHONTUM_TRAPDOOR.get(),
                EldritchRealmsBlocks.PHONTUM_DOOR.get(),
                EldritchRealmsBlocks.ELDEM_LEAVES.get(),
                EldritchRealmsBlocks.ELDEM_SAPLING.get(),
                EldritchRealmsBlocks.ELDEM_TRAPDOOR.get(),
                EldritchRealmsBlocks.ELDEM_DOOR.get(),
                EldritchRealmsBlocks.TILLED_MARRED_SOIL.get(),
                EldritchRealmsBlocks.MYTHRAL_GRASS.get(),
                EldritchRealmsBlocks.TALL_MYTHRAL_GRASS.get(),
                EldritchRealmsBlocks.VIRELUME_GRASS.get(),
                EldritchRealmsBlocks.TALL_VIRELUME_GRASS.get(),
                EldritchRealmsBlocks.NOCTURB_GRASS.get(),
                EldritchRealmsBlocks.TALL_NOCTURB_GRASS.get(),
                EldritchRealmsBlocks.SABLEBELL.get(),
                EldritchRealmsBlocks.ALK_WHEAT.get());
        RenderTypeRegistry.register(
                RenderType.translucent(),
                EldritchRealmsFluids.STILL_EERIE_WATER.get(),
                EldritchRealmsFluids.FLOWING_EERIE_WATER.get()
        );
    }
}
