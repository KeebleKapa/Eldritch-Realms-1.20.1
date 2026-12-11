package net.keeblekapa.eldritchrealms;

import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsFluids;
import net.keeblekapa.eldritchrealms.block.entity.EldritchrealmsBlockEntities;
import net.keeblekapa.eldritchrealms.entity.EldritchRealmsEntities;
import net.keeblekapa.eldritchrealms.item.EldritchRealmsItems;
import net.keeblekapa.eldritchrealms.item.EldritchRealmsItemGroups;
import net.keeblekapa.eldritchrealms.registry.EldritchRealmsRegistries;
import net.keeblekapa.eldritchrealms.sound.EldritchRealmsSounds;
import net.keeblekapa.eldritchrealms.world.tree.EldritchRealmsTrunkPlacerTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EldritchRealms {
    public static final String MOD_ID = "eldritchrealms";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("Initializing Eldritch Realms");
        EldritchRealmsSounds.registerSounds();
        EldritchRealmsFluids.registerFluids();
        EldritchRealmsBlocks.registerBlocks();
        EldritchRealmsEntities.registerEntities();
        EldritchRealmsItems.registerItems();
        EldritchrealmsBlockEntities.registerBlockEntities();
        EldritchRealmsTrunkPlacerTypes.register();
        EldritchRealmsItemGroups.registerItemGroups();
        EldritchRealmsRegistries.register();
        EldritchRealmsEntities.registerAttributes();
    }
}
