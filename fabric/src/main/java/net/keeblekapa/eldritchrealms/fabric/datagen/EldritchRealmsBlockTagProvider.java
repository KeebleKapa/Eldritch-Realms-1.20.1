package net.keeblekapa.eldritchrealms.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.util.EldritchRealmsTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import java.util.concurrent.CompletableFuture;

public class EldritchRealmsBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public EldritchRealmsBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {



        this.getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(EldritchRealmsBlocks.SHADOWSLATE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_SLAB.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_STAIRS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_WALL.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILES.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_WALL.get())

                .add(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get())
                .add(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get())
                .add(EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get())
                .add(EldritchRealmsBlocks.DREADQUARTZ_PILLAR.get())
                .add(EldritchRealmsBlocks.CHISELED_DREADQUARTZ.get())

                .add(EldritchRealmsBlocks.GLOOMARBLE.get())

                .add(EldritchRealmsBlocks.ENIGMA_BASALT.get())
                .add(EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_WALL.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICKS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.ECLIPSIUM_BLOCK.get())


        ;

        this.getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(EldritchRealmsBlocks.VEILSTONE_DREADQUARTZ_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_DREADQUARTZ_ORE.get())
                .add(EldritchRealmsBlocks.NEBULATIC_LAPIS_BLOCK.get())

                .add(EldritchRealmsBlocks.ENIGMATIC_IRON_BLOCK.get())
                .add(EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get())


        ;

        this.getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL)

                .add(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get())
                .add(EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get())
                .add(EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get())

        ;

        // Needs Netherite Tool
        this.getOrCreateTagBuilder(TagKey.create(Registries.BLOCK, new ResourceLocation("fabric", "needs_tool_level_4")))

                .add(EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get())
                .add(EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(EldritchRealmsBlocks.MARRED_SOIL.get())
                .add(EldritchRealmsBlocks.TILLED_MARRED_SOIL.get())
                .add(EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get())
                .add(EldritchRealmsBlocks.ASTRAL_SAND.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_HOE)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_LEAVES.get())
                .add(EldritchRealmsBlocks.PHONTUM_LEAVES.get())
                .add(EldritchRealmsBlocks.FLOWERING_PHONTUM_LEAVES.get())
                .add(EldritchRealmsBlocks.ELDEM_LEAVES.get())

        ;

        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE)

                .add(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get())
                .add(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get())
                .add(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_STAIRS.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_SLAB.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_FENCE.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_FENCE_GATE.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_DOOR.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_TRAPDOOR.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_PRESSURE_PLATE.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_BUTTON.get())

                .add(EldritchRealmsBlocks.PHONTUM_LOG.get())
                .add(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get())
                .add(EldritchRealmsBlocks.PHONTUM_WOOD.get())
                .add(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get())
                .add(EldritchRealmsBlocks.PHONTUM_PLANKS.get())
                .add(EldritchRealmsBlocks.PHONTUM_STAIRS.get())
                .add(EldritchRealmsBlocks.PHONTUM_SLAB.get())
                .add(EldritchRealmsBlocks.PHONTUM_FENCE.get())
                .add(EldritchRealmsBlocks.PHONTUM_FENCE_GATE.get())
                .add(EldritchRealmsBlocks.PHONTUM_DOOR.get())
                .add(EldritchRealmsBlocks.PHONTUM_TRAPDOOR.get())
                .add(EldritchRealmsBlocks.PHONTUM_PRESSURE_PLATE.get())
                .add(EldritchRealmsBlocks.PHONTUM_BUTTON.get())

                .add(EldritchRealmsBlocks.ELDEM_LOG.get())
                .add(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get())
                .add(EldritchRealmsBlocks.ELDEM_WOOD.get())
                .add(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get())
                .add(EldritchRealmsBlocks.ELDEM_PLANKS.get())
                .add(EldritchRealmsBlocks.ELDEM_STAIRS.get())
                .add(EldritchRealmsBlocks.ELDEM_SLAB.get())
                .add(EldritchRealmsBlocks.ELDEM_FENCE.get())
                .add(EldritchRealmsBlocks.ELDEM_FENCE_GATE.get())
                .add(EldritchRealmsBlocks.ELDEM_DOOR.get())
                .add(EldritchRealmsBlocks.ELDEM_TRAPDOOR.get())
                .add(EldritchRealmsBlocks.ELDEM_PRESSURE_PLATE.get())
                .add(EldritchRealmsBlocks.ELDEM_BUTTON.get())

        ;

        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)

                .add(EldritchRealmsBlocks.ECLIPSIUM_BLOCK.get())
                .add(EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get())

                .add(EldritchRealmsBlocks.ENIGMA_BASALT.get())
                .add(EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_WALL.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICKS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_WALL.get())

                .add(EldritchRealmsBlocks.NEBULATIC_LAPIS_BLOCK.get())
                .add(EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get())

                .add(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get())
                .add(EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get())

                .add(EldritchRealmsBlocks.ENIGMATIC_IRON_BLOCK.get())
                .add(EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get())

                .add(EldritchRealmsBlocks.HALLOW_GOLD_BLOCK.get())
                .add(EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get())


                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_SLAB.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_STAIRS.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get())
                .add(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get())
                .add(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get())
                .add(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get())
                .add(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_WALL.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_SLAB.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_STAIRS.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get())
                .add(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get())
                .add(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB.get())
                .add(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS.get())
                .add(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_WALL.get())

                .add(EldritchRealmsBlocks.VEILSTONE.get())
                .add(EldritchRealmsBlocks.VEILSTONE_SLAB.get())
                .add(EldritchRealmsBlocks.VEILSTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.VEILSTONE_WALL.get())
                .add(EldritchRealmsBlocks.COBBLED_VEILSTONE.get())
                .add(EldritchRealmsBlocks.COBBLED_VEILSTONE_SLAB.get())
                .add(EldritchRealmsBlocks.COBBLED_VEILSTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.COBBLED_VEILSTONE_WALL.get())
                .add(EldritchRealmsBlocks.VEILSTONE_BRICKS.get())
                .add(EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.VEILSTONE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get())
                .add(EldritchRealmsBlocks.SMOOTH_VEILSTONE_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_VEILSTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_VEILSTONE_WALL.get())

                .add(EldritchRealmsBlocks.SHADOWSLATE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_SLAB.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_STAIRS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_WALL.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILES.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_WALL.get())

                .add(EldritchRealmsBlocks.CRIMSON_COBBLE.get())
                .add(EldritchRealmsBlocks.CRIMSON_COBBLE_SLAB.get())
                .add(EldritchRealmsBlocks.CRIMSON_COBBLE_STAIRS.get())
                .add(EldritchRealmsBlocks.CRIMSON_COBBLE_WALL.get())

                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_SLAB.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_WALL.get())
                .add(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get())
                .add(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get())
                .add(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_WALL.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get())

                .add(EldritchRealmsBlocks.GLOOMARBLE.get())

                .add(EldritchRealmsBlocks.VEILSTONE_DREADQUARTZ_ORE.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_DREADQUARTZ_ORE.get())
                .add(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get())
                .add(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get())
                .add(EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get())
                .add(EldritchRealmsBlocks.DREADQUARTZ_PILLAR.get())
                .add(EldritchRealmsBlocks.CHISELED_DREADQUARTZ.get())

                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_SLAB.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_WALL.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get())
                .add(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_WALL.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.WOODEN_FENCES)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_FENCE.get())
                .add(EldritchRealmsBlocks.PHONTUM_FENCE.get())
                .add(EldritchRealmsBlocks.ELDEM_FENCE.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.FENCE_GATES)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_FENCE_GATE.get())
                .add(EldritchRealmsBlocks.PHONTUM_FENCE_GATE.get())
                .add(EldritchRealmsBlocks.ELDEM_FENCE_GATE.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_PRESSURE_PLATE.get())
                .add(EldritchRealmsBlocks.PHONTUM_PRESSURE_PLATE.get())
                .add(EldritchRealmsBlocks.ELDEM_PRESSURE_PLATE.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.WOODEN_BUTTONS)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_BUTTON.get())
                .add(EldritchRealmsBlocks.PHONTUM_BUTTON.get())
                .add(EldritchRealmsBlocks.ELDEM_BUTTON.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.FENCES)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_FENCE.get())
                .add(EldritchRealmsBlocks.PHONTUM_FENCE.get())
                .add(EldritchRealmsBlocks.ELDEM_FENCE.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.PRESSURE_PLATES)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_PRESSURE_PLATE.get())
                .add(EldritchRealmsBlocks.PHONTUM_PRESSURE_PLATE.get())
                .add(EldritchRealmsBlocks.ELDEM_PRESSURE_PLATE.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.BUTTONS)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_BUTTON.get())
                .add(EldritchRealmsBlocks.PHONTUM_BUTTON.get())
                .add(EldritchRealmsBlocks.ELDEM_BUTTON.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.WOODEN_DOORS)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_DOOR.get())
                .add(EldritchRealmsBlocks.PHONTUM_DOOR.get())
                .add(EldritchRealmsBlocks.ELDEM_DOOR.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.WOODEN_TRAPDOORS)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_TRAPDOOR.get())
                .add(EldritchRealmsBlocks.PHONTUM_TRAPDOOR.get())
                .add(EldritchRealmsBlocks.ELDEM_TRAPDOOR.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.DOORS)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_DOOR.get())
                .add(EldritchRealmsBlocks.PHONTUM_DOOR.get())
                .add(EldritchRealmsBlocks.ELDEM_DOOR.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.TRAPDOORS)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_TRAPDOOR.get())
                .add(EldritchRealmsBlocks.PHONTUM_TRAPDOOR.get())
                .add(EldritchRealmsBlocks.ELDEM_TRAPDOOR.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.SLABS)
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB.get())

                .add(EldritchRealmsBlocks.VEILSTONE_SLAB.get())
                .add(EldritchRealmsBlocks.COBBLED_VEILSTONE_SLAB.get())
                .add(EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_VEILSTONE_SLAB.get())

                .add(EldritchRealmsBlocks.SHADOWSLATE_SLAB.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_SLAB.get())

                .add(EldritchRealmsBlocks.CRIMSON_COBBLE_SLAB.get())

                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_SLAB.get())
                .add(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get())

                .add(EldritchRealmsBlocks.UMBRAM_OAK_SLAB.get())
                .add(EldritchRealmsBlocks.PHONTUM_SLAB.get())
                .add(EldritchRealmsBlocks.ELDEM_SLAB.get())

                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_SLAB.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_SLAB.get())

                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_SLAB.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_SLAB.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.STAIRS)
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS.get())

                .add(EldritchRealmsBlocks.VEILSTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.COBBLED_VEILSTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_VEILSTONE_STAIRS.get())

                .add(EldritchRealmsBlocks.SHADOWSLATE_STAIRS.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_STAIRS.get())

                .add(EldritchRealmsBlocks.CRIMSON_COBBLE_STAIRS.get())

                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get())

                .add(EldritchRealmsBlocks.UMBRAM_OAK_STAIRS.get())
                .add(EldritchRealmsBlocks.PHONTUM_STAIRS.get())
                .add(EldritchRealmsBlocks.ELDEM_STAIRS.get())

                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_STAIRS.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_STAIRS.get())

                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_STAIRS.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_STAIRS.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.WALLS)
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.ABYSSAL_GRANITE_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_WALL.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_WALL.get())

                .add(EldritchRealmsBlocks.VEILSTONE_WALL.get())
                .add(EldritchRealmsBlocks.COBBLED_VEILSTONE_WALL.get())
                .add(EldritchRealmsBlocks.VEILSTONE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.SMOOTH_VEILSTONE_WALL.get())

                .add(EldritchRealmsBlocks.SHADOWSLATE_WALL.get())
                .add(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_WALL.get())

                .add(EldritchRealmsBlocks.CRIMSON_COBBLE_WALL.get())

                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_WALL.get())
                .add(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_WALL.get())
                .add(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get())

                .add(EldritchRealmsBlocks.DREADQUARTZ_WALL.get())
                .add(EldritchRealmsBlocks.DREADQUARTZ_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_WALL.get())

                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_WALL.get())
                .add(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_WALL.get())
                .add(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_WALL.get())

                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_WALL.get())
                .add(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_WALL.get())

        ;

        this.getOrCreateTagBuilder(BlockTags.LOGS)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get())
                .add(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get())
                .add(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get())
                .add(EldritchRealmsBlocks.PHONTUM_LOG.get())
                .add(EldritchRealmsBlocks.PHONTUM_WOOD.get())
                .add(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get())
                .add(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get())
                .add(EldritchRealmsBlocks.ELDEM_LOG.get())
                .add(EldritchRealmsBlocks.ELDEM_WOOD.get())
                .add(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get())
                .add(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get())

        ;

        this.getOrCreateTagBuilder(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS)
                .add(EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get())
                .add(EldritchRealmsBlocks.VIRELUME_GRASS_BLOCK.get())
                .add(EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get())
                .add(EldritchRealmsBlocks.MARRED_SOIL.get())
        ;

        this.getOrCreateTagBuilder(EldritchRealmsTags.Blocks.ELDRITCH_CROPS_CAN_PLACE_ON)
                .add(EldritchRealmsBlocks.TILLED_MARRED_SOIL.get())
        ;

        this.getOrCreateTagBuilder(EldritchRealmsTags.Blocks.ELDRITCH_REALMS_GRASS)
                .add(EldritchRealmsBlocks.MYTHRAL_GRASS.get())
                .add(EldritchRealmsBlocks.TALL_MYTHRAL_GRASS.get())
                .add(EldritchRealmsBlocks.VIRELUME_GRASS.get())
                .add(EldritchRealmsBlocks.TALL_VIRELUME_GRASS.get())
                .add(EldritchRealmsBlocks.NOCTURB_GRASS.get())
                .add(EldritchRealmsBlocks.TALL_NOCTURB_GRASS.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.BEACON_BASE_BLOCKS)
                .add(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get())
                .add(EldritchRealmsBlocks.HALLOW_GOLD_BLOCK.get())
        ;


    }
}
