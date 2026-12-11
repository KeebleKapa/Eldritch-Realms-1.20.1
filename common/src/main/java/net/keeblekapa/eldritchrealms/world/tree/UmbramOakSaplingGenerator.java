package net.keeblekapa.eldritchrealms.world.tree;

import net.keeblekapa.eldritchrealms.world.EldritchRealmsConfiguredFeatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.jetbrains.annotations.Nullable;

public class UmbramOakSaplingGenerator extends AbstractTreeGrower {
    private static final int SAPLING_GRID_SIZE = 4;

    @Nullable
    @Override
    protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource random, boolean bees) {
        return EldritchRealmsConfiguredFeatures.UMBRAM_OAK_KEY;
    }

    @Override
    public boolean growTree(ServerLevel world,
                            ChunkGenerator chunkGenerator,
                            BlockPos pos,
                            BlockState state,
                            RandomSource random) {
        BlockPos gridOrigin = findFourByFourGrid(world, pos, state.getBlock());
        if (gridOrigin == null) {
            return false;
        }

        Holder<ConfiguredFeature<?, ?>> tree = world.registryAccess()
                .registryOrThrow(Registries.CONFIGURED_FEATURE)
                .getHolder(EldritchRealmsConfiguredFeatures.UMBRAM_OAK_KEY)
                .orElse(null);
        if (tree == null) {
            return false;
        }

        BlockState[][] originalStates = new BlockState[SAPLING_GRID_SIZE][SAPLING_GRID_SIZE];
        BlockState[][] replacementStates = new BlockState[SAPLING_GRID_SIZE][SAPLING_GRID_SIZE];

        for (int x = 0; x < SAPLING_GRID_SIZE; x++) {
            for (int z = 0; z < SAPLING_GRID_SIZE; z++) {
                BlockPos saplingPos = gridOrigin.offset(x, 0, z);
                originalStates[x][z] = world.getBlockState(saplingPos);
                replacementStates[x][z] = world.getFluidState(saplingPos).createLegacyBlock();
                world.setBlock(saplingPos, replacementStates[x][z], Block.UPDATE_INVISIBLE);
            }
        }

        BlockPos treeOrigin = gridOrigin.offset(1, 0, 1);
        if (tree.value().place(world, chunkGenerator, random, treeOrigin)) {
            for (int x = 0; x < SAPLING_GRID_SIZE; x++) {
                for (int z = 0; z < SAPLING_GRID_SIZE; z++) {
                    BlockPos saplingPos = gridOrigin.offset(x, 0, z);
                    if (world.getBlockState(saplingPos).equals(replacementStates[x][z])) {
                        world.sendBlockUpdated(saplingPos, originalStates[x][z], replacementStates[x][z], Block.UPDATE_CLIENTS);
                    }
                }
            }
            return true;
        }

        for (int x = 0; x < SAPLING_GRID_SIZE; x++) {
            for (int z = 0; z < SAPLING_GRID_SIZE; z++) {
                world.setBlock(gridOrigin.offset(x, 0, z), originalStates[x][z], Block.UPDATE_INVISIBLE);
            }
        }
        return false;
    }

    public static boolean hasFourByFourGrid(LevelReader world, BlockPos pos, Block sapling) {
        return findFourByFourGrid(world, pos, sapling) != null;
    }

    @Nullable
    private static BlockPos findFourByFourGrid(LevelReader world, BlockPos pos, Block sapling) {
        for (int originOffsetX = 0; originOffsetX < SAPLING_GRID_SIZE; originOffsetX++) {
            for (int originOffsetZ = 0; originOffsetZ < SAPLING_GRID_SIZE; originOffsetZ++) {
                BlockPos origin = pos.offset(-originOffsetX, 0, -originOffsetZ);
                if (isCompleteGrid(world, origin, sapling)) {
                    return origin;
                }
            }
        }
        return null;
    }

    private static boolean isCompleteGrid(LevelReader world, BlockPos origin, Block sapling) {
        for (int x = 0; x < SAPLING_GRID_SIZE; x++) {
            for (int z = 0; z < SAPLING_GRID_SIZE; z++) {
                if (!world.getBlockState(origin.offset(x, 0, z)).is(sapling)) {
                    return false;
                }
            }
        }
        return true;
    }

}
