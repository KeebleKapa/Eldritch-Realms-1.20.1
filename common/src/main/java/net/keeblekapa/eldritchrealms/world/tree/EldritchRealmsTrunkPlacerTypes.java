package net.keeblekapa.eldritchrealms.world.tree;

import dev.architectury.registry.registries.RegistrySupplier;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.registry.EldritchRealmsRegistries;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

public class EldritchRealmsTrunkPlacerTypes {

    public static final RegistrySupplier<TrunkPlacerType<UmbramOakTrunkPlacer>>
            UMBRAM_OAK_TRUNK_PLACER =
            EldritchRealmsRegistries.TRUNK_PLACERS.register(
                    "umbram_oak_trunk_placer",
                    () -> new TrunkPlacerType<>(
                            UmbramOakTrunkPlacer.CODEC
                    )
            );

    public static void register() {
        EldritchRealms.LOGGER.info(
                "Registering Trunk Placer Types for " + EldritchRealms.MOD_ID
        );
    }
}