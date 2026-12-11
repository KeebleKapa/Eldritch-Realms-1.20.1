package net.keeblekapa.eldritchrealms.world.biome;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.sound.EldritchRealmsSounds;
import net.keeblekapa.eldritchrealms.world.EldritchRealmsPlacedFeatures;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.Musics;
import net.minecraft.world.level.biome.AmbientMoodSettings;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;

public class EldritchRealmsBiomes {

    public static final ResourceKey<Biome> UMBRAM_OAK_FOREST = ResourceKey.create(Registries.BIOME,
            new ResourceLocation(EldritchRealms.MOD_ID, "umbram_oak_forest"));
    public static final ResourceKey<Biome> PHONTUM_PLAINS = ResourceKey.create(Registries.BIOME,
            new ResourceLocation(EldritchRealms.MOD_ID, "phontum_plains"));
    public static final ResourceKey<Biome> ELDEM_WOODS = ResourceKey.create(Registries.BIOME,
            new ResourceLocation(EldritchRealms.MOD_ID, "eldem_woods"));
    public static final ResourceKey<Biome> EERIE_RIVER = ResourceKey.create(Registries.BIOME,
            new ResourceLocation(EldritchRealms.MOD_ID, "eerie_river"));
    public static final ResourceKey<Biome> EERIE_OCEAN = ResourceKey.create(Registries.BIOME,
            new ResourceLocation(EldritchRealms.MOD_ID, "eerie_ocean"));
    public static final ResourceKey<Biome> EERIE_BEACH = ResourceKey.create(Registries.BIOME,
            new ResourceLocation(EldritchRealms.MOD_ID, "eerie_beach"));

    public static void bootstrap(BootstapContext<Biome> context) {
        context.register(UMBRAM_OAK_FOREST, umbramOakForest(context));
        context.register(PHONTUM_PLAINS, phontumPlains(context));
        context.register(ELDEM_WOODS, eldemWoods(context));
        context.register(EERIE_RIVER, eerieRiver(context));
        context.register(EERIE_OCEAN, eerieOcean(context));
        context.register(EERIE_BEACH, eerieBeach(context));
    }


    public static void globalOverworldGeneration(BiomeGenerationSettings.Builder builder) {
        addLandCarvers(builder);
        BiomeDefaultFeatures.addDefaultCrystalFormations(builder);
        BiomeDefaultFeatures.addDefaultMonsterRoom(builder);
        BiomeDefaultFeatures.addDefaultUndergroundVariety(builder);
        BiomeDefaultFeatures.addDefaultSprings(builder);
        BiomeDefaultFeatures.addSurfaceFreezing(builder);
    }

    public static Biome umbramOakForest(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        /**spawnBuilder.spawn(SpawnGroup.CREATURE, new SpawnSettings.SpawnEntry(EntityType.BAT, 4, 4, 4));
         **/

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER));

        addLandCarvers(biomeBuilder);
        addEldritchRealmsMineables(biomeBuilder);
        addUmbramOakForestVegetation(biomeBuilder);




        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0f)
                .temperature(0.4f)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .skyColor(0x2d3f39)
                        .fogColor(0x588476)
                        .waterColor(0x3b826a)
                        .waterFogColor(0x568778)
                        .grassColorOverride(0x1f6552)
                        .foliageColorOverride(0x1a5645)
                        .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                        .backgroundMusic(Musics.createGameMusic(Holder.direct(EldritchRealmsSounds.ELDRITCH_REALMS_DIMENSION_AMBIENCE))).build())
                .build();
    }

    public static Biome phontumPlains(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        /**spawnBuilder.spawn(SpawnGroup.CREATURE, new SpawnSettings.SpawnEntry(EntityType.BAT, 4, 4, 4));
         **/

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER));

        addLandCarvers(biomeBuilder);
        addPhontumLakes(biomeBuilder);
        addEldritchRealmsMineables(biomeBuilder);
        addPhontumPlainsVegetation(biomeBuilder);



        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0f)
                .temperature(0.4f)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .skyColor(0x3d1635)
                        .fogColor(0x634e5f)
                        .waterColor(0x563a51)
                        .waterFogColor(0x543f50)
                        .grassColorOverride(0x702e64)
                        .foliageColorOverride(0x531b41)
                        .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                        .backgroundMusic(Musics.createGameMusic(Holder.direct(EldritchRealmsSounds.ELDRITCH_REALMS_DIMENSION_AMBIENCE))).build())
                .build();
    }

    public static Biome eldemWoods(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();
        /**spawnBuilder.spawn(SpawnGroup.CREATURE, new SpawnSettings.SpawnEntry(EntityType.BAT, 4, 4, 4));
         **/

        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER));

        addLandCarvers(biomeBuilder);
        addEldemLakes(biomeBuilder);
        addEldritchRealmsMineables(biomeBuilder);
        addEldemWoodsVegetation(biomeBuilder);


        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0f)
                .temperature(0.4f)
                .generationSettings(biomeBuilder.build())
                .mobSpawnSettings(spawnBuilder.build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .skyColor(0x182d3b)
                        .fogColor(0x556168)
                        .waterColor(0x335366)
                        .waterFogColor(0x324c5b)
                        .grassColorOverride(0x334556)
                        .foliageColorOverride(0x2d3d4c)
                        .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                        .backgroundMusic(Musics.createGameMusic(Holder.direct(EldritchRealmsSounds.ELDRITCH_REALMS_DIMENSION_AMBIENCE))).build())
                .build();
    }


    public static Biome eerieOcean(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();


        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER));

        addEldritchRealmsMineables(biomeBuilder);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0f)
                .temperature(0.4f)
                .generationSettings(new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER)).build())
                .mobSpawnSettings(new MobSpawnSettings.Builder().build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(0x59456E)
                        .waterFogColor(0x281E38)
                        .fogColor(0x50455E)
                        .skyColor(0x493F57)
                        .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                        .backgroundMusic(Musics.createGameMusic(Holder.direct(EldritchRealmsSounds.ELDRITCH_REALMS_DIMENSION_AMBIENCE))).build())
                .build();
    }

    public static Biome eerieRiver(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();


        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER));

        addEldritchRealmsMineables(biomeBuilder);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0f)
                .temperature(0.4f)
                .generationSettings(new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER)).build())
                .mobSpawnSettings(new MobSpawnSettings.Builder().build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(0x59456E)
                        .waterFogColor(0x281E38)
                        .fogColor(0x50455E)
                        .skyColor(0x493F57)
                        .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                        .backgroundMusic(Musics.createGameMusic(Holder.direct(EldritchRealmsSounds.ELDRITCH_REALMS_DIMENSION_AMBIENCE))).build())
                .build();
    }

    public static Biome eerieBeach(BootstapContext<Biome> context) {
        MobSpawnSettings.Builder spawnBuilder = new MobSpawnSettings.Builder();


        BiomeGenerationSettings.Builder biomeBuilder =
                new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER));

        addEldritchRealmsMineables(biomeBuilder);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false)
                .downfall(0f)
                .temperature(0.4f)
                .generationSettings(new BiomeGenerationSettings.Builder(context.lookup(Registries.PLACED_FEATURE),
                        context.lookup(Registries.CONFIGURED_CARVER)).build())
                .mobSpawnSettings(new MobSpawnSettings.Builder().build())
                .specialEffects((new BiomeSpecialEffects.Builder())
                        .waterColor(0x59456E)
                        .waterFogColor(0x281E38)
                        .fogColor(0x50455E)
                        .skyColor(0x493F57)
                        .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                        .backgroundMusic(Musics.createGameMusic(Holder.direct(EldritchRealmsSounds.ELDRITCH_REALMS_DIMENSION_AMBIENCE))).build())
                .build();
    }


    public static void addEldritchRealmsMineables(BiomeGenerationSettings.Builder builder) {
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, EldritchRealmsPlacedFeatures.DREADQUARTZ_ORE_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, EldritchRealmsPlacedFeatures.SHADOWSTEEL_ORE_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, EldritchRealmsPlacedFeatures.ENIGMATIC_IRON_ORE_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, EldritchRealmsPlacedFeatures.HALLOW_GOLD_ORE_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, EldritchRealmsPlacedFeatures.NEBULATIC_LAPIS_ORE_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, EldritchRealmsPlacedFeatures.ECLIPSIUM_ORE_PLACED_KEY);
    }

    public static void addLandCarvers(BiomeGenerationSettings.Builder builder) {
        builder.addCarver(GenerationStep.Carving.AIR, Carvers.CAVE);
        builder.addCarver(GenerationStep.Carving.AIR, Carvers.CANYON);
    }

    public static void addPhontumLakes(BiomeGenerationSettings.Builder builder) {
        builder.addFeature(GenerationStep.Decoration.LAKES, EldritchRealmsPlacedFeatures.PHONTUM_LAKE_PLACED_KEY);
    }

    public static void addEldemLakes(BiomeGenerationSettings.Builder builder) {
        builder.addFeature(GenerationStep.Decoration.LAKES, EldritchRealmsPlacedFeatures.ELDEM_LAKE_PLACED_KEY);
    }

    public static void addEldritchRealmsFlowersVegetation(BiomeGenerationSettings.Builder builder) {
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.SABLEBELL_PLACED_KEY);
    }

    public static void addUmbramOakForestVegetation(BiomeGenerationSettings.Builder builder) {
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.UMBRAM_OAK_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.VIRELUME_GRASS_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.TALL_VIRELUME_GRASS_PLACED_KEY);

    }

    public static void addPhontumPlainsVegetation(BiomeGenerationSettings.Builder builder) {
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.PHONTUM_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.PHONTUM_PETALS_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.NOCTURB_GRASS_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.TALL_NOCTURB_GRASS_PLACED_KEY);

    }

    public static void addEldemWoodsVegetation(BiomeGenerationSettings.Builder builder) {
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.ELDEM_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.SABLEBELL_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.MYTHRAL_GRASS_PLACED_KEY);
        builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, EldritchRealmsPlacedFeatures.TALL_MYTHRAL_GRASS_PLACED_KEY);
    }

}
