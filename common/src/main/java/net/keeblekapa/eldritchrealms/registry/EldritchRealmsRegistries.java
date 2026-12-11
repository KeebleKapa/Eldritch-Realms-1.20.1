
package net.keeblekapa.eldritchrealms.registry;

import dev.architectury.registry.registries.DeferredRegister;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.material.Fluid;

public final class EldritchRealmsRegistries {

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(
                    EldritchRealms.MOD_ID, Registries.FLUID);

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(
                    EldritchRealms.MOD_ID, Registries.BLOCK);

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(
                    EldritchRealms.MOD_ID, Registries.ITEM);

    public static final DeferredRegister<CreativeModeTab> ITEM_GROUPS =
            DeferredRegister.create(
                    EldritchRealms.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(
                    EldritchRealms.MOD_ID, Registries.BLOCK_ENTITY_TYPE);

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(
                    EldritchRealms.MOD_ID, Registries.ENTITY_TYPE);

    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(
                    EldritchRealms.MOD_ID, Registries.SOUND_EVENT);

    public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACERS =
            DeferredRegister.create(
                    EldritchRealms.MOD_ID,
                    Registries.TRUNK_PLACER_TYPE
            );

    private EldritchRealmsRegistries() {
    }

    public static void register() {
        SOUNDS.register();
        FLUIDS.register();
        BLOCKS.register();
        ITEMS.register();
        BLOCK_ENTITIES.register();
        ENTITIES.register();
        ITEM_GROUPS.register();
        TRUNK_PLACERS.register();
    }
}
