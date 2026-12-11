package net.keeblekapa.eldritchrealms.fabric;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.fabric.world.portal.EldritchRealmsPortalsImpl;

public class EldritchRealmsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        EldritchRealms.init();
        StrippableBlockRegistry.register(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get(), EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get());
        StrippableBlockRegistry.register(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get(), EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get());
        StrippableBlockRegistry.register(EldritchRealmsBlocks.PHONTUM_LOG.get(), EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get());
        StrippableBlockRegistry.register(EldritchRealmsBlocks.PHONTUM_WOOD.get(), EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get());
        StrippableBlockRegistry.register(EldritchRealmsBlocks.ELDEM_LOG.get(), EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get());
        StrippableBlockRegistry.register(EldritchRealmsBlocks.ELDEM_WOOD.get(), EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get());
        EldritchRealmsPortalsImpl.registerPortals();
    }
}
