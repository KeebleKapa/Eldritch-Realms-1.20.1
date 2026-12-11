package net.keeblekapa.eldritchrealms.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import dev.architectury.core.block.ArchitecturyLiquidBlock;
import java.util.function.Supplier;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.phys.Vec3;

public class EerieWaterBlock extends ArchitecturyLiquidBlock {
    public EerieWaterBlock(Supplier<? extends FlowingFluid> fluid, Properties settings) {
        super(fluid, settings);
    }

    @Override
    public void entityInside(
            BlockState state,
            Level world,
            BlockPos pos,
            Entity entity
    ) {
        entity.makeStuckInBlock(
                state,
                new Vec3(
                        0.94D,
                        0.98D,
                        0.94D
                )
        );

        super.entityInside(state, world, pos, entity);
    }
}
