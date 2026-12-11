package net.keeblekapa.eldritchrealms.block;

import dev.architectury.registry.registries.RegistrySupplier;
import net.keeblekapa.eldritchrealms.registry.EldritchRealmsRegistries;
import java.util.function.Supplier;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.block.custom.AlkWheatCropBlock;
import net.keeblekapa.eldritchrealms.block.custom.EerieWaterBlock;
import net.keeblekapa.eldritchrealms.sound.EldritchRealmsSounds;
import net.keeblekapa.eldritchrealms.util.EldritchRealmsTags;
import net.keeblekapa.eldritchrealms.world.tree.EldemSaplingGenerator;
import net.keeblekapa.eldritchrealms.world.tree.PhontumSaplingGenerator;
import net.keeblekapa.eldritchrealms.world.tree.UmbramOakSaplingGenerator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DirtPathBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.GravelBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.PinkPetalsBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SandBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class EldritchRealmsBlocks {

    //--------------------------------------------------------
    //                       Stone Blocks
    //--------------------------------------------------------

    // Abyssal Granite
    public static final RegistrySupplier<Block> ABYSSAL_GRANITE = registerBlock("abyssal_granite",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> ABYSSAL_GRANITE_STAIRS = registerBlock("abyssal_granite_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.ABYSSAL_GRANITE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> ABYSSAL_GRANITE_SLAB = registerBlock("abyssal_granite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> ABYSSAL_GRANITE_WALL = registerBlock("abyssal_granite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));


    public static final RegistrySupplier<Block> POLISHED_ABYSSAL_GRANITE = registerBlock("polished_abyssal_granite",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> POLISHED_ABYSSAL_GRANITE_STAIRS = registerBlock("polished_abyssal_granite_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> POLISHED_ABYSSAL_GRANITE_SLAB = registerBlock("polished_abyssal_granite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> POLISHED_ABYSSAL_GRANITE_WALL = registerBlock("polished_abyssal_granite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));


    public static final RegistrySupplier<Block> ABYSSAL_GRANITE_BRICKS = registerBlock("abyssal_granite_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> ABYSSAL_GRANITE_BRICK_STAIRS = registerBlock("abyssal_granite_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> ABYSSAL_GRANITE_BRICK_SLAB = registerBlock("abyssal_granite_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> ABYSSAL_GRANITE_BRICK_WALL = registerBlock("abyssal_granite_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));


    public static final RegistrySupplier<Block> CRACKED_ABYSSAL_GRANITE_BRICKS = registerBlock("cracked_abyssal_granite_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS = registerBlock("cracked_abyssal_granite_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> CRACKED_ABYSSAL_GRANITE_BRICK_SLAB = registerBlock("cracked_abyssal_granite_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> CRACKED_ABYSSAL_GRANITE_BRICK_WALL = registerBlock("cracked_abyssal_granite_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));


    public static final RegistrySupplier<Block> MOSSY_ABYSSAL_GRANITE = registerBlock("mossy_abyssal_granite",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_ABYSSAL_GRANITE_STAIRS = registerBlock("mossy_abyssal_granite_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_ABYSSAL_GRANITE_SLAB = registerBlock("mossy_abyssal_granite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_ABYSSAL_GRANITE_WALL = registerBlock("mossy_abyssal_granite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));


    public static final RegistrySupplier<Block> MOSSY_POLISHED_ABYSSAL_GRANITE = registerBlock("mossy_polished_abyssal_granite",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS = registerBlock("mossy_polished_abyssal_granite_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB = registerBlock("mossy_polished_abyssal_granite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_POLISHED_ABYSSAL_GRANITE_WALL = registerBlock("mossy_polished_abyssal_granite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));


    public static final RegistrySupplier<Block> MOSSY_ABYSSAL_GRANITE_BRICKS = registerBlock("mossy_abyssal_granite_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS = registerBlock("mossy_abyssal_granite_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_ABYSSAL_GRANITE_BRICK_SLAB = registerBlock("mossy_abyssal_granite_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> MOSSY_ABYSSAL_GRANITE_BRICK_WALL = registerBlock("mossy_abyssal_granite_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));


    public static final RegistrySupplier<Block> CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS = registerBlock("cracked_mossy_abyssal_granite_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS = registerBlock("cracked_mossy_abyssal_granite_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB = registerBlock("cracked_mossy_abyssal_granite_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_WALL = registerBlock("cracked_mossy_abyssal_granite_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.GRANITE).strength(2f, 6f)));



    // Veilstone
    public static final RegistrySupplier<Block> VEILSTONE = registerBlock("veilstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> VEILSTONE_STAIRS = registerBlock("veilstone_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> VEILSTONE_SLAB = registerBlock("veilstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> VEILSTONE_WALL = registerBlock("veilstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));

    public static final RegistrySupplier<Block> COBBLED_VEILSTONE = registerBlock("cobbled_veilstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> COBBLED_VEILSTONE_STAIRS = registerBlock("cobbled_veilstone_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.COBBLED_VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> COBBLED_VEILSTONE_SLAB = registerBlock("cobbled_veilstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> COBBLED_VEILSTONE_WALL = registerBlock("cobbled_veilstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));

    public static final RegistrySupplier<Block> VEILSTONE_BRICKS = registerBlock("veilstone_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> VEILSTONE_BRICK_STAIRS = registerBlock("veilstone_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> VEILSTONE_BRICK_SLAB = registerBlock("veilstone_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));
    public static final RegistrySupplier<Block> VEILSTONE_BRICK_WALL = registerBlock("veilstone_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2f, 6f)));

    public static final RegistrySupplier<Block> SMOOTH_VEILSTONE = registerBlock("smooth_veilstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2.2f, 6f)));
    public static final RegistrySupplier<Block> SMOOTH_VEILSTONE_STAIRS = registerBlock("smooth_veilstone_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.STONE).strength(2.2f, 6f)));
    public static final RegistrySupplier<Block> SMOOTH_VEILSTONE_SLAB = registerBlock("smooth_veilstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2.2f, 6f)));
    public static final RegistrySupplier<Block> SMOOTH_VEILSTONE_WALL = registerBlock("smooth_veilstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.STONE).strength(2.2f, 6f)));



    // Gloomarble
    public static final RegistrySupplier<Block> GLOOMARBLE = registerBlock("gloomarble",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GLOWSTONE).strength(1.2f, 3f)
                    .emissiveRendering((state, reader, pos) -> true).lightLevel((state) -> 8).requiresCorrectToolForDrops()));

    // Shadowslate
    public static final RegistrySupplier<Block> SHADOWSLATE = registerBlock("shadowslate",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_STAIRS = registerBlock("shadowslate_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_SLAB = registerBlock("shadowslate_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_WALL = registerBlock("shadowslate_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));

    public static final RegistrySupplier<Block> POLISHED_SHADOWSLATE = registerBlock("polished_shadowslate",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> POLISHED_SHADOWSLATE_STAIRS = registerBlock("polished_shadowslate_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> POLISHED_SHADOWSLATE_SLAB = registerBlock("polished_shadowslate_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> POLISHED_SHADOWSLATE_WALL = registerBlock("polished_shadowslate_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));

    public static final RegistrySupplier<Block> SHADOWSLATE_BRICKS = registerBlock("shadowslate_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_BRICK_STAIRS = registerBlock("shadowslate_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_BRICK_SLAB = registerBlock("shadowslate_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_BRICK_WALL = registerBlock("shadowslate_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));

    public static final RegistrySupplier<Block> CRACKED_SHADOWSLATE_BRICKS = registerBlock("cracked_shadowslate_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> CRACKED_SHADOWSLATE_BRICK_STAIRS = registerBlock("cracked_shadowslate_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> CRACKED_SHADOWSLATE_BRICK_SLAB = registerBlock("cracked_shadowslate_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> CRACKED_SHADOWSLATE_BRICK_WALL = registerBlock("cracked_shadowslate_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));

    public static final RegistrySupplier<Block> SHADOWSLATE_TILES = registerBlock("shadowslate_tiles",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_TILE_STAIRS = registerBlock("shadowslate_tile_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_TILE_SLAB = registerBlock("shadowslate_tile_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_TILE_WALL = registerBlock("shadowslate_tile_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));

    public static final RegistrySupplier<Block> CRACKED_SHADOWSLATE_TILES = registerBlock("cracked_shadowslate_tiles",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> CRACKED_SHADOWSLATE_TILE_STAIRS = registerBlock("cracked_shadowslate_tile_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> CRACKED_SHADOWSLATE_TILE_SLAB = registerBlock("cracked_shadowslate_tile_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));
    public static final RegistrySupplier<Block> CRACKED_SHADOWSLATE_TILE_WALL = registerBlock("cracked_shadowslate_tile_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.DEEPSLATE).strength(4f, 10f)));



    // Crimson Cobble
    public static final RegistrySupplier<Block> CRIMSON_COBBLE = registerBlock("crimson_cobble",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.COBBLESTONE).strength(1.8f, 3.5f)));
    public static final RegistrySupplier<Block> CRIMSON_COBBLE_STAIRS = registerBlock("crimson_cobble_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.VEILSTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.COBBLESTONE).strength(1.8f, 3.5f)));
    public static final RegistrySupplier<Block> CRIMSON_COBBLE_SLAB = registerBlock("crimson_cobble_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.COBBLESTONE).strength(1.8f, 3.5f)));
    public static final RegistrySupplier<Block> CRIMSON_COBBLE_WALL = registerBlock("crimson_cobble_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.COBBLESTONE).strength(1.8f, 3.5f)));

    // Eldritch Limestone

    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE_PILLAR = registerBlock("eldritch_limestone_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f).sound(EldritchRealmsSounds.TUFF_BRICK_SOUNDS)));

    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE = registerBlock("eldritch_limestone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f)));
    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE_STAIRS = registerBlock("eldritch_limestone_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f)));
    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE_SLAB = registerBlock("eldritch_limestone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f)));
    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE_WALL = registerBlock("eldritch_limestone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f)));

    public static final RegistrySupplier<Block> POLISHED_ELDRITCH_LIMESTONE = registerBlock("polished_eldritch_limestone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f)));
    public static final RegistrySupplier<Block> POLISHED_ELDRITCH_LIMESTONE_STAIRS = registerBlock("polished_eldritch_limestone_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f)));
    public static final RegistrySupplier<Block> POLISHED_ELDRITCH_LIMESTONE_SLAB = registerBlock("polished_eldritch_limestone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f)));
    public static final RegistrySupplier<Block> POLISHED_ELDRITCH_LIMESTONE_WALL = registerBlock("polished_eldritch_limestone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f)));

    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE_BRICKS = registerBlock("eldritch_limestone_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f).sound(EldritchRealmsSounds.TUFF_BRICK_SOUNDS)));
    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE_BRICK_STAIRS = registerBlock("eldritch_limestone_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f).sound(EldritchRealmsSounds.TUFF_BRICK_SOUNDS)));
    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE_BRICK_SLAB = registerBlock("eldritch_limestone_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f).sound(EldritchRealmsSounds.TUFF_BRICK_SOUNDS)));
    public static final RegistrySupplier<Block> ELDRITCH_LIMESTONE_BRICK_WALL = registerBlock("eldritch_limestone_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(Blocks.TUFF).strength(2.5f, 6f).sound(EldritchRealmsSounds.TUFF_BRICK_SOUNDS)));



    // Umbral Onyx

    // Wraithstone

    // Hauntrock

    // Ebon Obsidian
    public static final RegistrySupplier<Block> EBON_OBSIDIAN = registerBlock("ebon_obsidian",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN).strength(75.0F, 2400.0F)
                    .emissiveRendering((state, reader, pos) -> true).lightLevel((state) -> 4)));
    public static final RegistrySupplier<Block> GLISTENING_EBON_OBSIDIAN = registerBlock("glistening_ebon_obsidian",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CRYING_OBSIDIAN).strength(75.0F, 2400.0F)));

    // Mystic Marble

    // Netherweave

    // Twilight Shale

    // Ghostly Gabbro

    // Enigma Basalt
    public static final RegistrySupplier<Block> ENIGMA_BASALT = registerBlock("enigma_basalt",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.BASALT).strength(3f, 8f)));
    public static final RegistrySupplier<Block> POLISHED_ENIGMA_BASALT = registerBlock("polished_enigma_basalt",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(ENIGMA_BASALT.get()).strength(3f, 8f)));

    public static final RegistrySupplier<Block> SMOOTH_ENIGMA_BASALT = registerBlock("smooth_enigma_basalt",
            () -> new Block(BlockBehaviour.Properties.copy(ENIGMA_BASALT.get()).strength(3f, 8f)));
    public static final RegistrySupplier<Block> SMOOTH_ENIGMA_BASALT_STAIRS = registerBlock("smooth_enigma_basalt_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BASALT).strength(3f, 8f)));
    public static final RegistrySupplier<Block> SMOOTH_ENIGMA_BASALT_SLAB = registerBlock("smooth_enigma_basalt_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(SMOOTH_ENIGMA_BASALT.get()).strength(3f, 8f)));
    public static final RegistrySupplier<Block> SMOOTH_ENIGMA_BASALT_WALL = registerBlock("smooth_enigma_basalt_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(SMOOTH_ENIGMA_BASALT.get()).strength(3f, 8f)));

    public static final RegistrySupplier<Block> SMOOTH_ENIGMA_BASALT_BRICKS = registerBlock("smooth_enigma_basalt_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(ENIGMA_BASALT.get()).strength(3f, 8f)));
    public static final RegistrySupplier<Block> SMOOTH_ENIGMA_BASALT_BRICK_STAIRS = registerBlock("smooth_enigma_basalt_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BASALT).strength(3f, 8f)));
    public static final RegistrySupplier<Block> SMOOTH_ENIGMA_BASALT_BRICK_SLAB = registerBlock("smooth_enigma_basalt_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(SMOOTH_ENIGMA_BASALT_BRICKS.get()).strength(3f, 8f)));
    public static final RegistrySupplier<Block> SMOOTH_ENIGMA_BASALT_BRICK_WALL = registerBlock("smooth_enigma_basalt_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(SMOOTH_ENIGMA_BASALT_BRICKS.get()).strength(3f, 8f)));

    // Silent Sandstone

    // Cryptic Chert



    //--------------------------------------------------------
    //                           Ores
    //--------------------------------------------------------

    // Nebula Lapis
    public static final RegistrySupplier<Block> VEILSTONE_NEBULATIC_LAPIS_ORE = registerBlock("veilstone_nebulatic_lapis_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(VEILSTONE.get()).strength(3f, 7f), UniformInt.of(2, 7)));
    public static final RegistrySupplier<Block> SHADOWSLATE_NEBULATIC_LAPIS_ORE = registerBlock("shadowslate_nebulatic_lapis_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(SHADOWSLATE.get()).strength(4.75f, 11f), UniformInt.of(2, 7)));

    public static final RegistrySupplier<Block> NEBULATIC_LAPIS_BLOCK = registerBlock("nebulatic_lapis_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.LAPIS_BLOCK).strength(4f)));


    // Dreadquartz
    public static final RegistrySupplier<Block> VEILSTONE_DREADQUARTZ_ORE = registerBlock("veilstone_dreadquartz_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(VEILSTONE.get()).strength(3f, 7f), UniformInt.of(0, 4)));

    public static final RegistrySupplier<Block> SHADOWSLATE_DREADQUARTZ_ORE = registerBlock("shadowslate_dreadquartz_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(SHADOWSLATE.get()).strength(4.75f, 11f), UniformInt.of(0, 5)));


    public static final RegistrySupplier<Block> DREADQUARTZ_BLOCK = registerBlock("dreadquartz_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.QUARTZ_BLOCK).strength(1.25f, 4.5f)));
    public static final RegistrySupplier<Block> DREADQUARTZ_STAIRS = registerBlock("dreadquartz_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(DREADQUARTZ_BLOCK.get())));
    public static final RegistrySupplier<Block> DREADQUARTZ_SLAB = registerBlock("dreadquartz_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(DREADQUARTZ_BLOCK.get())));
    public static final RegistrySupplier<Block> DREADQUARTZ_WALL = registerBlock("dreadquartz_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(DREADQUARTZ_BLOCK.get())));


    public static final RegistrySupplier<Block> SMOOTH_DREADQUARTZ = registerBlock("smooth_dreadquartz",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.QUARTZ_BLOCK).strength(2f, 6f)));
    public static final RegistrySupplier<Block> SMOOTH_DREADQUARTZ_STAIRS = registerBlock("smooth_dreadquartz_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(SMOOTH_DREADQUARTZ.get())));
    public static final RegistrySupplier<Block> SMOOTH_DREADQUARTZ_SLAB = registerBlock("smooth_dreadquartz_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(SMOOTH_DREADQUARTZ.get())));
    public static final RegistrySupplier<Block> SMOOTH_DREADQUARTZ_WALL = registerBlock("smooth_dreadquartz_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(SMOOTH_DREADQUARTZ.get())));


    public static final RegistrySupplier<Block> DREADQUARTZ_BRICKS = registerBlock("dreadquartz_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(DREADQUARTZ_BLOCK.get())));
    public static final RegistrySupplier<Block> DREADQUARTZ_BRICK_STAIRS = registerBlock("dreadquartz_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(DREADQUARTZ_BRICKS.get())));
    public static final RegistrySupplier<Block> DREADQUARTZ_BRICK_SLAB = registerBlock("dreadquartz_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(DREADQUARTZ_BRICKS.get())));
    public static final RegistrySupplier<Block> DREADQUARTZ_BRICK_WALL = registerBlock("dreadquartz_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(DREADQUARTZ_BRICKS.get())));


    public static final RegistrySupplier<Block> DREADQUARTZ_PILLAR = registerBlock("dreadquartz_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(DREADQUARTZ_BLOCK.get())));


    public static final RegistrySupplier<Block> CHISELED_DREADQUARTZ = registerBlock("chiseled_dreadquartz",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(DREADQUARTZ_BLOCK.get())));


    // Eclipsium
    public static final RegistrySupplier<Block> VEILSTONE_ECLIPSIUM_ORE = registerBlock("veilstone_eclipsium_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(VEILSTONE.get()).strength(3f, 7f), UniformInt.of(2, 5)));
    public static final RegistrySupplier<Block> SHADOWSLATE_ECLIPSIUM_ORE = registerBlock("shadowslate_eclipsium_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.copy(SHADOWSLATE.get()).strength(4.75f, 11f), UniformInt.of(2, 5)));
    public static final RegistrySupplier<Block> ECLIPSIUM_BLOCK = registerBlock("eclipsium_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).strength(8f)));


    // Soulspark

    // Dreadium

    // Etherealite (Stronger than Phantomite)

    // Phantomite (Stronger than Shadowsteel)

    // Shadowsteel (Stronger than Netherite)
    public static final RegistrySupplier<Block> VEILSTONE_SHADOWSTEEL_ORE = registerBlock("veilstone_shadowsteel_ore",
            () -> new Block(BlockBehaviour.Properties.copy(VEILSTONE.get()).strength(3f, 7f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_SHADOWSTEEL_ORE = registerBlock("shadowslate_shadowsteel_ore",
            () -> new Block(BlockBehaviour.Properties.copy(SHADOWSLATE.get()).strength(4.75f, 11f)));

    public static final RegistrySupplier<Block> SHADOWSTEEL_BLOCK = registerBlock("shadowsteel_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK)));

    // Voidstone

    // Mystic Crystal

    // Eldritch Essence

    // Hallowed Gold (Stronger than Iron)
    public static final RegistrySupplier<Block> VEILSTONE_HALLOW_GOLD_ORE = registerBlock("veilstone_hallow_gold_ore",
            () -> new Block(BlockBehaviour.Properties.copy(VEILSTONE.get()).strength(3f, 7f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_HALLOW_GOLD_ORE = registerBlock("shadowslate_hallow_gold_ore",
            () -> new Block(BlockBehaviour.Properties.copy(SHADOWSLATE.get()).strength(4.75f, 11f)));

    public static final RegistrySupplier<Block> HALLOW_GOLD_BLOCK = registerBlock("hallow_gold_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GOLD_BLOCK).strength(3.5f)));

    // Gantix Silver (Stronger Than E-Iron)

    // Enigmatic Iron (Stronger than Diamond)
    public static final RegistrySupplier<Block> VEILSTONE_ENIGMATIC_IRON_ORE = registerBlock("veilstone_enigmatic_iron_ore",
            () -> new Block(BlockBehaviour.Properties.copy(VEILSTONE.get()).strength(3f, 7f)));
    public static final RegistrySupplier<Block> SHADOWSLATE_ENIGMATIC_IRON_ORE = registerBlock("shadowslate_enigmatic_iron_ore",
            () -> new Block(BlockBehaviour.Properties.copy(SHADOWSLATE.get()).strength(4.75f, 11f)));

    public static final RegistrySupplier<Block> ENIGMATIC_IRON_BLOCK = registerBlock("enigmatic_iron_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));


    //--------------------------------------------------------
    //                       Wood Blocks
    //--------------------------------------------------------

    // Phontum
    public static final RegistrySupplier<Block> PHONTUM_SAPLING = registerBlock("phontum_sapling",
            () -> new SaplingBlock(new PhontumSaplingGenerator(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }

            });

    public static final RegistrySupplier<Block> PHONTUM_LOG = registerBlock("phontum_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> PHONTUM_WOOD = registerBlock("phontum_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> STRIPPED_PHONTUM_LOG = registerBlock("stripped_phontum_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> STRIPPED_PHONTUM_WOOD = registerBlock("stripped_phontum_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD).strength(2.5f, 4.5f)));

    public static final RegistrySupplier<Block> PHONTUM_PLANKS = registerBlock("phontum_planks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> PHONTUM_STAIRS = registerBlock("phontum_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.PHONTUM_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> PHONTUM_SLAB = registerBlock("phontum_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> PHONTUM_PRESSURE_PLATE = registerBlock("phontum_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.0f, 3.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> PHONTUM_BUTTON = registerBlock("phontum_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(1.5f, 2.5f),
                    BlockSetType.OAK, 20, true));
    public static final RegistrySupplier<Block> PHONTUM_DOOR = registerBlock("phontum_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> PHONTUM_TRAPDOOR = registerBlock("phontum_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> PHONTUM_FENCE = registerBlock("phontum_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> PHONTUM_FENCE_GATE = registerBlock("phontum_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), WoodType.OAK));

    public static final RegistrySupplier<Block> PHONTUM_LEAVES = registerBlock("phontum_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES).strength(0.5f).noOcclusion()));
    public static final RegistrySupplier<Block> FLOWERING_PHONTUM_LEAVES = registerBlock("flowering_phontum_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES).strength(0.5f).noOcclusion()) {
                @SuppressWarnings("deprecation")
                @Override
                public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    ItemStack itemStack = player.getItemInHand(hand);

                    // Check if the player is holding shears
                    if (itemStack.is(Items.SHEARS)) {
                        // Damage the shears
                        itemStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(hand));
                        world.playSound(null, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0f, 1.0f);

                        // Drop the Blue Petal Block
                        if (!world.isClientSide) {
                            Containers.dropItemStack(world, pos.getX(), pos.getY(), pos.getZ(),
                                    new ItemStack(EldritchRealmsBlocks.PHONTUM_PETALS.get()));
                        }

                        // Replace the Flowering Leaves with Normal Leaves
                        if (!world.isClientSide) {
                            world.setBlockAndUpdate(pos, EldritchRealmsBlocks.PHONTUM_LEAVES.get().defaultBlockState());
                        }

                        // Return success
                        return InteractionResult.SUCCESS;
                    }

                    // Default behavior for other items
                    return super.use(state, world, pos, player, hand, hit);
                }

            });

    public static final RegistrySupplier<Block> PHONTUM_PETALS = registerBlock("phontum_petals",
            () -> new PinkPetalsBlock(BlockBehaviour.Properties.copy(Blocks.PINK_PETALS)) {
                @Override
                public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
                    return world.getBlockState(pos.below()).is(EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get())
                            && super.isValidBonemealTarget(world, pos, state, isClient);
                }

                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }
            });


    // Eldem
    public static final RegistrySupplier<Block> ELDEM_SAPLING = registerBlock("eldem_sapling",
            () -> new SaplingBlock(new EldemSaplingGenerator(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }

            });

    public static final RegistrySupplier<Block> ELDEM_LOG = registerBlock("eldem_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> ELDEM_WOOD = registerBlock("eldem_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> STRIPPED_ELDEM_LOG = registerBlock("stripped_eldem_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> STRIPPED_ELDEM_WOOD = registerBlock("stripped_eldem_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD).strength(2.5f, 4.5f)));

    public static final RegistrySupplier<Block> ELDEM_PLANKS = registerBlock("eldem_planks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> ELDEM_STAIRS = registerBlock("eldem_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.PHONTUM_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> ELDEM_SLAB = registerBlock("eldem_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> ELDEM_PRESSURE_PLATE = registerBlock("eldem_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.0f, 3.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> ELDEM_BUTTON = registerBlock("eldem_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(1.5f, 2.5f),
                    BlockSetType.OAK, 20, true));
    public static final RegistrySupplier<Block> ELDEM_DOOR = registerBlock("eldem_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> ELDEM_TRAPDOOR = registerBlock("eldem_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> ELDEM_FENCE = registerBlock("eldem_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> ELDEM_FENCE_GATE = registerBlock("eldem_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), WoodType.OAK));

    public static final RegistrySupplier<Block> ELDEM_LEAVES = registerBlock("eldem_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES).strength(0.5f).noOcclusion()));

    // Umbram Oak
    public static final RegistrySupplier<Block> UMBRAM_OAK_SAPLING = registerBlock("umbram_oak_sapling",
            () -> new SaplingBlock(new UmbramOakSaplingGenerator(), BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)) {
                @Override
                public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
                    if (UmbramOakSaplingGenerator.hasFourByFourGrid(world, pos, this)) {
                        super.randomTick(state, world, pos, random);
                    }
                }

                @Override
                public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state, boolean isClient) {
                    return UmbramOakSaplingGenerator.hasFourByFourGrid(world, pos, this);
                }

                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }

            });

    public static final RegistrySupplier<Block> UMBRAM_OAK_LOG = registerBlock("umbram_oak_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LOG).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> UMBRAM_OAK_WOOD = registerBlock("umbram_oak_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> STRIPPED_UMBRAM_OAK_LOG = registerBlock("stripped_umbram_oak_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_LOG).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> STRIPPED_UMBRAM_OAK_WOOD = registerBlock("stripped_umbram_oak_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD).strength(2.5f, 4.5f)));

    public static final RegistrySupplier<Block> UMBRAM_OAK_PLANKS = registerBlock("umbram_oak_planks",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> UMBRAM_OAK_STAIRS = registerBlock("umbram_oak_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> UMBRAM_OAK_SLAB = registerBlock("umbram_oak_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> UMBRAM_OAK_PRESSURE_PLATE = registerBlock("umbram_oak_pressure_plate",
            () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING,
                    BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.0f, 3.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> UMBRAM_OAK_BUTTON = registerBlock("umbram_oak_button",
            () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(1.5f, 2.5f),
                    BlockSetType.OAK, 20, true));
    public static final RegistrySupplier<Block> UMBRAM_OAK_DOOR = registerBlock("umbram_oak_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> UMBRAM_OAK_TRAPDOOR = registerBlock("umbram_oak_trapdoor",
            () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), BlockSetType.OAK));
    public static final RegistrySupplier<Block> UMBRAM_OAK_FENCE = registerBlock("umbram_oak_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f)));
    public static final RegistrySupplier<Block> UMBRAM_OAK_FENCE_GATE = registerBlock("umbram_oak_fence_gate",
            () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.5f, 4.5f), WoodType.OAK));

    public static final RegistrySupplier<Block> UMBRAM_OAK_LEAVES = registerBlock("umbram_oak_leaves",
            () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES).strength(0.5f).noOcclusion()));



    //--------------------------------------------------------
    //                      Ground Blocks
    //--------------------------------------------------------



    // Mythral Grass
    public static final RegistrySupplier<Block> MYTHRAL_GRASS_BLOCK = registerBlock("mythral_grass_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK).strength(1.5f)) {
                private BlockState getRandomFlower(RandomSource random) {
                    Block[] flowers = new Block[]{
                            Blocks.AIR,
                            EldritchRealmsBlocks.SABLEBELL.get()
                    };

                    return flowers[random.nextInt(flowers.length)].defaultBlockState();
                }

                @Override
                public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
                        // Check if there's a solid block directly above
                        BlockState blockAbove = world.getBlockState(pos.above());
                        if (blockAbove.isRedstoneConductor(world, pos.above())) {
                            // Replace with Marred Soil after a random tick
                            world.setBlock(pos, EldritchRealmsBlocks.MARRED_SOIL.get().defaultBlockState(), 3);
                        }
                }

                @Override
                public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    ItemStack itemStack = player.getItemInHand(hand);

                    // Check if the item is bonemeal
                    if (itemStack.is(Items.BONE_MEAL)) {
                        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
                        RandomSource random = world.getRandom();
                        boolean hasMythralGrassBlockNearby = false;

                        // Check for Mythral Grass Blocks within a 2-block radius
                        for (int x = -2; x <= 2; x++) {
                            for (int z = -2; z <= 2; z++) {

                                mutablePos.set(pos.getX() + x, pos.getY(), pos.getZ() + z);

                                // Check if the block is a Mythral Grass Block
                                if (world.getBlockState(mutablePos).getBlock() == MYTHRAL_GRASS_BLOCK) {
                                    hasMythralGrassBlockNearby = true;
                                    break;
                                }
                            }
                            if (hasMythralGrassBlockNearby) break;
                        }

                        // Only proceed if there is at least one Mythral Grass Block nearby
                        if (hasMythralGrassBlockNearby) {

                            // Loop over the area again to place flowers/grass on top of Mythral Grass Blocks
                            for (int x = -2; x <= 2; x++) {

                                for (int z = -2; z <= 2; z++) {

                                    mutablePos.set(pos.getX() + x, pos.getY(), pos.getZ() + z);

                                    if (world.getBlockState(mutablePos).getBlock() == MYTHRAL_GRASS_BLOCK) {

                                        // Position to place the flower or grass
                                        BlockPos flowerPos = mutablePos.above();

                                        // Check if the block above is empty
                                        if (world.isEmptyBlock(flowerPos)) {

                                            // Random chance to place Mythral Grass, Tall Mythral Grass, or flowers
                                            if (random.nextInt(10) < 4) {

                                                // Place Mythral Grass (40% chance)
                                                world.setBlock(flowerPos, MYTHRAL_GRASS.get().defaultBlockState(), 3);

                                            } else if (random.nextInt(10) < 2) {
                                                // Check for space above before placing Tall Mythral Grass (20% chance)

                                                BlockPos flowerPosAbove = flowerPos.above(); // One block above the current flowerPos

                                                if (world.isEmptyBlock(flowerPosAbove)) {

                                                    // If space is clear, place Tall Mythral Grass
                                                    DoublePlantBlock.placeAt(world, TALL_MYTHRAL_GRASS.get().defaultBlockState(), flowerPos, Block.UPDATE_ALL);

                                                } else {

                                                    // If no space above, either place regular Mythral Grass or do nothing
                                                    if (random.nextInt(2) == 0) {
                                                        world.setBlock(flowerPos, MYTHRAL_GRASS.get().defaultBlockState(), 3);
                                                    }

                                                }
                                            } else if (random.nextInt(10) < 4) {
                                                // Place a random flower (40% chance)

                                                BlockState flowerState = getRandomFlower(random);

                                                if (flowerState != null) {
                                                    world.setBlock(flowerPos, flowerState, 3);
                                                }

                                            }
                                        }
                                    }
                                }
                            }

                            // Play the bonemeal particles and sound
                            world.levelEvent(2005, pos, 0);

                            // Consume the bonemeal
                            if (!player.isCreative()) {
                                itemStack.shrink(1);
                            }

                            return InteractionResult.SUCCESS;
                        }
                    }

                    // Check if the item is a hoe (using a tag)
                    if (itemStack.is(ItemTags.HOES)) {
                        if (!world.isClientSide) {
                            // Replace the Marred Soil with Tilled Marred Soil
                            world.setBlock(pos, EldritchRealmsBlocks.TILLED_MARRED_SOIL.get().defaultBlockState(), 3);

                            // Play a sound effect
                            world.playSound(null, pos, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0f, 1.0f);

                            // Damage the hoe
                            itemStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(hand));
                        }

                        return InteractionResult.SUCCESS;
                    }

                    return super.use(state, world, pos, player, hand, hit);
                }
            });

    public static final RegistrySupplier<Block> MYTHRAL_GRASS = registerBlock("mythral_grass",
            () -> new BushBlock(BlockBehaviour.Properties.copy(Blocks.GRASS)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }

                @Override
                public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    ItemStack itemStack = player.getItemInHand(hand);

                    // Check if the item is bonemeal
                    if (itemStack.is(Items.BONE_MEAL)) {

                        // Check if there's space above for tall grass (2 blocks total height)
                        if (world.isEmptyBlock(pos.above())) {

                            // Replace the Mythral Grass with the bottom half of Tall Mythral Grass
                            DoublePlantBlock.placeAt(world, EldritchRealmsBlocks.TALL_MYTHRAL_GRASS.get().defaultBlockState(), pos, Block.UPDATE_ALL);

                            // Consume the bonemeal
                            if (!player.isCreative()) {
                                itemStack.shrink(1);
                            }

                            // Play the bonemeal particles and sound
                            world.levelEvent(2005, pos, 0);
                            return InteractionResult.SUCCESS;

                        } else {
                            return InteractionResult.FAIL;
                        }
                    }
                    return super.use(state, world, pos, player, hand, hit);
                }
            });

    public static final RegistrySupplier<Block> TALL_MYTHRAL_GRASS = registerBlock("tall_mythral_grass",
            () -> new DoublePlantBlock(BlockBehaviour.Properties.copy(Blocks.TALL_GRASS)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    if (state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER) {
                        return super.canSurvive(state, world, pos);
                    }

                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }


            });


    // Virelume Grass
    public static final RegistrySupplier<Block> VIRELUME_GRASS_BLOCK = registerBlock("virelume_grass_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK).strength(1.5f)) {
                private BlockState getRandomFlower(RandomSource random) {
                    Block[] flowers = new Block[]{
                            Blocks.AIR,
                            EldritchRealmsBlocks.SABLEBELL.get()
                    };

                    return flowers[random.nextInt(flowers.length)].defaultBlockState();
                }

                @Override
                public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
                        // Check if there's a solid block directly above
                        BlockState blockAbove = world.getBlockState(pos.above());
                        if (blockAbove.isRedstoneConductor(world, pos.above())) {
                            // Replace with Marred Soil after a random tick
                            world.setBlock(pos, EldritchRealmsBlocks.MARRED_SOIL.get().defaultBlockState(), 3);
                        }
                }

                @Override
                public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    ItemStack itemStack = player.getItemInHand(hand);

                    // Check if the item is bonemeal
                    if (itemStack.is(Items.BONE_MEAL)) {
                        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
                        RandomSource random = world.getRandom();
                        boolean hasVirelumeGrassBlockNearby = false;

                        // Check for Virelume Grass Blocks within a 2-block radius
                        for (int x = -2; x <= 2; x++) {
                            for (int z = -2; z <= 2; z++) {

                                mutablePos.set(pos.getX() + x, pos.getY(), pos.getZ() + z);

                                // Check if the block is a Virelume Grass Block
                                if (world.getBlockState(mutablePos).getBlock() == VIRELUME_GRASS_BLOCK) {
                                    hasVirelumeGrassBlockNearby = true;
                                    break;
                                }
                            }
                            if (hasVirelumeGrassBlockNearby) break;
                        }

                        // Only proceed if there is at least one Virelume Grass Block nearby
                        if (hasVirelumeGrassBlockNearby) {

                            // Loop over the area again to place flowers/grass on top of Virelume Grass Blocks
                            for (int x = -2; x <= 2; x++) {

                                for (int z = -2; z <= 2; z++) {

                                    mutablePos.set(pos.getX() + x, pos.getY(), pos.getZ() + z);

                                    if (world.getBlockState(mutablePos).getBlock() == VIRELUME_GRASS_BLOCK) {

                                        // Position to place the flower or grass
                                        BlockPos flowerPos = mutablePos.above();

                                        // Check if the block above is empty
                                        if (world.isEmptyBlock(flowerPos)) {

                                            // Random chance to place Virelume Grass, Tall Virelume Grass, or flowers
                                            if (random.nextInt(10) < 4) {

                                                // Place Virelume Grass (40% chance)
                                                world.setBlock(flowerPos, VIRELUME_GRASS.get().defaultBlockState(), 3);

                                            } else if (random.nextInt(10) < 2) {
                                                // Check for space above before placing Tall Virelume Grass (20% chance)

                                                BlockPos flowerPosAbove = flowerPos.above(); // One block above the current flowerPos

                                                if (world.isEmptyBlock(flowerPosAbove)) {

                                                    // If space is clear, place Tall Virelume Grass
                                                    DoublePlantBlock.placeAt(world, TALL_VIRELUME_GRASS.get().defaultBlockState(), flowerPos, Block.UPDATE_ALL);

                                                } else {

                                                    // If no space above, either place regular Virelume Grass or do nothing
                                                    if (random.nextInt(2) == 0) {
                                                        world.setBlock(flowerPos, VIRELUME_GRASS.get().defaultBlockState(), 3);
                                                    }

                                                }
                                            } else if (random.nextInt(10) < 4) {
                                                // Place a random flower (40% chance)

                                                BlockState flowerState = getRandomFlower(random);

                                                if (flowerState != null) {
                                                    world.setBlock(flowerPos, flowerState, 3);
                                                }

                                            }
                                        }
                                    }
                                }
                            }

                            // Play the bonemeal particles and sound
                            world.levelEvent(2005, pos, 0);

                            // Consume the bonemeal
                            if (!player.isCreative()) {
                                itemStack.shrink(1);
                            }

                            return InteractionResult.SUCCESS;
                        }
                    }

                    // Check if the item is a hoe (using a tag)
                    if (itemStack.is(ItemTags.HOES)) {
                        if (!world.isClientSide) {
                            // Replace the Marred Soil with Tilled Marred Soil
                            world.setBlock(pos, EldritchRealmsBlocks.TILLED_MARRED_SOIL.get().defaultBlockState(), 3);

                            // Play a sound effect
                            world.playSound(null, pos, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0f, 1.0f);

                            // Damage the hoe
                            itemStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(hand));
                        }

                        return InteractionResult.SUCCESS;
                    }

                    return super.use(state, world, pos, player, hand, hit);
                }
            });

    public static final RegistrySupplier<Block> VIRELUME_GRASS = registerBlock("virelume_grass",
            () -> new BushBlock(BlockBehaviour.Properties.copy(Blocks.GRASS)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }

                @Override
                public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    ItemStack itemStack = player.getItemInHand(hand);

                    // Check if the item is bonemeal
                    if (itemStack.is(Items.BONE_MEAL)) {

                        // Check if there's space above for tall grass (2 blocks total height)
                        if (world.isEmptyBlock(pos.above())) {

                            // Replace the Virelume Grass with the bottom half of Tall Mythral Grass
                            DoublePlantBlock.placeAt(world, EldritchRealmsBlocks.TALL_VIRELUME_GRASS.get().defaultBlockState(), pos, Block.UPDATE_ALL);

                            // Consume the bonemeal
                            if (!player.isCreative()) {
                                itemStack.shrink(1);
                            }

                            // Play the bonemeal particles and sound
                            world.levelEvent(2005, pos, 0);
                            return InteractionResult.SUCCESS;

                        } else {
                            return InteractionResult.FAIL;
                        }
                    }
                    return super.use(state, world, pos, player, hand, hit);
                }
            });

    public static final RegistrySupplier<Block> TALL_VIRELUME_GRASS = registerBlock("tall_virelume_grass",
            () -> new DoublePlantBlock(BlockBehaviour.Properties.copy(Blocks.TALL_GRASS)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    if (state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER) {
                        return super.canSurvive(state, world, pos);
                    }

                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }


            });


    // Nocturb Grass
    public static final RegistrySupplier<Block> NOCTURB_GRASS_BLOCK = registerBlock("nocturb_grass_block",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK).strength(1.5f)) {
                private BlockState getRandomFlower(RandomSource random) {
                    Block[] flowers = new Block[]{
                            Blocks.AIR,
                            EldritchRealmsBlocks.SABLEBELL.get(),
                            EldritchRealmsBlocks.PHONTUM_PETALS.get()
                    };

                    return flowers[random.nextInt(flowers.length)].defaultBlockState();
                }

                @Override
                public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
                        // Check if there's a solid block directly above
                        BlockState blockAbove = world.getBlockState(pos.above());
                        if (blockAbove.isRedstoneConductor(world, pos.above())) {
                            // Replace with Marred Soil after a random tick
                            world.setBlock(pos, EldritchRealmsBlocks.MARRED_SOIL.get().defaultBlockState(), 3);
                        }
                }

                @Override
                public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    ItemStack itemStack = player.getItemInHand(hand);

                    // Check if the item is bonemeal
                    if (itemStack.is(Items.BONE_MEAL)) {
                        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
                        RandomSource random = world.getRandom();
                        boolean hasNocturbGrassBlockNearby = false;

                        // Check for Nocturb Grass Blocks within a 2-block radius
                        for (int x = -2; x <= 2; x++) {
                            for (int z = -2; z <= 2; z++) {

                                mutablePos.set(pos.getX() + x, pos.getY(), pos.getZ() + z);

                                // Check if the block is a Nocturb Grass Block
                                if (world.getBlockState(mutablePos).getBlock() == NOCTURB_GRASS_BLOCK) {
                                    hasNocturbGrassBlockNearby = true;
                                    break;
                                }
                            }
                            if (hasNocturbGrassBlockNearby) break;
                        }

                        // Only proceed if there is at least one Nocturb Grass Block nearby
                        if (hasNocturbGrassBlockNearby) {

                            // Loop over the area again to place flowers/grass on top of Nocturb Grass Blocks
                            for (int x = -2; x <= 2; x++) {

                                for (int z = -2; z <= 2; z++) {

                                    mutablePos.set(pos.getX() + x, pos.getY(), pos.getZ() + z);

                                    if (world.getBlockState(mutablePos).getBlock() == NOCTURB_GRASS_BLOCK) {

                                        // Position to place the flower or grass
                                        BlockPos flowerPos = mutablePos.above();

                                        // Check if the block above is empty
                                        if (world.isEmptyBlock(flowerPos)) {

                                            // Random chance to place Nocturb Grass, Tall Nocturb Grass, or flowers
                                            if (random.nextInt(10) < 4) {

                                                // Place Nocturb Grass (40% chance)
                                                world.setBlock(flowerPos, NOCTURB_GRASS.get().defaultBlockState(), 3);

                                            } else if (random.nextInt(10) < 2) {
                                                // Check for space above before placing Tall Nocturb Grass (20% chance)

                                                BlockPos flowerPosAbove = flowerPos.above(); // One block above the current flowerPos

                                                if (world.isEmptyBlock(flowerPosAbove)) {

                                                    // If space is clear, place Tall Nocturb Grass
                                                    DoublePlantBlock.placeAt(world, TALL_NOCTURB_GRASS.get().defaultBlockState(), flowerPos, Block.UPDATE_ALL);

                                                } else {

                                                    // If no space above, either place regular Nocturb Grass or do nothing
                                                    if (random.nextInt(2) == 0) {
                                                        world.setBlock(flowerPos, NOCTURB_GRASS.get().defaultBlockState(), 3);
                                                    }

                                                }
                                            } else if (random.nextInt(10) < 4) {
                                                // Place a random flower (40% chance)

                                                BlockState flowerState = getRandomFlower(random);

                                                if (flowerState != null) {
                                                    world.setBlock(flowerPos, flowerState, 3);
                                                }

                                            }
                                        }
                                    }
                                }
                            }

                            // Play the bonemeal particles and sound
                            world.levelEvent(2005, pos, 0);

                            // Consume the bonemeal
                            if (!player.isCreative()) {
                                itemStack.shrink(1);
                            }

                            return InteractionResult.SUCCESS;
                        }
                    }

                    // Check if the item is a hoe (using a tag)
                    if (itemStack.is(ItemTags.HOES)) {
                        if (!world.isClientSide) {
                            // Replace the Marred Soil with Tilled Marred Soil
                            world.setBlock(pos, EldritchRealmsBlocks.TILLED_MARRED_SOIL.get().defaultBlockState(), 3);

                            // Play a sound effect
                            world.playSound(null, pos, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0f, 1.0f);

                            // Damage the hoe
                            itemStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(hand));
                        }

                        return InteractionResult.SUCCESS;
                    }

                    return super.use(state, world, pos, player, hand, hit);
                }
            });

    public static final RegistrySupplier<Block> NOCTURB_GRASS = registerBlock("nocturb_grass",
            () -> new BushBlock(BlockBehaviour.Properties.copy(Blocks.GRASS)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }

                @Override
                public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    ItemStack itemStack = player.getItemInHand(hand);

                    // Check if the item is bonemeal
                    if (itemStack.is(Items.BONE_MEAL)) {

                        // Check if there's space above for tall grass (2 blocks total height)
                        if (world.isEmptyBlock(pos.above())) {

                            // Replace the Nocturb Grass with the bottom half of Tall Mythral Grass
                            DoublePlantBlock.placeAt(world, EldritchRealmsBlocks.TALL_NOCTURB_GRASS.get().defaultBlockState(), pos, Block.UPDATE_ALL);

                            // Consume the bonemeal
                            if (!player.isCreative()) {
                                itemStack.shrink(1);
                            }

                            // Play the bonemeal particles and sound
                            world.levelEvent(2005, pos, 0);
                            return InteractionResult.SUCCESS;

                        } else {
                            return InteractionResult.FAIL;
                        }
                    }
                    return super.use(state, world, pos, player, hand, hit);
                }
            });

    public static final RegistrySupplier<Block> TALL_NOCTURB_GRASS = registerBlock("tall_nocturb_grass",
            () -> new DoublePlantBlock(BlockBehaviour.Properties.copy(Blocks.TALL_GRASS)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    if (state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER) {
                        return super.canSurvive(state, world, pos);
                    }

                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }


            });




    // Liquid Blocks //
    public static final RegistrySupplier<EerieWaterBlock> EERIE_WATER = registerBlockWithoutItem(
            "eerie_water",
            () -> new EerieWaterBlock(
                    EldritchRealmsFluids.STILL_EERIE_WATER,
                    BlockBehaviour.Properties.copy(Blocks.WATER)
            )
    );



    //    Flowers    //
    public static final RegistrySupplier<Block> SABLEBELL = registerBlock("sablebell",
            () -> new FlowerBlock(MobEffects.DIG_SLOWDOWN, 10, BlockBehaviour.Properties.copy(Blocks.POPPY)) {
                @Override
                public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                    BlockState blockState = world.getBlockState(pos.below());

                    return blockState.is(EldritchRealmsTags.Blocks.ELDRITCH_TOP_GROUND_BLOCKS);
                }
            });


    // Marred Soil
    public static final RegistrySupplier<Block> MARRED_SOIL = registerBlock("marred_soil",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.DIRT).strength(1f)) {
                @Override
                public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
                    ItemStack itemStack = player.getItemInHand(hand);

                    // Check if the item is a hoe (using a tag)
                    if (itemStack.is(ItemTags.HOES)) {
                        if (!world.isClientSide) {
                            // Replace the Marred Soil with Tilled Marred Soil
                            world.setBlock(pos, EldritchRealmsBlocks.TILLED_MARRED_SOIL.get().defaultBlockState(), 3);

                            // Play a sound effect
                            world.playSound(null, pos, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1.0f, 1.0f);

                            // Damage the hoe
                            itemStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(hand));
                        }

                        return InteractionResult.SUCCESS;
                    }

                    return super.use(state, world, pos, player, hand, hit);
                }

                @Override
                public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
                    // Check if there's a solid block directly above
                    BlockState blockAbove = world.getBlockState(pos.above());
                    if (blockAbove.isRedstoneConductor(world, pos.above())) {
                        // Do nothing if a solid block is above
                        return;
                    }

                    // Check if any adjacent block is a Mythral Grass Block
                    for (Direction direction : Direction.values()) {
                        BlockState adjacentState = world.getBlockState(pos.relative(direction));
                        if (adjacentState.is(EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get())) {
                            // Replace with Mythral Grass after a random tick
                            world.setBlock(pos, EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get().defaultBlockState(), 3);
                            break;
                        } else if (adjacentState.is(EldritchRealmsBlocks.VIRELUME_GRASS_BLOCK.get())) {
                            // Replace with Virelume Grass after a random tick
                            world.setBlock(pos, EldritchRealmsBlocks.VIRELUME_GRASS_BLOCK.get().defaultBlockState(), 3);
                            break;
                        } else if (adjacentState.is(EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get())) {
                            // Replace with Nocturb Grass after a random tick
                            world.setBlock(pos, EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get().defaultBlockState(), 3);
                            break;
                        }
                    }
                }

                @Override
                public boolean isRandomlyTicking(BlockState state) {
                    return true; // Enable random tick behavior
                }
            });

    public static final RegistrySupplier<Block> TILLED_MARRED_SOIL = registerBlock("tilled_marred_soil",
            () -> new DirtPathBlock(BlockBehaviour.Properties.copy(Blocks.FARMLAND).strength(1.2f)) {
                @Override
                public void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
                }

                public static void setToMarredSoil(@Nullable Entity entity, BlockState state, Level world, BlockPos pos) {
                    BlockState blockState = pushEntitiesUp(state, EldritchRealmsBlocks.MARRED_SOIL.get().defaultBlockState(), world, pos);
                    world.setBlockAndUpdate(pos, blockState);
                    world.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(entity, blockState));
                }

                @Override
                public void fallOn(Level world, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
                    if (!world.isClientSide
                            && world.random.nextFloat() < fallDistance - 0.5F
                            && entity instanceof LivingEntity
                            && (entity instanceof Player || world.getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING))
                            && entity.getBbWidth() * entity.getBbWidth() * entity.getBbHeight() > 0.512F) {
                        setToMarredSoil(entity, state, world, pos);
                    }

                    super.fallOn(world, state, pos, entity, fallDistance);
                }
            });


    // Eerie Gravel
    public static final RegistrySupplier<Block> EERIE_GRAVEL = registerBlock("eerie_gravel",
            () -> new GravelBlock(BlockBehaviour.Properties.copy(Blocks.GRAVEL).strength(1f)));

    // Astral Sand
    public static final RegistrySupplier<Block> ASTRAL_SAND = registerBlock("astral_sand",
            () -> new SandBlock(0, BlockBehaviour.Properties.copy(Blocks.SAND)));

    public static final RegistrySupplier<Block> ASTRAL_SANDSTONE = registerBlock("astral_sandstone",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SANDSTONE).strength(1f)));

    public static final RegistrySupplier<Block> ASTRAL_SANDSTONE_STAIRS = registerBlock("astral_sandstone_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get().defaultBlockState(), BlockBehaviour.Properties.copy(ASTRAL_SANDSTONE.get())));

    public static final RegistrySupplier<Block> ASTRAL_SANDSTONE_SLAB = registerBlock("astral_sandstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(ASTRAL_SANDSTONE.get())));

    public static final RegistrySupplier<Block> ASTRAL_SANDSTONE_WALL = registerBlock("astral_sandstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(ASTRAL_SANDSTONE.get())));

    public static final RegistrySupplier<Block> ASTRAL_SANDSTONE_BRICKS = registerBlock("astral_sandstone_bricks",
            () -> new Block(BlockBehaviour.Properties.copy(ASTRAL_SANDSTONE.get())));

    public static final RegistrySupplier<Block> ASTRAL_SANDSTONE_BRICK_STAIRS = registerBlock("astral_sandstone_brick_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get().defaultBlockState(), BlockBehaviour.Properties.copy(ASTRAL_SANDSTONE_BRICKS.get())));

    public static final RegistrySupplier<Block> ASTRAL_SANDSTONE_BRICK_SLAB = registerBlock("astral_sandstone_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(ASTRAL_SANDSTONE_BRICKS.get())));

    public static final RegistrySupplier<Block> ASTRAL_SANDSTONE_BRICK_WALL = registerBlock("astral_sandstone_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(ASTRAL_SANDSTONE_BRICKS.get())));

    public static final RegistrySupplier<Block> SMOOTH_ASTRAL_SANDSTONE = registerBlock("smooth_astral_sandstone",
            () -> new Block(BlockBehaviour.Properties.copy(ASTRAL_SANDSTONE.get())));

    public static final RegistrySupplier<Block> SMOOTH_ASTRAL_SANDSTONE_STAIRS = registerBlock("smooth_astral_sandstone_stairs",
            () -> new StairBlock(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get().defaultBlockState(), BlockBehaviour.Properties.copy(SMOOTH_ASTRAL_SANDSTONE.get()).strength(2f, 6f)));

    public static final RegistrySupplier<Block> SMOOTH_ASTRAL_SANDSTONE_SLAB = registerBlock("smooth_astral_sandstone_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(SMOOTH_ASTRAL_SANDSTONE.get())));

    public static final RegistrySupplier<Block> SMOOTH_ASTRAL_SANDSTONE_WALL = registerBlock("smooth_astral_sandstone_wall",
            () -> new WallBlock(BlockBehaviour.Properties.copy(SMOOTH_ASTRAL_SANDSTONE.get())));



    //--------------------------------------------------------
    //                    Functional Blocks
    //--------------------------------------------------------

    // Nebulatic Enchanting Table

    // Ebonic Smithing Table


    //--------------------------------------------------------
    //                         Crops
    //--------------------------------------------------------

    public static final RegistrySupplier<Block> ALK_WHEAT =
            registerBlockWithoutItem("alk_wheat",
                    () -> new AlkWheatCropBlock(BlockBehaviour.Properties.copy(Blocks.WHEAT)) {
                        @Override
                        public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
                            BlockState blockState = world.getBlockState(pos.below());
                            return blockState.is(
                                    EldritchRealmsTags.Blocks.ELDRITCH_CROPS_CAN_PLACE_ON
                            );
                        }
                    });


    private static <T extends Block> RegistrySupplier<T> registerBlock(
            String name, Supplier<T> block) {

        RegistrySupplier<T> registeredBlock =
                EldritchRealmsRegistries.BLOCKS.register(name, block);

        registerBlockItem(name, registeredBlock);

        return registeredBlock;
    }

    private static RegistrySupplier<Item> registerBlockItem(
            String name, Supplier<? extends Block> block) {

        return EldritchRealmsRegistries.ITEMS.register(
                name,
                () -> new BlockItem(
                        block.get(),
                        new Item.Properties()
                )
        );
    }

    private static <T extends Block> RegistrySupplier<T> registerBlockWithoutItem(
            String name, Supplier<T> block) {

        return EldritchRealmsRegistries.BLOCKS.register(name, block);
    }


    public static void registerBlocks() {
        EldritchRealms.LOGGER.info("Registering Blocks for " + EldritchRealms.MOD_ID);
    }
}
