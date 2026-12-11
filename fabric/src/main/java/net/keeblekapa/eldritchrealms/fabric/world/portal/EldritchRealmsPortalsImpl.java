package net.keeblekapa.eldritchrealms.fabric.world.portal;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.item.EldritchRealmsItems;
import net.kyrptonaught.customportalapi.api.CustomPortalBuilder;
import net.minecraft.resources.ResourceLocation;

public final class EldritchRealmsPortalsImpl {

    public static void registerPortals() {

        CustomPortalBuilder.beginPortal()
                .frameBlock(EldritchRealmsBlocks.EBON_OBSIDIAN.get())
                .lightWithItem(EldritchRealmsItems.ECLIPSIUM.get())
                .onlyLightInOverworld()
                .destDimID(new ResourceLocation(
                        EldritchRealms.MOD_ID, "eldritchdim"))
                .tintColor(20, 40, 40)
                .registerPortal();

        EldritchRealms.LOGGER.info(
                "Registered Eldritch Realms portal"
        );
    }
}
