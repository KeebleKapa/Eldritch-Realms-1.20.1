package net.keeblekapa.eldritchrealms.forge;

import dev.architectury.platform.forge.EventBuses;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.forge.world.portal.EldritchRealmsPortalsImpl;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EldritchRealms.MOD_ID)
public class EldritchRealmsForge {

    public EldritchRealmsForge() {

        var eventBus =
                FMLJavaModLoadingContext.get().getModEventBus();

        EventBuses.registerModEventBus(
                EldritchRealms.MOD_ID,
                eventBus
        );

        eventBus.addListener(this::commonSetup);

        EldritchRealms.init();
    }

    private void commonSetup(FMLCommonSetupEvent event) {

        event.enqueueWork(
                EldritchRealmsPortalsImpl::registerPortals
        );
    }
}