package net.keeblekapa.eldritchrealms.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsFluids;
import net.keeblekapa.eldritchrealms.util.EldritchRealmsTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.Fluid;

import java.util.concurrent.CompletableFuture;

public class EldritchRealmsFluidTagProvider extends FabricTagProvider.FluidTagProvider {
    public EldritchRealmsFluidTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        this.getOrCreateTagBuilder(EldritchRealmsTags.Fluids.EERIE_WATER)
                .add(EldritchRealmsFluids.STILL_EERIE_WATER.get())
                .add(EldritchRealmsFluids.FLOWING_EERIE_WATER.get());

        this.getOrCreateTagBuilder(FluidTags.WATER)
                .addTag(EldritchRealmsTags.Fluids.EERIE_WATER);
    }
}
