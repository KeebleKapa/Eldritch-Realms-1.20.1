package net.keeblekapa.eldritchrealms.world.dimension;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;

import java.util.OptionalLong;

public class EldritchRealmsDimensions {

    public static final ResourceKey<LevelStem> ELDRITCHDIM_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            new ResourceLocation(EldritchRealms.MOD_ID, "eldritchdim"));
    public static final ResourceKey<Level> ELDRITCHDIM_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            new ResourceLocation(EldritchRealms.MOD_ID, "eldritchdim"));
    public static final ResourceKey<DimensionType> ELDRITCH_DIM_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,
            new ResourceLocation(EldritchRealms.MOD_ID, "eldritchdim_type"));

    public static void bootstrapType(BootstapContext<DimensionType> context) {
        context.register(ELDRITCH_DIM_TYPE, new DimensionType(
                OptionalLong.of(0),
                false,
                true,
                false,
                false,
                0.0625,
                false,
                false,
                -64,
                320,
                320,
                BlockTags.INFINIBURN_OVERWORLD,
                new ResourceLocation(EldritchRealms.MOD_ID, "the_eldritch_realm"),
                0.05f,
                new DimensionType.MonsterSettings(true, false, UniformInt.of(0, 15), 15)
        ));
    }



}
