package net.keeblekapa.eldritchrealms.world;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.world.tree.UmbramOakTrunkPlacer;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.RandomSpreadFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.BendingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;
import java.util.OptionalInt;


public class EldritchRealmsConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> DREADQUARTZ_ORE_KEY = registryKey("dreadquartz_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NEBULATIC_LAPIS_ORE_KEY = registryKey("nebulatic_lapis_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HALLOW_GOLD_ORE_KEY = registryKey("hallow_gold_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ECLIPSIUM_ORE_KEY = registryKey("eclipsium_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHADOWSTEEL_ORE_KEY = registryKey("shadowsteel_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ENIGMATIC_IRON_ORE_KEY = registryKey("enigmatic_iron_ore");


    public static final ResourceKey<ConfiguredFeature<?, ?>> PHONTUM_KEY = registryKey("phontum");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ELDEM_KEY = registryKey("eldem");
    public static final ResourceKey<ConfiguredFeature<?, ?>> UMBRAM_OAK_KEY = registryKey("umbram_oak");


    public static final ResourceKey<ConfiguredFeature<?, ?>> SABLEBELL_KEY = registryKey("sablebell");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PHONTUM_PETALS_KEY = registryKey("phontum_petals");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MYTHRAL_GRASS_KEY = registryKey("mythral_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VIRELUME_GRASS_KEY = registryKey("virelume_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> NOCTURB_GRASS_KEY = registryKey("nocturb_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_MYTHRAL_GRASS_KEY = registryKey("tall_mythral_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_VIRELUME_GRASS_KEY = registryKey("tall_virelume_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TALL_NOCTURB_GRASS_KEY = registryKey("tall_nocturb_grass");

    public static final ResourceKey<ConfiguredFeature<?, ?>> PHONTUM_LAKE_KEY = registryKey("phontum_lake");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ELDEM_LAKE_KEY = registryKey("eldem_lake");


    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {

        var placedFeatureRegistry = context.lookup(Registries.PLACED_FEATURE);

        RuleTest stoneReplaceable = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceable = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherReplaceable = new TagMatchTest(BlockTags.BASE_STONE_NETHER);
        RuleTest endReplaceable = new BlockMatchTest(Blocks.END_STONE);
        RuleTest veilstoneReplaceable = new BlockMatchTest(EldritchRealmsBlocks.VEILSTONE.get());
        RuleTest shadowslateReplaceable = new BlockMatchTest(EldritchRealmsBlocks.SHADOWSLATE.get());


        List<OreConfiguration.TargetBlockState> eldritchRealmDreadquartzOres =
                List.of(OreConfiguration.target(veilstoneReplaceable, EldritchRealmsBlocks.VEILSTONE_DREADQUARTZ_ORE.get().defaultBlockState()),
                        OreConfiguration.target(shadowslateReplaceable, EldritchRealmsBlocks.SHADOWSLATE_DREADQUARTZ_ORE.get().defaultBlockState()));

        List<OreConfiguration.TargetBlockState> eldritchRealmNebulaticLapisOres =
                List.of(OreConfiguration.target(veilstoneReplaceable, EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get().defaultBlockState()),
                        OreConfiguration.target(shadowslateReplaceable, EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get().defaultBlockState()));

        List<OreConfiguration.TargetBlockState> eldritchRealmHallowGoldOres =
                List.of(OreConfiguration.target(veilstoneReplaceable, EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get().defaultBlockState()),
                        OreConfiguration.target(shadowslateReplaceable, EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get().defaultBlockState()));

        List<OreConfiguration.TargetBlockState> eldritchRealmEclipsiumOres =
                List.of(OreConfiguration.target(veilstoneReplaceable, EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get().defaultBlockState()),
                        OreConfiguration.target(shadowslateReplaceable, EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get().defaultBlockState()));
        

        List<OreConfiguration.TargetBlockState> eldritchRealmShadowsteelOres =
                List.of(OreConfiguration.target(veilstoneReplaceable, EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get().defaultBlockState()),
                        OreConfiguration.target(shadowslateReplaceable, EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get().defaultBlockState()));


        List<OreConfiguration.TargetBlockState> eldritchRealmEnigmaticIronOres =
                List.of(OreConfiguration.target(veilstoneReplaceable, EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get().defaultBlockState()),
                        OreConfiguration.target(shadowslateReplaceable, EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get().defaultBlockState()));

        // Ore Feature //
        register(context, DREADQUARTZ_ORE_KEY, Feature.ORE, new OreConfiguration(eldritchRealmDreadquartzOres, randomint(8, 12)));
        register(context, NEBULATIC_LAPIS_ORE_KEY, Feature.ORE, new OreConfiguration(eldritchRealmNebulaticLapisOres, randomint(6, 9)));
        register(context, HALLOW_GOLD_ORE_KEY, Feature.ORE, new OreConfiguration(eldritchRealmHallowGoldOres, randomint(5, 8)));
//        register(context, SOULSPARK_ORE_KEY, Feature.ORE, new OreFeatureConfig(eldritchRealmSoulsparkOres, randomint(4, 6)));
        register(context, ECLIPSIUM_ORE_KEY, Feature.ORE, new OreConfiguration(eldritchRealmEclipsiumOres, randomint(3, 5)));
//        register(context, MYSTIC_CRYSTAL_ORE_KEY, Feature.ORE, new OreFeatureConfig(eldritchRealmMysticCrystalOres, randomint(3, 5)));
//        register(context, DREADIUM_ORE_KEY, Feature.ORE, new OreFeatureConfig(eldritchRealmDreadiumOres, randomint(3, 5)));
        register(context, ENIGMATIC_IRON_ORE_KEY, Feature.ORE, new OreConfiguration(eldritchRealmEnigmaticIronOres, randomint(4, 6)));
//        register(context, ECLIPSIUM_ORE_KEY, Feature.ORE, new OreFeatureConfig(eldritchRealmEclipsiumOres, randomint(3, 5)));

        register(context, SHADOWSTEEL_ORE_KEY, Feature.ORE, new OreConfiguration(eldritchRealmShadowsteelOres, randomint(3, 5)));
//        register(context, VOIDSTONE_ORE_KEY, Feature.ORE, new OreFeatureConfig(eldritchRealmVoidstoneOres, randomint(2, 4)));
//        register(context, PHANTOMITE_ORE_KEY, Feature.ORE, new OreFeatureConfig(eldritchRealmPhantomiteOres, randomint(2, 4)));
//        register(context, ETHEREALITE_ORE_KEY, Feature.ORE, new OreFeatureConfig(eldritchRealmEtherealiteOres, randomint(2, 3)));
//        register(context, ELDRITCH_ESSENCE_ORE_KEY, Feature.ORE, new OreFeatureConfig(eldritchRealmEldritchEssenceOres, randomint(1, 3)));


        register(context, UMBRAM_OAK_KEY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get()),
                        new UmbramOakTrunkPlacer(7, 4, 0),
                        BlockStateProvider.simple(EldritchRealmsBlocks.UMBRAM_OAK_LEAVES.get()),
                        new BlobFoliagePlacer(
                                ConstantInt.of(2),
                                ConstantInt.of(0),
                                3),
                        new TwoLayersFeatureSize(1, 1, 2, OptionalInt.of(5)))
                        .dirt(BlockStateProvider.simple(EldritchRealmsBlocks.MARRED_SOIL.get()))
                        .build());

        register(context, PHONTUM_KEY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(EldritchRealmsBlocks.PHONTUM_LOG.get()),
                        new BendingTrunkPlacer(4, 2, 0, 3, UniformInt.of(1, 2)),
                        new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                                .add(EldritchRealmsBlocks.PHONTUM_LEAVES.get().defaultBlockState(), 3)
                                .add(EldritchRealmsBlocks.FLOWERING_PHONTUM_LEAVES.get().defaultBlockState(), 1)),
                        new RandomSpreadFoliagePlacer(
                                ConstantInt.of(3),
                                ConstantInt.of(0),
                                ConstantInt.of(2),
                                50),
                        new TwoLayersFeatureSize(1, 0, 1))
                        .dirt(BlockStateProvider.simple(EldritchRealmsBlocks.MARRED_SOIL.get()))
                        .forceDirt()
                        .build());

        register(context, ELDEM_KEY, Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(EldritchRealmsBlocks.ELDEM_LOG.get()),
                        new StraightTrunkPlacer(5, 6, 0),
                        BlockStateProvider.simple(EldritchRealmsBlocks.ELDEM_LEAVES.get()),
                        new SpruceFoliagePlacer(
                                ConstantInt.of(3),
                                ConstantInt.of(0),
                                ConstantInt.of(4)),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)))
                        .dirt(BlockStateProvider.simple(EldritchRealmsBlocks.MARRED_SOIL.get()))
                        .build());

        register(context, SABLEBELL_KEY, Feature.FLOWER,
                new RandomPatchConfiguration(
                        16, 3, 3,
                        PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(BlockStateProvider.simple(EldritchRealmsBlocks.SABLEBELL.get().defaultBlockState()))
                        )
                )
        );

        register(context, PHONTUM_PETALS_KEY, Feature.FLOWER,
                new RandomPatchConfiguration(
                        16, 5, 2,
                        PlacementUtils.filtered(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(BlockStateProvider.simple(EldritchRealmsBlocks.PHONTUM_PETALS.get().defaultBlockState())),
                                BlockPredicate.matchesBlocks(new Vec3i(0, -1, 0), EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get())
                        )
                )
        );


        register(context, MYTHRAL_GRASS_KEY, Feature.FLOWER,
               new RandomPatchConfiguration(
                       32, 3, 3,
                       PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                               new SimpleBlockConfiguration(BlockStateProvider.simple(EldritchRealmsBlocks.MYTHRAL_GRASS.get().defaultBlockState()))
                       )
               )
        );

        register(context, VIRELUME_GRASS_KEY, Feature.FLOWER,
               new RandomPatchConfiguration(
                       32, 3, 3,
                       PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                               new SimpleBlockConfiguration(BlockStateProvider.simple(EldritchRealmsBlocks.VIRELUME_GRASS.get().defaultBlockState()))
                       )
               )
        );

        register(context, NOCTURB_GRASS_KEY, Feature.FLOWER,
               new RandomPatchConfiguration(
                       32, 3, 3,
                       PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                               new SimpleBlockConfiguration(BlockStateProvider.simple(EldritchRealmsBlocks.NOCTURB_GRASS.get().defaultBlockState()))
                       )
               )
        );

        register(context, TALL_MYTHRAL_GRASS_KEY, Feature.FLOWER,
               new RandomPatchConfiguration(
                       16, 3, 3,
                       PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                               new SimpleBlockConfiguration(BlockStateProvider.simple(EldritchRealmsBlocks.TALL_MYTHRAL_GRASS.get().defaultBlockState()))
                       )
               )
        );

        register(context, TALL_VIRELUME_GRASS_KEY, Feature.FLOWER,
               new RandomPatchConfiguration(
                       16, 3, 3,
                       PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                               new SimpleBlockConfiguration(BlockStateProvider.simple(EldritchRealmsBlocks.TALL_VIRELUME_GRASS.get().defaultBlockState()))
                       )
               )
        );

        register(context, TALL_NOCTURB_GRASS_KEY, Feature.FLOWER,
               new RandomPatchConfiguration(
                       16, 3, 3,
                       PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK,
                               new SimpleBlockConfiguration(BlockStateProvider.simple(EldritchRealmsBlocks.TALL_NOCTURB_GRASS.get().defaultBlockState()))
                       )
               )
        );


        FeatureUtils.register(context, PHONTUM_LAKE_KEY, Feature.LAKE,
                new LakeFeature.Configuration(
                        BlockStateProvider.simple(EldritchRealmsBlocks.EERIE_WATER.get()),
                        BlockStateProvider.simple(EldritchRealmsBlocks.ASTRAL_SAND.get())
                ));
        FeatureUtils.register(context, ELDEM_LAKE_KEY, Feature.LAKE,
                new LakeFeature.Configuration(
                        BlockStateProvider.simple(EldritchRealmsBlocks.EERIE_WATER.get()),
                        BlockStateProvider.simple(EldritchRealmsBlocks.EERIE_GRAVEL.get())
                ));


    }

    private static int randomint(int i, int i1) {
        return i + (int) (Math.random() * (i1 - i));
    }


    public static ResourceKey<ConfiguredFeature<?, ?>> registryKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(EldritchRealms.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstapContext<ConfiguredFeature<?, ?>> context,
                                                                                   ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
