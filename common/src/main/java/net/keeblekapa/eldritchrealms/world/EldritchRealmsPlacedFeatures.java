package net.keeblekapa.eldritchrealms.world;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

import java.util.List;

public class EldritchRealmsPlacedFeatures {

    public static final ResourceKey<PlacedFeature> UMBRAM_OAK_PLACED_KEY = registryKey("umbram_oak_placed");
    public static final ResourceKey<PlacedFeature> PHONTUM_PLACED_KEY = registryKey("phontum_placed");
    public static final ResourceKey<PlacedFeature> ELDEM_PLACED_KEY = registryKey("eldem_placed");

    public static final ResourceKey<PlacedFeature> SABLEBELL_PLACED_KEY = registryKey("sablebell_placed");
    public static final ResourceKey<PlacedFeature> PHONTUM_PETALS_PLACED_KEY = registryKey("phontum_petals_placed");

    public static final ResourceKey<PlacedFeature> MYTHRAL_GRASS_PLACED_KEY = registryKey("mythral_grass_placed");
    public static final ResourceKey<PlacedFeature> VIRELUME_GRASS_PLACED_KEY = registryKey("virelume_grass_placed");
    public static final ResourceKey<PlacedFeature> NOCTURB_GRASS_PLACED_KEY = registryKey("nocturb_grass_placed");
    public static final ResourceKey<PlacedFeature> TALL_MYTHRAL_GRASS_PLACED_KEY = registryKey("tall_mythral_grass_placed");
    public static final ResourceKey<PlacedFeature> TALL_VIRELUME_GRASS_PLACED_KEY = registryKey("tall_virelume_grass_placed");
    public static final ResourceKey<PlacedFeature> TALL_NOCTURB_GRASS_PLACED_KEY = registryKey("tall_nocturb_grass_placed");


    public static final ResourceKey<PlacedFeature> DREADQUARTZ_ORE_PLACED_KEY = registryKey("dreadquartz_ore_placed");
    public static final ResourceKey<PlacedFeature> SHADOWSTEEL_ORE_PLACED_KEY = registryKey("shadowsteel_ore_placed");
    public static final ResourceKey<PlacedFeature> ENIGMATIC_IRON_ORE_PLACED_KEY = registryKey("enigmatic_iron_ore_placed");
    public static final ResourceKey<PlacedFeature> NEBULATIC_LAPIS_ORE_PLACED_KEY = registryKey("nebulatic_lapis_ore_placed");
    public static final ResourceKey<PlacedFeature> ECLIPSIUM_ORE_PLACED_KEY = registryKey("eclipsium_ore_placed");
    public static final ResourceKey<PlacedFeature> HALLOW_GOLD_ORE_PLACED_KEY = registryKey("hallow_gold_ore_placed");

    public static final ResourceKey<PlacedFeature> PHONTUM_LAKE_PLACED_KEY = registryKey("phontum_lake_placed");
    public static final ResourceKey<PlacedFeature> ELDEM_LAKE_PLACED_KEY = registryKey("eldem_lake_placed");

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        var configuredFeatureRegistryEntryLookup = context.lookup(Registries.CONFIGURED_FEATURE);


        // Eerie Water Lakes
        PlacementUtils.register(
                context,
                PHONTUM_LAKE_PLACED_KEY,

                configuredFeatureRegistryEntryLookup.getOrThrow(
                        EldritchRealmsConfiguredFeatures.PHONTUM_LAKE_KEY
                ),

                RarityFilter.onAverageOnceEvery(50),

                InSquarePlacement.spread(),

                PlacementUtils.HEIGHTMAP_WORLD_SURFACE,

                BiomeFilter.biome()
        );
        PlacementUtils.register(
                context,
                ELDEM_LAKE_PLACED_KEY,

                configuredFeatureRegistryEntryLookup.getOrThrow(
                        EldritchRealmsConfiguredFeatures.ELDEM_LAKE_KEY
                ),

                RarityFilter.onAverageOnceEvery(50),

                InSquarePlacement.spread(),

                PlacementUtils.HEIGHTMAP_WORLD_SURFACE,

                BiomeFilter.biome()
        );


        // Trees
        register(context, UMBRAM_OAK_PLACED_KEY,
                configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.UMBRAM_OAK_KEY),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(8, 0.1f, 1),
                        EldritchRealmsBlocks.UMBRAM_OAK_SAPLING.get()));

        register(context, PHONTUM_PLACED_KEY,
                configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.PHONTUM_KEY),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(1, 0.1f, 1),
                        EldritchRealmsBlocks.PHONTUM_SAPLING.get()));

        register(context, ELDEM_PLACED_KEY,
                configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.ELDEM_KEY),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(6, 0.1f, 1),
                        EldritchRealmsBlocks.ELDEM_SAPLING.get()));

        // Sablebell
        register(context, SABLEBELL_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.SABLEBELL_KEY),
                List.of(
                        RarityFilter.onAverageOnceEvery(16),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));

        register(context, PHONTUM_PETALS_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.PHONTUM_PETALS_KEY),
                List.of(
                        CountPlacement.of(4),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));


        // Grasses
        register(context, MYTHRAL_GRASS_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.MYTHRAL_GRASS_KEY),
                List.of(
                        CountPlacement.of(8),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));

        register(context, VIRELUME_GRASS_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.VIRELUME_GRASS_KEY),
                List.of(
                        CountPlacement.of(8),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));

        register(context, NOCTURB_GRASS_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.NOCTURB_GRASS_KEY),
                List.of(
                        CountPlacement.of(8),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));


        register(context, TALL_MYTHRAL_GRASS_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.TALL_MYTHRAL_GRASS_KEY),
                List.of(
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));

        register(context, TALL_VIRELUME_GRASS_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.TALL_VIRELUME_GRASS_KEY),
                List.of(
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));

        register(context, TALL_NOCTURB_GRASS_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.TALL_NOCTURB_GRASS_KEY),
                List.of(
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP,
                        BiomeFilter.biome()
                ));


        // Ores
        register(context, DREADQUARTZ_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.DREADQUARTZ_ORE_KEY),
                EldritchRealmsOrePlacement.modifiersWithCount(32,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-32), VerticalAnchor.absolute(128))));

        register(context, NEBULATIC_LAPIS_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.NEBULATIC_LAPIS_ORE_KEY),
                EldritchRealmsOrePlacement.modifiersWithCount(32,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(128))));

        register(context, HALLOW_GOLD_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.HALLOW_GOLD_ORE_KEY),
                EldritchRealmsOrePlacement.modifiersWithCount(5,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(128))));

        register(context, ECLIPSIUM_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.ECLIPSIUM_ORE_KEY),
                EldritchRealmsOrePlacement.modifiersWithCount(16,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(128))));

        register(context, SHADOWSTEEL_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.SHADOWSTEEL_ORE_KEY),
                EldritchRealmsOrePlacement.modifiersWithCount(7,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(128))));

        register(context, ENIGMATIC_IRON_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.ENIGMATIC_IRON_ORE_KEY),
                EldritchRealmsOrePlacement.modifiersWithCount(8,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-48), VerticalAnchor.absolute(48))));

//        register(context, VOIDSTONE_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.VOIDSTONE_ORE_KEY),
//                EldritchRealmsOrePlacement.modifiersWithCount(3,
//                        HeightRangePlacementModifier.uniform(YOffset.fixed(-64), YOffset.fixed(0))));
//
//        register(context, PHANTOMITE_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.PHANTOMITE_ORE_KEY),
//                EldritchRealmsOrePlacement.modifiersWithCount(2,
//                        HeightRangePlacementModifier.uniform(YOffset.fixed(-64), YOffset.fixed(-16))));
//
//        register(context, ETHEREALITE_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.ETHEREALITE_ORE_KEY),
//                EldritchRealmsOrePlacement.modifiersWithCount(1,
//                        HeightRangePlacementModifier.uniform(YOffset.fixed(-64), YOffset.fixed(-40))));
//
//        register(context, ELDRITCH_ESSENCE_ORE_PLACED_KEY, configuredFeatureRegistryEntryLookup.getOrThrow(EldritchRealmsConfiguredFeatures.ELDRITCH_ESSENCE_ORE_KEY),
//                EldritchRealmsOrePlacement.modifiersWithCount(1,
//                        HeightRangePlacementModifier.uniform(YOffset.fixed(-64), YOffset.fixed(32))));
    }

    public static ResourceKey<PlacedFeature> registryKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(EldritchRealms.MOD_ID, name));
    }

    public static void register(BootstapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
