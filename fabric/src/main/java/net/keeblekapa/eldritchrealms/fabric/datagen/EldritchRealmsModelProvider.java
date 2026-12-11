package net.keeblekapa.eldritchrealms.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.block.custom.AlkWheatCropBlock;
import net.keeblekapa.eldritchrealms.item.EldritchRealmsItems;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class EldritchRealmsModelProvider extends FabricModelProvider {
    public EldritchRealmsModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {

        // Abyssal Granite
        BlockModelGenerators.BlockFamilyProvider agbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get());
        agbPool.stairs(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get());
        agbPool.slab(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get());
        agbPool.wall(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider agPool = blockStateModelGenerator.family(EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        agPool.stairs(EldritchRealmsBlocks.ABYSSAL_GRANITE_STAIRS.get());
        agPool.slab(EldritchRealmsBlocks.ABYSSAL_GRANITE_SLAB.get());
        agPool.wall(EldritchRealmsBlocks.ABYSSAL_GRANITE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider cagbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get());
        cagbPool.stairs(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS.get());
        cagbPool.slab(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_SLAB.get());
        cagbPool.wall(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider pagPool = blockStateModelGenerator.family(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get());
        pagPool.stairs(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get());
        pagPool.slab(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get());
        pagPool.wall(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider magbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get());
        magbPool.stairs(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get());
        magbPool.slab(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get());
        magbPool.wall(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider magPool = blockStateModelGenerator.family(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get());
        magPool.stairs(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_STAIRS.get());
        magPool.slab(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_SLAB.get());
        magPool.wall(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider cmagbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get());
        cmagbPool.stairs(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get());
        cmagbPool.slab(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get());
        cmagbPool.wall(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider mpagPool = blockStateModelGenerator.family(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get());
        mpagPool.stairs(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS.get());
        mpagPool.slab(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB.get());
        mpagPool.wall(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_WALL.get());



        // Veilstone
        BlockModelGenerators.BlockFamilyProvider vPool = blockStateModelGenerator.family(EldritchRealmsBlocks.VEILSTONE.get());
        vPool.stairs(EldritchRealmsBlocks.VEILSTONE_STAIRS.get());
        vPool.slab(EldritchRealmsBlocks.VEILSTONE_SLAB.get());
        vPool.wall(EldritchRealmsBlocks.VEILSTONE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider cvPool = blockStateModelGenerator.family(EldritchRealmsBlocks.COBBLED_VEILSTONE.get());
        cvPool.stairs(EldritchRealmsBlocks.COBBLED_VEILSTONE_STAIRS.get());
        cvPool.slab(EldritchRealmsBlocks.COBBLED_VEILSTONE_SLAB.get());
        cvPool.wall(EldritchRealmsBlocks.COBBLED_VEILSTONE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider vbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.VEILSTONE_BRICKS.get());
        vbPool.stairs(EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get());
        vbPool.slab(EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get());
        vbPool.wall(EldritchRealmsBlocks.VEILSTONE_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider svPool = blockStateModelGenerator.family(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get());
        svPool.stairs(EldritchRealmsBlocks.SMOOTH_VEILSTONE_STAIRS.get());
        svPool.wall(EldritchRealmsBlocks.SMOOTH_VEILSTONE_WALL.get());



        // Shadowslate
        BlockModelGenerators.BlockFamilyProvider psPool = blockStateModelGenerator.family(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        psPool.stairs(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get());
        psPool.slab(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get());
        psPool.wall(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider sbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());
        sbPool.stairs(EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get());
        sbPool.slab(EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get());
        sbPool.wall(EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider stPool = blockStateModelGenerator.family(EldritchRealmsBlocks.SHADOWSLATE_TILES.get());
        stPool.stairs(EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get());
        stPool.slab(EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get());
        stPool.wall(EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider csbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get());
        csbPool.stairs(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get());
        csbPool.slab(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get());
        csbPool.wall(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_WALL.get());

        BlockModelGenerators.BlockFamilyProvider cstPool = blockStateModelGenerator.family(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get());
        cstPool.stairs(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_STAIRS.get());
        cstPool.slab(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_SLAB.get());
        cstPool.wall(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_WALL.get());



        // Crimson Cobble
        BlockModelGenerators.BlockFamilyProvider ccPool = blockStateModelGenerator.family(EldritchRealmsBlocks.CRIMSON_COBBLE.get());
        ccPool.stairs(EldritchRealmsBlocks.CRIMSON_COBBLE_STAIRS.get());
        ccPool.slab(EldritchRealmsBlocks.CRIMSON_COBBLE_SLAB.get());
        ccPool.wall(EldritchRealmsBlocks.CRIMSON_COBBLE_WALL.get());



        // Eldritch Limestone
        BlockModelGenerators.BlockFamilyProvider elPool = blockStateModelGenerator.family(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        elPool.stairs(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_STAIRS.get());
        elPool.slab(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_SLAB.get());
        elPool.wall(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider pelPool = blockStateModelGenerator.family(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
        pelPool.stairs(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get());
        pelPool.slab(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get());
        pelPool.wall(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_WALL.get());

        BlockModelGenerators.BlockFamilyProvider elbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get());
        elbPool.stairs(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get());
        elbPool.slab(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get());
        elbPool.wall(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get());

        // Umbram Oak
        blockStateModelGenerator.woodProvider(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get()).logWithHorizontal(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get()).wood(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get());
        blockStateModelGenerator.woodProvider(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get()).logWithHorizontal(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get()).wood(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get());
        BlockModelGenerators.BlockFamilyProvider uoPool = blockStateModelGenerator.family(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get());
        uoPool.stairs(EldritchRealmsBlocks.UMBRAM_OAK_STAIRS.get());
        uoPool.slab(EldritchRealmsBlocks.UMBRAM_OAK_SLAB.get());
        uoPool.fence(EldritchRealmsBlocks.UMBRAM_OAK_FENCE.get());
        uoPool.fenceGate(EldritchRealmsBlocks.UMBRAM_OAK_FENCE_GATE.get());
        uoPool.pressurePlate(EldritchRealmsBlocks.UMBRAM_OAK_PRESSURE_PLATE.get());
        uoPool.button(EldritchRealmsBlocks.UMBRAM_OAK_BUTTON.get());
        blockStateModelGenerator.createDoor(EldritchRealmsBlocks.UMBRAM_OAK_DOOR.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.UMBRAM_OAK_LEAVES.get());
        blockStateModelGenerator.createCrossBlockWithDefaultItem(EldritchRealmsBlocks.UMBRAM_OAK_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);

        // Eldem
        blockStateModelGenerator.woodProvider(EldritchRealmsBlocks.ELDEM_LOG.get()).logWithHorizontal(EldritchRealmsBlocks.ELDEM_LOG.get()).wood(EldritchRealmsBlocks.ELDEM_WOOD.get());
        blockStateModelGenerator.woodProvider(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get()).logWithHorizontal(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get()).wood(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get());
        BlockModelGenerators.BlockFamilyProvider ePool = blockStateModelGenerator.family(EldritchRealmsBlocks.ELDEM_PLANKS.get());
        ePool.stairs(EldritchRealmsBlocks.ELDEM_STAIRS.get());
        ePool.slab(EldritchRealmsBlocks.ELDEM_SLAB.get());
        ePool.fence(EldritchRealmsBlocks.ELDEM_FENCE.get());
        ePool.fenceGate(EldritchRealmsBlocks.ELDEM_FENCE_GATE.get());
        ePool.pressurePlate(EldritchRealmsBlocks.ELDEM_PRESSURE_PLATE.get());
        ePool.button(EldritchRealmsBlocks.ELDEM_BUTTON.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.ELDEM_LEAVES.get());
        blockStateModelGenerator.createCrossBlockWithDefaultItem(EldritchRealmsBlocks.ELDEM_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);

        // Phontum
        blockStateModelGenerator.woodProvider(EldritchRealmsBlocks.PHONTUM_LOG.get()).logWithHorizontal(EldritchRealmsBlocks.PHONTUM_LOG.get()).wood(EldritchRealmsBlocks.PHONTUM_WOOD.get());
        blockStateModelGenerator.woodProvider(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get()).logWithHorizontal(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get()).wood(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get());
        BlockModelGenerators.BlockFamilyProvider pPool = blockStateModelGenerator.family(EldritchRealmsBlocks.PHONTUM_PLANKS.get());
        pPool.stairs(EldritchRealmsBlocks.PHONTUM_STAIRS.get());
        pPool.slab(EldritchRealmsBlocks.PHONTUM_SLAB.get());
        pPool.fence(EldritchRealmsBlocks.PHONTUM_FENCE.get());
        pPool.fenceGate(EldritchRealmsBlocks.PHONTUM_FENCE_GATE.get());
        pPool.pressurePlate(EldritchRealmsBlocks.PHONTUM_PRESSURE_PLATE.get());
        pPool.button(EldritchRealmsBlocks.PHONTUM_BUTTON.get());
        blockStateModelGenerator.createDoor(EldritchRealmsBlocks.PHONTUM_DOOR.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.PHONTUM_LEAVES.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.FLOWERING_PHONTUM_LEAVES.get());
        blockStateModelGenerator.createCrossBlockWithDefaultItem(EldritchRealmsBlocks.PHONTUM_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);

        // Gloomarble
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.GLOOMARBLE.get());

        // Dreadquartz
        BlockModelGenerators.BlockFamilyProvider sdPool = blockStateModelGenerator.family(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get());
        sdPool.stairs(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_STAIRS.get());
        sdPool.slab(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_SLAB.get());
        sdPool.wall(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_WALL.get());

        BlockModelGenerators.BlockFamilyProvider dbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get());
        dbPool.stairs(EldritchRealmsBlocks.DREADQUARTZ_BRICK_STAIRS.get());
        dbPool.slab(EldritchRealmsBlocks.DREADQUARTZ_BRICK_SLAB.get());
        dbPool.wall(EldritchRealmsBlocks.DREADQUARTZ_BRICK_WALL.get());

        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.VEILSTONE_DREADQUARTZ_ORE.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.SHADOWSLATE_DREADQUARTZ_ORE.get());

        // Marred Soil
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.MARRED_SOIL.get());

        // Ebon Obsidian
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.EBON_OBSIDIAN.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.GLISTENING_EBON_OBSIDIAN.get());



        // Nebulatic Lapis
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.NEBULATIC_LAPIS_BLOCK.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get());


        // Enigma Basalt
        blockStateModelGenerator.createAxisAlignedPillarBlock(EldritchRealmsBlocks.ENIGMA_BASALT.get(), TexturedModel.COLUMN);
        blockStateModelGenerator.createAxisAlignedPillarBlock(EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get(), TexturedModel.COLUMN);

        BlockModelGenerators.BlockFamilyProvider sebPool = blockStateModelGenerator.family(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get());
        sebPool.stairs(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_STAIRS.get());
        sebPool.slab(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_SLAB.get());
        sebPool.wall(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_WALL.get());

        BlockModelGenerators.BlockFamilyProvider ebbPool = blockStateModelGenerator.family(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICKS.get());
        ebbPool.stairs(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_STAIRS.get());
        ebbPool.slab(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_SLAB.get());
        ebbPool.wall(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_WALL.get());


        // Shadowsteel
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get());

        // Enigmatic Iron
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.ENIGMATIC_IRON_BLOCK.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get());

        // Eclipsium
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.ECLIPSIUM_BLOCK.get());

        // Hallow Gold
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get());
        blockStateModelGenerator.createTrivialCube(EldritchRealmsBlocks.HALLOW_GOLD_BLOCK.get());






        // Crops
        blockStateModelGenerator.createCropBlock(EldritchRealmsBlocks.ALK_WHEAT.get(), AlkWheatCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);

    }


    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        // Materials
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.DREADQUARTZ.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ECLIPSIUM.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.GLOOMARBLE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.NEBULATIC_LAPIS.get(), ModelTemplates.FLAT_ITEM);

        // Iron Rod
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.REINFORCED_IRON_ROD.get(), ModelTemplates.FLAT_ITEM);


        // Shadowsteel
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_CLUMP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.SHADOWSTEEL_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.SHADOWSTEEL_HELMET.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.SHADOWSTEEL_CHESTPLATE.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.SHADOWSTEEL_LEGGINGS.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.SHADOWSTEEL_BOOTS.get()));

        // Enigmatic Iron
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ENIGMATIC_IRON_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ENIGMATIC_IRON_CLUMP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ENIGMATIC_IRON_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ENIGMATIC_IRON_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ENIGMATIC_IRON_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ENIGMATIC_IRON_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.ENIGMATIC_IRON_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.ENIGMATIC_IRON_HELMET.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.ENIGMATIC_IRON_CHESTPLATE.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.ENIGMATIC_IRON_LEGGINGS.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.ENIGMATIC_IRON_BOOTS.get()));

        // Hallow Gold
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.HALLOW_GOLD_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.HALLOW_GOLD_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.HALLOW_GOLD_CLUMP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.HALLOW_GOLD_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.HALLOW_GOLD_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.HALLOW_GOLD_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.HALLOW_GOLD_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.HALLOW_GOLD_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.HALLOW_GOLD_HELMET.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.HALLOW_GOLD_CHESTPLATE.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.HALLOW_GOLD_LEGGINGS.get()));
        itemModelGenerator.generateArmorTrims(((ArmorItem) EldritchRealmsItems.HALLOW_GOLD_BOOTS.get()));


        // Buckets
        itemModelGenerator.generateFlatItem(EldritchRealmsItems.EERIE_WATER_BUCKET.get(), ModelTemplates.FLAT_ITEM);
    }
}
