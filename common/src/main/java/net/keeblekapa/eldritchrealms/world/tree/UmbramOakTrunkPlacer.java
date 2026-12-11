package net.keeblekapa.eldritchrealms.world.tree;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class UmbramOakTrunkPlacer extends TrunkPlacer {
    public static final Codec<UmbramOakTrunkPlacer> CODEC = RecordCodecBuilder.create(instance ->
            trunkPlacerParts(instance).apply(instance, UmbramOakTrunkPlacer::new));

    public UmbramOakTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) {
        super(baseHeight, firstRandomHeight, secondRandomHeight);
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return EldritchRealmsTrunkPlacerTypes.UMBRAM_OAK_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader world,
                                                  BiConsumer<BlockPos, BlockState> replacer,
                                                  RandomSource random,
                                                  int height,
                                                  BlockPos startPos,
                                                  TreeConfiguration config) {
        setDirtUnderTrunk(world, replacer, random, startPos, config);

        Direction bendDirection = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        int bendStart = Math.max(3, height - 2 - random.nextInt(2));
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

        for (int y = 0; y < height; y++) {
            int bendOffset = y >= bendStart ? 1 : 0;
            BlockPos corner = startPos.relative(bendDirection, bendOffset);
            placeTrunkLayer(world, replacer, random, mutable, config, corner, y);
        }

        List<FoliagePlacer.FoliageAttachment> foliageNodes = new ArrayList<>();
        BlockPos topCorner = startPos.relative(bendDirection, 1);
        foliageNodes.add(new FoliagePlacer.FoliageAttachment(topCorner.offset(1, height, 1), 1, true));

        List<Direction> availableDirections = new ArrayList<>(List.of(
                Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST));
        int branchCount = 2 + random.nextInt(3);

        for (int branchIndex = 0; branchIndex < branchCount; branchIndex++) {
            Direction direction = availableDirections.remove(random.nextInt(availableDirections.size()));
            int branchY = Math.max(2, height - 4 + random.nextInt(3));
            int bendOffset = branchY >= bendStart ? 1 : 0;
            BlockPos trunkCorner = startPos.relative(bendDirection, bendOffset);
            BlockPos.MutableBlockPos branchPos = branchStart(trunkCorner, branchY, direction, random);
            int branchLength = 2 + random.nextInt(2);

            for (int step = 0; step < branchLength; step++) {
                branchPos.move(direction);
                placeLog(world, replacer, random, branchPos, config,
                        state -> state.trySetValue(RotatedPillarBlock.AXIS, direction.getAxis()));
            }

            if (random.nextBoolean()) {
                branchPos.move(Direction.UP);
                placeLog(world, replacer, random, branchPos, config);
            }

            foliageNodes.add(new FoliagePlacer.FoliageAttachment(branchPos.above().immutable(), 0, false));
        }

        return foliageNodes;
    }

    private static void setDirtUnderTrunk(LevelSimulatedReader world,
                                           BiConsumer<BlockPos, BlockState> replacer,
                                           RandomSource random,
                                           BlockPos startPos,
                                           TreeConfiguration config) {
        setDirtAt(world, replacer, random, startPos.below(), config);
        setDirtAt(world, replacer, random, startPos.below().east(), config);
        setDirtAt(world, replacer, random, startPos.below().south(), config);
        setDirtAt(world, replacer, random, startPos.below().south().east(), config);
    }

    private void placeTrunkLayer(LevelSimulatedReader world,
                                 BiConsumer<BlockPos, BlockState> replacer,
                                 RandomSource random,
                                 BlockPos.MutableBlockPos mutable,
                                 TreeConfiguration config,
                                 BlockPos corner,
                                 int y) {
        placeLogIfFree(world, replacer, random, mutable.setWithOffset(corner, 0, y, 0), config);
        placeLogIfFree(world, replacer, random, mutable.setWithOffset(corner, 1, y, 0), config);
        placeLogIfFree(world, replacer, random, mutable.setWithOffset(corner, 0, y, 1), config);
        placeLogIfFree(world, replacer, random, mutable.setWithOffset(corner, 1, y, 1), config);
    }

    private static BlockPos.MutableBlockPos branchStart(BlockPos trunkCorner,
                                                 int y,
                                                 Direction direction,
                                                 RandomSource random) {
        int x = trunkCorner.getX();
        int z = trunkCorner.getZ();

        if (direction == Direction.EAST) {
            x++;
            z += random.nextInt(2);
        } else if (direction == Direction.WEST) {
            z += random.nextInt(2);
        } else if (direction == Direction.SOUTH) {
            x += random.nextInt(2);
            z++;
        } else {
            x += random.nextInt(2);
        }

        return new BlockPos.MutableBlockPos(x, trunkCorner.getY() + y, z);
    }
}
