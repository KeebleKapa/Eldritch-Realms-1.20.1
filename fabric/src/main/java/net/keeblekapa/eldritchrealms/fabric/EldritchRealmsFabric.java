package net.keeblekapa.eldritchrealms.fabric;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.fabricmc.api.ModInitializer;

public class EldritchRealmsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        EldritchRealms.init();
    }
}
