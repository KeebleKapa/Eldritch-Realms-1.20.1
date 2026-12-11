package net.keeblekapa.eldritchrealms.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.block.custom.AlkWheatCropBlock;
import net.keeblekapa.eldritchrealms.item.EldritchRealmsItems;
import net.minecraft.advancements.critereon.BlockPredicate;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

public class EldritchRealmsLootTableProvider extends FabricBlockLootTableProvider {
    public EldritchRealmsLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {


                /*
                 * ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                 *
                 *   STONE DROPS
                 *
                 * ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                 */

                /// Abyssal Granite ///
                addStoneFamilyDrops(EldritchRealmsBlocks.ABYSSAL_GRANITE.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get(), EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_WALL.get());

                addStoneFamilyDrops(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get(), EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get(), EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get());

                /// Veilstone ///
                add(EldritchRealmsBlocks.VEILSTONE.get(), silkTouchDrop(EldritchRealmsBlocks.VEILSTONE.get(), EldritchRealmsBlocks.COBBLED_VEILSTONE.get()));
                dropSelf(EldritchRealmsBlocks.VEILSTONE_STAIRS.get());
                add(EldritchRealmsBlocks.VEILSTONE_SLAB.get(), createSlabItemTable(EldritchRealmsBlocks.VEILSTONE_SLAB.get()));
                dropSelf(EldritchRealmsBlocks.VEILSTONE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.COBBLED_VEILSTONE.get(), EldritchRealmsBlocks.COBBLED_VEILSTONE_STAIRS.get(), EldritchRealmsBlocks.COBBLED_VEILSTONE_SLAB.get(), EldritchRealmsBlocks.COBBLED_VEILSTONE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.VEILSTONE_BRICKS.get(), EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.VEILSTONE_BRICK_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get(), EldritchRealmsBlocks.SMOOTH_VEILSTONE_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_VEILSTONE_SLAB.get(), EldritchRealmsBlocks.SMOOTH_VEILSTONE_WALL.get());

                /// Shadowslate ///
                addStoneFamilyDrops(EldritchRealmsBlocks.SHADOWSLATE.get(), EldritchRealmsBlocks.SHADOWSLATE_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.SHADOWSLATE_TILES.get(), EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_WALL.get());

                /// Crimson Cobble ///
                addStoneFamilyDrops(EldritchRealmsBlocks.CRIMSON_COBBLE.get(), EldritchRealmsBlocks.CRIMSON_COBBLE_STAIRS.get(), EldritchRealmsBlocks.CRIMSON_COBBLE_SLAB.get(), EldritchRealmsBlocks.CRIMSON_COBBLE_WALL.get());

                /// Eldritch Limestone ///
                dropSelf(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_STAIRS.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_SLAB.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get());


                /*
                * ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                *
                *   WOOD DROPS
                *
                * ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                */

                /// Umbram Oak ///
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get());
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get());
                dropSelf(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get());
                dropSelf(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get());
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get());
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_STAIRS.get());
                add(EldritchRealmsBlocks.UMBRAM_OAK_SLAB.get(), createSlabItemTable(EldritchRealmsBlocks.UMBRAM_OAK_SLAB.get()));
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_BUTTON.get());
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_PRESSURE_PLATE.get());
                add(EldritchRealmsBlocks.UMBRAM_OAK_DOOR.get(), createDoorTable(EldritchRealmsBlocks.UMBRAM_OAK_DOOR.get()));
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_FENCE.get());
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_FENCE_GATE.get());
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_TRAPDOOR.get());
                dropSelf(EldritchRealmsBlocks.UMBRAM_OAK_SAPLING.get());
                add(EldritchRealmsBlocks.UMBRAM_OAK_LEAVES.get(), createLeavesDrops(EldritchRealmsBlocks.UMBRAM_OAK_LEAVES.get(), EldritchRealmsBlocks.UMBRAM_OAK_SAPLING.get(), 0.05f));

                /// Phontum ///
                dropSelf(EldritchRealmsBlocks.PHONTUM_LOG.get());
                dropSelf(EldritchRealmsBlocks.PHONTUM_WOOD.get());
                dropSelf(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get());
                dropSelf(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get());
                dropSelf(EldritchRealmsBlocks.PHONTUM_PLANKS.get());
                dropSelf(EldritchRealmsBlocks.PHONTUM_STAIRS.get());
                add(EldritchRealmsBlocks.PHONTUM_SLAB.get(), createSlabItemTable(EldritchRealmsBlocks.PHONTUM_SLAB.get()));
                dropSelf(EldritchRealmsBlocks.PHONTUM_BUTTON.get());
                dropSelf(EldritchRealmsBlocks.PHONTUM_PRESSURE_PLATE.get());
                add(EldritchRealmsBlocks.PHONTUM_DOOR.get(), createDoorTable(EldritchRealmsBlocks.PHONTUM_DOOR.get()));
                dropSelf(EldritchRealmsBlocks.PHONTUM_FENCE.get());
                dropSelf(EldritchRealmsBlocks.PHONTUM_FENCE_GATE.get());
                dropSelf(EldritchRealmsBlocks.PHONTUM_TRAPDOOR.get());
                dropSelf(EldritchRealmsBlocks.PHONTUM_SAPLING.get());
                add(EldritchRealmsBlocks.PHONTUM_LEAVES.get(), createLeavesDrops(EldritchRealmsBlocks.PHONTUM_LEAVES.get(), EldritchRealmsBlocks.PHONTUM_SAPLING.get(), 0.05f));
                add(EldritchRealmsBlocks.FLOWERING_PHONTUM_LEAVES.get(), createLeavesDrops(EldritchRealmsBlocks.FLOWERING_PHONTUM_LEAVES.get(), EldritchRealmsBlocks.PHONTUM_SAPLING.get(), 0.05f));

                /// Eldem ///
                dropSelf(EldritchRealmsBlocks.ELDEM_LOG.get());
                dropSelf(EldritchRealmsBlocks.ELDEM_WOOD.get());
                dropSelf(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get());
                dropSelf(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get());
                dropSelf(EldritchRealmsBlocks.ELDEM_PLANKS.get());
                dropSelf(EldritchRealmsBlocks.ELDEM_STAIRS.get());
                add(EldritchRealmsBlocks.ELDEM_SLAB.get(), createSlabItemTable(EldritchRealmsBlocks.ELDEM_SLAB.get()));
                dropSelf(EldritchRealmsBlocks.ELDEM_BUTTON.get());
                dropSelf(EldritchRealmsBlocks.ELDEM_PRESSURE_PLATE.get());
                add(EldritchRealmsBlocks.ELDEM_DOOR.get(), createDoorTable(EldritchRealmsBlocks.ELDEM_DOOR.get()));
                dropSelf(EldritchRealmsBlocks.ELDEM_FENCE.get());
                dropSelf(EldritchRealmsBlocks.ELDEM_FENCE_GATE.get());
                dropSelf(EldritchRealmsBlocks.ELDEM_TRAPDOOR.get());
                dropSelf(EldritchRealmsBlocks.ELDEM_SAPLING.get());
                add(EldritchRealmsBlocks.ELDEM_LEAVES.get(), createLeavesDrops(EldritchRealmsBlocks.ELDEM_LEAVES.get(), EldritchRealmsBlocks.ELDEM_SAPLING.get(), 0.05f));


                /*
                 * ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                 *
                 *   GROUND DROPS
                 *
                 * ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                 */

                /// Eldritch Grass and Soil ///
                add(EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get(), silkTouchDrop(EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get(), EldritchRealmsBlocks.MARRED_SOIL.get()));
                dropSelf(EldritchRealmsBlocks.MARRED_SOIL.get());
                add(EldritchRealmsBlocks.TILLED_MARRED_SOIL.get(), createSingleItemTable(EldritchRealmsBlocks.MARRED_SOIL.get()));
                add(EldritchRealmsBlocks.MYTHRAL_GRASS.get(), eldritchGrassDrops(EldritchRealmsBlocks.MYTHRAL_GRASS.get()));
                add(EldritchRealmsBlocks.TALL_MYTHRAL_GRASS.get(), tallEldritchGrassDrops(EldritchRealmsBlocks.TALL_MYTHRAL_GRASS.get(), EldritchRealmsBlocks.TALL_MYTHRAL_GRASS.get()));

                add(EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get(), silkTouchDrop(EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get(), EldritchRealmsBlocks.MARRED_SOIL.get()));
                dropSelf(EldritchRealmsBlocks.MARRED_SOIL.get());
                add(EldritchRealmsBlocks.NOCTURB_GRASS.get(), eldritchGrassDrops(EldritchRealmsBlocks.NOCTURB_GRASS.get()));
                add(EldritchRealmsBlocks.TALL_NOCTURB_GRASS.get(), tallEldritchGrassDrops(EldritchRealmsBlocks.TALL_NOCTURB_GRASS.get(), EldritchRealmsBlocks.TALL_NOCTURB_GRASS.get()));

                add(EldritchRealmsBlocks.VIRELUME_GRASS_BLOCK.get(), silkTouchDrop(EldritchRealmsBlocks.VIRELUME_GRASS_BLOCK.get(), EldritchRealmsBlocks.MARRED_SOIL.get()));
                dropSelf(EldritchRealmsBlocks.MARRED_SOIL.get());
                add(EldritchRealmsBlocks.VIRELUME_GRASS.get(), eldritchGrassDrops(EldritchRealmsBlocks.VIRELUME_GRASS.get()));
                add(EldritchRealmsBlocks.TALL_VIRELUME_GRASS.get(), tallEldritchGrassDrops(EldritchRealmsBlocks.TALL_VIRELUME_GRASS.get(), EldritchRealmsBlocks.TALL_VIRELUME_GRASS.get()));

                /// Gravel ///
                dropSelf(EldritchRealmsBlocks.EERIE_GRAVEL.get());

                /// Astral Sand ///
                dropSelf(EldritchRealmsBlocks.ASTRAL_SAND.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_STAIRS.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_SLAB.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get(), EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_SLAB.get(), EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_WALL.get());

                /// Flowers ///
                dropSelf(EldritchRealmsBlocks.SABLEBELL.get());
                add(EldritchRealmsBlocks.PHONTUM_PETALS.get(), createPetalsDrops(EldritchRealmsBlocks.PHONTUM_PETALS.get()));

                /// Crops ///
                LootItemBlockStatePropertyCondition.Builder builder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(EldritchRealmsBlocks.ALK_WHEAT.get()).setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty((Property<Integer>) AlkWheatCropBlock.AGE, 7));
                add(EldritchRealmsBlocks.ALK_WHEAT.get(), createCropDrops(EldritchRealmsBlocks.ALK_WHEAT.get(), EldritchRealmsItems.ALK_WHEAT.get(), EldritchRealmsItems.ALK_WHEAT_SEEDS.get(), builder));


                /*
                 * ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                 *
                 *   MATERIAL DROPS
                 *
                 * ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                 */

                /// Gloomarble ///
                add(EldritchRealmsBlocks.GLOOMARBLE.get(), sevenToNineDrops(EldritchRealmsBlocks.GLOOMARBLE.get(), EldritchRealmsItems.GLOOMARBLE_DUST.get()));

                /// Dreadquartz ///
                add(EldritchRealmsBlocks.VEILSTONE_DREADQUARTZ_ORE.get(), twoToFiveDrops(EldritchRealmsBlocks.VEILSTONE_DREADQUARTZ_ORE.get(), EldritchRealmsItems.DREADQUARTZ.get()));
                add(EldritchRealmsBlocks.SHADOWSLATE_DREADQUARTZ_ORE.get(), twoToFiveDrops(EldritchRealmsBlocks.SHADOWSLATE_DREADQUARTZ_ORE.get(), EldritchRealmsItems.DREADQUARTZ.get()));
                addStoneFamilyDrops(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get(), EldritchRealmsBlocks.DREADQUARTZ_STAIRS.get(), EldritchRealmsBlocks.DREADQUARTZ_SLAB.get(), EldritchRealmsBlocks.DREADQUARTZ_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICK_STAIRS.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICK_SLAB.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICK_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get(), EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_SLAB.get(), EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_WALL.get());
                dropSelf(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_STAIRS.get());
                add(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_SLAB.get(), createSlabItemTable(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_SLAB.get()));
                dropSelf(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_WALL.get());
                dropSelf(EldritchRealmsBlocks.DREADQUARTZ_PILLAR.get());
                dropSelf(EldritchRealmsBlocks.CHISELED_DREADQUARTZ.get());

                /// Shadowsteel ///
                add(EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get(), oneToTwoDropsNoSilkTouch(EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get(), EldritchRealmsItems.SHADOWSTEEL_DUST.get()));
                add(EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get(), oneToTwoDropsNoSilkTouch(EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get(), EldritchRealmsItems.SHADOWSTEEL_DUST.get()));
                dropSelf(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get());

                /// Enigmatic Iron ///
                add(EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get(), oneToTwoDropsNoSilkTouch(EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get(), EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get()));
                add(EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get(), oneToTwoDropsNoSilkTouch(EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get(), EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get()));
                dropSelf(EldritchRealmsBlocks.ENIGMATIC_IRON_BLOCK.get());

                /// Nebulatic Lapis ///
                dropSelf(EldritchRealmsBlocks.NEBULATIC_LAPIS_BLOCK.get());
                add(EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get(), twoToFiveDrops(EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get(), EldritchRealmsItems.NEBULATIC_LAPIS.get()));
                add(EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get(), twoToFiveDrops(EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get(), EldritchRealmsItems.NEBULATIC_LAPIS.get()));

                /// Enigma Basalt ///
                dropSelf(EldritchRealmsBlocks.ENIGMA_BASALT.get());
                dropSelf(EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_SLAB.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_WALL.get());
                addStoneFamilyDrops(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICKS.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_SLAB.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_WALL.get());

                /// Eclipsium ///
                add(EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get(), silkTouchItemDrop(EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get(), EldritchRealmsItems.ECLIPSIUM.get()));
                add(EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get(), silkTouchItemDrop(EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get(), EldritchRealmsItems.ECLIPSIUM.get()));
                dropSelf(EldritchRealmsBlocks.ECLIPSIUM_BLOCK.get());

                /// Hallow Gold ///
                dropSelf(EldritchRealmsBlocks.HALLOW_GOLD_BLOCK.get());
                add(EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get(), silkTouchItemDrop(EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get(), EldritchRealmsItems.HALLOW_GOLD_NUGGET.get()));
                add(EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get(), silkTouchItemDrop(EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get(), EldritchRealmsItems.HALLOW_GOLD_NUGGET.get()));

    }

    private void addStoneFamilyDrops(Block base, Block stairs, Block slab, Block wall) {
        dropSelf(base);
        dropSelf(stairs);
        add(slab, createSlabItemTable(slab));
        dropSelf(wall);
    }

    public LootTable.Builder silkTouchDrop(Block drop, Block block) {
        return BlockLootSubProvider.createSilkTouchDispatchTable(drop, (LootPoolEntryContainer.Builder) this.applyExplosionDecay(drop,
                ((LootPoolSingletonContainer.Builder)
                        LootItem.lootTableItem(block)
                                .apply(SetItemCountFunction
                                        .setCount(ConstantValue
                                                .exactly(1.0f))))));
    }

    public LootTable.Builder silkTouchItemDrop(Block drop, Item item) {
        return BlockLootSubProvider.createSilkTouchDispatchTable(drop, (LootPoolEntryContainer.Builder) this.applyExplosionDecay(drop,
                ((LootPoolSingletonContainer.Builder)
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction
                                        .setCount(ConstantValue
                                                .exactly(1.0f))))));
    }

    public LootTable.Builder oneToTwoDropsNoSilkTouch(Block drop, Item item) {
        return BlockLootSubProvider.createSilkTouchDispatchTable(drop, (LootPoolEntryContainer.Builder) this.applyExplosionDecay(drop,
                ((LootPoolSingletonContainer.Builder)
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction
                                        .setCount(UniformGenerator
                                                .between(1.0f, 2.0f))))));
    }

    public LootTable.Builder oneToThreeDrops(Block drop, Item item) {
        return BlockLootSubProvider.createSilkTouchDispatchTable(drop, (LootPoolEntryContainer.Builder) this.applyExplosionDecay(drop,
                ((LootPoolSingletonContainer.Builder)
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction
                                        .setCount(UniformGenerator
                                                .between(1.0f, 3.0f))))
                        .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    public LootTable.Builder twoToFiveDrops(Block drop, Item item) {
        return BlockLootSubProvider.createSilkTouchDispatchTable(drop, (LootPoolEntryContainer.Builder) this.applyExplosionDecay(drop,
                ((LootPoolSingletonContainer.Builder)
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction
                                        .setCount(UniformGenerator
                                                .between(2.0f, 5.0f))))
                        .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    public LootTable.Builder fourToSevenDrops(Block drop, Item item) {
        return BlockLootSubProvider.createSilkTouchDispatchTable(drop, (LootPoolEntryContainer.Builder) this.applyExplosionDecay(drop,
                ((LootPoolSingletonContainer.Builder)
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction
                                        .setCount(UniformGenerator
                                                .between(4.0f, 7.0f))))
                        .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    public LootTable.Builder sevenToNineDrops(Block drop, Item item) {
        return BlockLootSubProvider.createSilkTouchDispatchTable(drop, (LootPoolEntryContainer.Builder) this.applyExplosionDecay(drop,
                ((LootPoolSingletonContainer.Builder)
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction
                                        .setCount(UniformGenerator
                                                .between(7.0f, 9.0f))))
                        .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    public LootTable.Builder oneToTenDrops(Block drop, Item item) {
        return BlockLootSubProvider.createSilkTouchDispatchTable(drop, (LootPoolEntryContainer.Builder) this.applyExplosionDecay(drop,
                ((LootPoolSingletonContainer.Builder)
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction
                                        .setCount(UniformGenerator
                                                .between(1.0f, 10.0f))))
                        .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    public LootTable.Builder eldritchGrassDrops(Block dropWithShears) {
        return createShearsDispatchTable(
                dropWithShears,
                (LootPoolEntryContainer.Builder<?>)this.applyExplosionDecay(
                        dropWithShears,
                        LootItem.lootTableItem(EldritchRealmsItems.ALK_WHEAT_SEEDS.get())
                                .when(LootItemRandomChanceCondition.randomChance(0.125F))
                                .apply(ApplyBonusCount.addUniformBonusCount(Enchantments.BLOCK_FORTUNE, 2))
                )
        );
    }
    public LootTable.Builder tallEldritchGrassDrops(Block tallGrass, Block grass) {
        LootPoolEntryContainer.Builder<?> builder = LootItem.lootTableItem(grass)
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(2.0F)))
                .when(HAS_SHEARS)
                .otherwise(
                        ((LootPoolSingletonContainer.Builder)this.applyExplosionCondition(tallGrass, LootItem.lootTableItem(EldritchRealmsItems.ALK_WHEAT_SEEDS.get())))
                                .when(LootItemRandomChanceCondition.randomChance(0.125F))
                );
        return LootTable.lootTable()
                .withPool(
                        LootPool.lootPool()
                                .add(builder)
                                .when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(tallGrass).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER))
                                )
                                .when(
                                        LocationCheck.checkLocation(
                                                LocationPredicate.Builder.location()
                                                        .setBlock(
                                                                BlockPredicate.Builder.block()
                                                                        .of(tallGrass)
                                                                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER).build())
                                                                        .build()
                                                        ),
                                                new BlockPos(0, 1, 0)
                                        )
                                )
                )
                .withPool(
                        LootPool.lootPool()
                                .add(builder)
                                .when(
                                        LootItemBlockStatePropertyCondition.hasBlockStateProperties(tallGrass).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER))
                                )
                                .when(
                                        LocationCheck.checkLocation(
                                                LocationPredicate.Builder.location()
                                                        .setBlock(
                                                                BlockPredicate.Builder.block()
                                                                        .of(tallGrass)
                                                                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER).build())
                                                                        .build()
                                                        ),
                                                new BlockPos(0, -1, 0)
                                        )
                                )
                );
    }

    public LootTable.Builder eldritchCropDrops(Block crop, Item product, Item seeds, LootItemCondition.Builder condition) {
        return this.applyExplosionDecay(
                crop,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool().add(LootItem.lootTableItem(product).when(condition).otherwise(LootItem.lootTableItem(seeds))))
                        .withPool(
                                LootPool.lootPool()
                                        .when(condition)
                                        .add(LootItem.lootTableItem(seeds).apply(ApplyBonusCount.addBonusBinomialDistributionCount(Enchantments.BLOCK_FORTUNE, 0.5714286F, 3)))
                        )
        );
    }


}
