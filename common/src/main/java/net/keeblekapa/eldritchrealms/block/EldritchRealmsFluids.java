package net.keeblekapa.eldritchrealms.block;

import dev.architectury.core.fluid.ArchitecturyFluidAttributes;
import dev.architectury.core.fluid.SimpleArchitecturyFluidAttributes;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.block.custom.EerieWaterFluid;
import net.keeblekapa.eldritchrealms.item.EldritchRealmsItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

public class EldritchRealmsFluids {
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(EldritchRealms.MOD_ID, Registries.FLUID);

    public static final ArchitecturyFluidAttributes EERIE_WATER_ATTRIBUTES = SimpleArchitecturyFluidAttributes.ofSupplier(
                    () -> EldritchRealmsFluids.FLOWING_EERIE_WATER,
                    () -> EldritchRealmsFluids.STILL_EERIE_WATER
            )
            .blockSupplier(() -> EldritchRealmsBlocks.EERIE_WATER)
            .bucketItemSupplier(() -> EldritchRealmsItems.EERIE_WATER_BUCKET)
            .sourceTexture(new ResourceLocation(EldritchRealms.MOD_ID, "block/eerie_water_still"))
            .flowingTexture(new ResourceLocation(EldritchRealms.MOD_ID, "block/eerie_water_flow"))
            .overlayTexture(new ResourceLocation(EldritchRealms.MOD_ID, "block/eerie_water_overlay"))
            .color(0xFFFFFFFF);

    public static final RegistrySupplier<FlowingFluid> STILL_EERIE_WATER = FLUIDS.register(
            "eerie_water",
            () -> new EerieWaterFluid.Still(EERIE_WATER_ATTRIBUTES)
    );

    public static final RegistrySupplier<FlowingFluid> FLOWING_EERIE_WATER = FLUIDS.register(
            "flowing_eerie_water",
            () -> new EerieWaterFluid.Flowing(EERIE_WATER_ATTRIBUTES)
    );

    public static void registerFluids() {
        FLUIDS.register();
        EldritchRealms.LOGGER.info("Registering fluids for " + EldritchRealms.MOD_ID);
    }
}