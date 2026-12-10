package net.keeblekapa.eldritchrealms.forge;

import dev.architectury.platform.forge.EventBuses;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EldritchRealms.MOD_ID)
public class EldritchRealmsForge {

    public EldritchRealmsForge() {

        EventBuses.registerModEventBus(
                EldritchRealms.MOD_ID,
                FMLJavaModLoadingContext.get().getModEventBus()
        );

        EldritchRealms.init();
    }
}