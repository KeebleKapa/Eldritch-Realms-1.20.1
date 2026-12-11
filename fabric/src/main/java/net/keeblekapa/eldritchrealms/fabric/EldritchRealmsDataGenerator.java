package net.keeblekapa.eldritchrealms.fabric;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.keeblekapa.eldritchrealms.fabric.datagen.EldritchRealmsBlockTagProvider;
import net.keeblekapa.eldritchrealms.fabric.datagen.EldritchRealmsFluidTagProvider;
import net.keeblekapa.eldritchrealms.fabric.datagen.EldritchRealmsItemTagProvider;
import net.keeblekapa.eldritchrealms.fabric.datagen.EldritchRealmsLootTableProvider;
import net.keeblekapa.eldritchrealms.fabric.datagen.EldritchRealmsModelProvider;
import net.keeblekapa.eldritchrealms.fabric.datagen.EldritchRealmsRecipeProvider;
import net.keeblekapa.eldritchrealms.fabric.datagen.EldritchRealmsWorldGenerator;
import net.keeblekapa.eldritchrealms.world.EldritchRealmsConfiguredFeatures;
import net.keeblekapa.eldritchrealms.world.EldritchRealmsPlacedFeatures;
import net.keeblekapa.eldritchrealms.world.biome.EldritchRealmsBiomes;
import net.keeblekapa.eldritchrealms.world.dimension.EldritchRealmsDimensions;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class EldritchRealmsDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(EldritchRealmsBlockTagProvider::new);
        pack.addProvider(EldritchRealmsItemTagProvider::new);
        pack.addProvider(EldritchRealmsLootTableProvider::new);
        pack.addProvider(EldritchRealmsModelProvider::new);
        pack.addProvider(EldritchRealmsRecipeProvider::new);
        pack.addProvider(EldritchRealmsWorldGenerator::new);
        pack.addProvider(EldritchRealmsFluidTagProvider::new);

    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.CONFIGURED_FEATURE, EldritchRealmsConfiguredFeatures::bootstrap);
        registryBuilder.add(Registries.PLACED_FEATURE, EldritchRealmsPlacedFeatures::bootstrap);
        registryBuilder.add(Registries.BIOME, EldritchRealmsBiomes::bootstrap);
        registryBuilder.add(Registries.DIMENSION_TYPE, EldritchRealmsDimensions::bootstrapType);
    }
}
