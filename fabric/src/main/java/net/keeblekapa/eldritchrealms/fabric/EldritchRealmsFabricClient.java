package net.keeblekapa.eldritchrealms.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.keeblekapa.eldritchrealms.EldritchRealmsClient;

public class EldritchRealmsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EldritchRealmsClient.registerEntities();
        EldritchRealmsClient.registerRenderLayers();
    }
}
