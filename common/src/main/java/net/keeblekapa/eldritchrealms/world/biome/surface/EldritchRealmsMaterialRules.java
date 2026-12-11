package net.keeblekapa.eldritchrealms.world.biome.surface;

import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.world.biome.EldritchRealmsBiomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;

public class EldritchRealmsMaterialRules {

    private static final SurfaceRules.RuleSource STONE =
            makeStateRule(EldritchRealmsBlocks.VEILSTONE.get());

    private static final SurfaceRules.RuleSource DEEPSLATE =
            makeStateRule(EldritchRealmsBlocks.SHADOWSLATE.get());


    // Grass

    private static final SurfaceRules.RuleSource M_GRASS_BLOCK =
            makeStateRule(EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get());

    private static final SurfaceRules.RuleSource N_GRASS_BLOCK =
            makeStateRule(EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get());

    private static final SurfaceRules.RuleSource V_GRASS_BLOCK =
            makeStateRule(EldritchRealmsBlocks.VIRELUME_GRASS_BLOCK.get());


    // Ground

    private static final SurfaceRules.RuleSource MARRED_SOIL =
            makeStateRule(EldritchRealmsBlocks.MARRED_SOIL.get());

    private static final SurfaceRules.RuleSource ASTRAL_SAND =
            makeStateRule(EldritchRealmsBlocks.ASTRAL_SAND.get());

    private static final SurfaceRules.RuleSource ASTRAL_SANDSTONE =
            makeStateRule(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get());

    private static final SurfaceRules.RuleSource EERIE_GRAVEL =
            makeStateRule(EldritchRealmsBlocks.EERIE_GRAVEL.get());


    public static SurfaceRules.RuleSource makeRules() {

        /*
         * Fluid level
         */
        SurfaceRules.ConditionSource aboveWater =
                SurfaceRules.waterBlockCheck(-1, 0);


        /*
         * Material patch noises
         */
        SurfaceRules.ConditionSource gravelPatch =
                SurfaceRules.noiseCondition(
                        Noises.GRAVEL,
                        -0.05D,
                        0.05D
                );

        SurfaceRules.ConditionSource soilPatch =
                SurfaceRules.noiseCondition(
                        Noises.PATCH,
                        0.35D
                );

        SurfaceRules.ConditionSource sandPatch =
                SurfaceRules.noiseCondition(
                        Noises.PATCH,
                        0.10D
                );


        /*
         * Shadowslate transition:
         *
         * Y <= 0   = Shadowslate
         * Y 0-8    = blended
         * Y >= 8   = Veilstone
         */
        SurfaceRules.ConditionSource shadowslateDepth =
                SurfaceRules.verticalGradient(
                        "eldritchrealms:shadowslate",
                        VerticalAnchor.absolute(0),
                        VerticalAnchor.absolute(8)
                );


        /*
         * =========================================
         * Ocean
         * =========================================
         */

        SurfaceRules.RuleSource eerieOceanFloor =
                SurfaceRules.sequence(

                        SurfaceRules.ifTrue(
                                gravelPatch,
                                EERIE_GRAVEL
                        ),

                        SurfaceRules.ifTrue(
                                soilPatch,
                                MARRED_SOIL
                        ),

                        ASTRAL_SAND
                );


        /*
         * =========================================
         * River
         * =========================================
         */

        SurfaceRules.RuleSource eerieRiverFloor =
                SurfaceRules.sequence(

                        SurfaceRules.ifTrue(
                                gravelPatch,
                                EERIE_GRAVEL
                        ),

                        SurfaceRules.ifTrue(
                                sandPatch,
                                ASTRAL_SAND
                        ),

                        MARRED_SOIL
                );


        /*
         * =========================================
         * Beach
         * =========================================
         */

        SurfaceRules.RuleSource beachTop =
                SurfaceRules.sequence(

                        SurfaceRules.ifTrue(
                                gravelPatch,
                                EERIE_GRAVEL
                        ),

                        SurfaceRules.ifTrue(
                                soilPatch,
                                MARRED_SOIL
                        ),

                        ASTRAL_SAND
                );


        /*
         * =========================================
         * Land top blocks
         * =========================================
         */

        SurfaceRules.RuleSource mythralGrassSurface =
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(
                                aboveWater,
                                M_GRASS_BLOCK
                        ),
                        MARRED_SOIL
                );

        SurfaceRules.RuleSource virelumeGrassSurface =
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(
                                aboveWater,
                                V_GRASS_BLOCK
                        ),
                        MARRED_SOIL
                );

        SurfaceRules.RuleSource nocturbGrassSurface =
                SurfaceRules.sequence(
                        SurfaceRules.ifTrue(
                                aboveWater,
                                N_GRASS_BLOCK
                        ),
                        MARRED_SOIL
                );


        /*
         * =========================================
         * Actual WORLD SURFACE rules
         *
         * MaterialRules.surface() prevents these
         * from being applied to deep noise caves.
         * =========================================
         */

        SurfaceRules.RuleSource worldSurface =
                SurfaceRules.sequence(

                        /*
                         * Eerie Beach
                         */

                        SurfaceRules.ifTrue(
                                SurfaceRules.isBiome(
                                        EldritchRealmsBiomes.EERIE_BEACH
                                ),
                                SurfaceRules.sequence(

                                        // Visible top
                                        SurfaceRules.ifTrue(
                                                SurfaceRules.ON_FLOOR,
                                                beachTop
                                        ),

                                        // Sand underneath top layer
                                        SurfaceRules.ifTrue(
                                                SurfaceRules.UNDER_FLOOR,
                                                ASTRAL_SAND
                                        ),

                                        // Sandstone below sand
                                        SurfaceRules.ifTrue(
                                                SurfaceRules.DEEP_UNDER_FLOOR,
                                                ASTRAL_SANDSTONE
                                        )
                                )
                        ),


                        /*
                         * Eerie Ocean
                         */

                        SurfaceRules.ifTrue(
                                SurfaceRules.isBiome(
                                        EldritchRealmsBiomes.EERIE_OCEAN
                                ),
                                SurfaceRules.ifTrue(
                                        SurfaceRules.UNDER_FLOOR,
                                        eerieOceanFloor
                                )
                        ),


                        /*
                         * Eerie River
                         */

                        SurfaceRules.ifTrue(
                                SurfaceRules.isBiome(
                                        EldritchRealmsBiomes.EERIE_RIVER
                                ),
                                SurfaceRules.ifTrue(
                                        SurfaceRules.UNDER_FLOOR,
                                        eerieRiverFloor
                                )
                        ),


                        /*
                         * Umbram Oak Forest
                         */

                        SurfaceRules.ifTrue(
                                SurfaceRules.isBiome(
                                        EldritchRealmsBiomes.UMBRAM_OAK_FOREST
                                ),
                                SurfaceRules.sequence(

                                        SurfaceRules.ifTrue(
                                                SurfaceRules.ON_FLOOR,
                                                virelumeGrassSurface
                                        ),

                                        SurfaceRules.ifTrue(
                                                SurfaceRules.UNDER_FLOOR,
                                                MARRED_SOIL
                                        )
                                )
                        ),


                        /*
                         * Phontum Plains
                         */

                        SurfaceRules.ifTrue(
                                SurfaceRules.isBiome(
                                        EldritchRealmsBiomes.PHONTUM_PLAINS
                                ),
                                SurfaceRules.sequence(

                                        SurfaceRules.ifTrue(
                                                SurfaceRules.ON_FLOOR,
                                                nocturbGrassSurface
                                        ),

                                        SurfaceRules.ifTrue(
                                                SurfaceRules.UNDER_FLOOR,
                                                MARRED_SOIL
                                        )
                                )
                        ),


                        /*
                         * Eldem Woods
                         */

                        SurfaceRules.ifTrue(
                                SurfaceRules.isBiome(
                                        EldritchRealmsBiomes.ELDEM_WOODS
                                ),
                                SurfaceRules.sequence(

                                        SurfaceRules.ifTrue(
                                                SurfaceRules.ON_FLOOR,
                                                mythralGrassSurface
                                        ),

                                        SurfaceRules.ifTrue(
                                                SurfaceRules.UNDER_FLOOR,
                                                MARRED_SOIL
                                        )
                                )
                        )
                );


        /*
         * =========================================
         * Cave material
         * =========================================
         *
         * These rules are AFTER the real surface.
         * Therefore grass/beach/etc gets first
         * priority on the actual terrain surface.
         *
         * Deep caves:
         * Shadowslate
         *
         * Higher caves:
         * Veilstone
         */

        SurfaceRules.RuleSource caveStone =
                SurfaceRules.sequence(

                        SurfaceRules.ifTrue(
                                shadowslateDepth,
                                DEEPSLATE
                        ),

                        STONE
                );


        return SurfaceRules.sequence(

                /*
                 * Only apply grass, beaches,
                 * ocean floor, etc. to the actual
                 * preliminary world surface.
                 */
                SurfaceRules.ifTrue(
                        SurfaceRules.abovePreliminarySurface(),
                        worldSurface
                ),


                /*
                 * Cave floors
                 */
                SurfaceRules.ifTrue(
                        SurfaceRules.ON_FLOOR,
                        caveStone
                ),


                /*
                 * Cave ceilings
                 */
                SurfaceRules.ifTrue(
                        SurfaceRules.ON_CEILING,
                        caveStone
                )
        );
    }


    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}