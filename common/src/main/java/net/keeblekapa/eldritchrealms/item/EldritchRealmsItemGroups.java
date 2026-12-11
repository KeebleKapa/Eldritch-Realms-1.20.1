package net.keeblekapa.eldritchrealms.item;

import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.RegistrySupplier;
import net.keeblekapa.eldritchrealms.registry.EldritchRealmsRegistries;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class EldritchRealmsItemGroups {

    public static final RegistrySupplier<CreativeModeTab> ELDRITCH_REALMS_BUILDING_BLOCKS = EldritchRealmsRegistries.ITEM_GROUPS.register("eldritch_realms_building_blocks", () -> CreativeTabRegistry.create(builder -> builder.title(Component.translatable("itemgroup.eldritch_realms_building_blocks"))
                    .icon(() -> new ItemStack(EldritchRealmsBlocks.COBBLED_VEILSTONE.get())).displayItems((displayContext, entries) -> {
                        // Blocks


                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get());
                        entries.accept(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get());
                        entries.accept(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_FENCE.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_FENCE_GATE.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_DOOR.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_TRAPDOOR.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_PRESSURE_PLATE.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_BUTTON.get());


                        entries.accept(EldritchRealmsBlocks.PHONTUM_LOG.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_WOOD.get());
                        entries.accept(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get());
                        entries.accept(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_PLANKS.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_FENCE.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_FENCE_GATE.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_DOOR.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_TRAPDOOR.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_PRESSURE_PLATE.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_BUTTON.get());


                        entries.accept(EldritchRealmsBlocks.ELDEM_LOG.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_WOOD.get());
                        entries.accept(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get());
                        entries.accept(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_PLANKS.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_FENCE.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_FENCE_GATE.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_DOOR.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_TRAPDOOR.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_PRESSURE_PLATE.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_BUTTON.get());


                        entries.accept(EldritchRealmsBlocks.VEILSTONE.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.COBBLED_VEILSTONE.get());
                        entries.accept(EldritchRealmsBlocks.COBBLED_VEILSTONE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.COBBLED_VEILSTONE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.COBBLED_VEILSTONE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_BRICK_WALL.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_VEILSTONE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_VEILSTONE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_VEILSTONE_WALL.get());


                        entries.accept(EldritchRealmsBlocks.CRIMSON_COBBLE.get());
                        entries.accept(EldritchRealmsBlocks.CRIMSON_COBBLE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.CRIMSON_COBBLE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.CRIMSON_COBBLE_WALL.get());


                        entries.accept(EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
                        entries.accept(EldritchRealmsBlocks.ABYSSAL_GRANITE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.ABYSSAL_GRANITE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.ABYSSAL_GRANITE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_WALL.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get());


                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_TILES.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_WALL.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_WALL.get());


                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get());


                        entries.accept(EldritchRealmsBlocks.ENIGMA_BASALT.get());
                        entries.accept(EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_WALL.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_WALL.get());


                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_WALL.get());
                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_BRICK_WALL.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_WALL.get());
                        entries.accept(EldritchRealmsBlocks.DREADQUARTZ_PILLAR.get());
                        entries.accept(EldritchRealmsBlocks.CHISELED_DREADQUARTZ.get());


                        entries.accept(EldritchRealmsBlocks.EERIE_GRAVEL.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SAND.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SANDSTONE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SANDSTONE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SANDSTONE_WALL.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_WALL.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_STAIRS.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_SLAB.get());
                        entries.accept(EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_WALL.get());


                        entries.accept(EldritchRealmsBlocks.GLOOMARBLE.get());
                        entries.accept(EldritchRealmsBlocks.ECLIPSIUM_BLOCK.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get());
                        entries.accept(EldritchRealmsBlocks.ENIGMATIC_IRON_BLOCK.get());
                        entries.accept(EldritchRealmsBlocks.HALLOW_GOLD_BLOCK.get());
                        entries.accept(EldritchRealmsBlocks.NEBULATIC_LAPIS_BLOCK.get());


                    })));

    public static final RegistrySupplier<CreativeModeTab> ELDRITCH_REALMS_INGREDIENTS = EldritchRealmsRegistries.ITEM_GROUPS.register("eldritch_realms_ingredients", () -> CreativeTabRegistry.create(builder -> builder.title(Component.translatable("itemgroup.eldritch_realms_ingredients"))
                    .icon(() -> new ItemStack(EldritchRealmsItems.DREADQUARTZ.get())).displayItems((displayContext, entries) -> {

                        entries.accept(EldritchRealmsItems.REINFORCED_IRON_ROD.get());

                        entries.accept(EldritchRealmsItems.GLOOMARBLE_DUST.get());

                        entries.accept(EldritchRealmsItems.DREADQUARTZ.get());

                        entries.accept(EldritchRealmsItems.ECLIPSIUM.get());

                        entries.accept(EldritchRealmsItems.NEBULATIC_LAPIS.get());

                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_CLUMP.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_NUGGET.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_INGOT.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_DUST.get());

                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_CLUMP.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_INGOT.get());

                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_CLUMP.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_INGOT.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_NUGGET.get());

                    })));

    public static final RegistrySupplier<CreativeModeTab> ELDRITCH_REALMS_TOOLS = EldritchRealmsRegistries.ITEM_GROUPS.register("eldritch_realms_tools", () -> CreativeTabRegistry.create(builder -> builder.title(Component.translatable("itemgroup.eldritch_realms_tools"))
                    .icon(() -> new ItemStack(EldritchRealmsItems.SHADOWSTEEL_PICKAXE.get())).displayItems((displayContext, entries) -> {
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_PICKAXE.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_AXE.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_SHOVEL.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_HOE.get());

                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_PICKAXE.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_AXE.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_SHOVEL.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_HOE.get());

                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_PICKAXE.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_AXE.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_SHOVEL.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_HOE.get());

                        entries.accept(EldritchRealmsItems.EERIE_WATER_BUCKET.get());

                    })));

    public static final RegistrySupplier<CreativeModeTab> ELDRITCH_REALMS_COMBAT = EldritchRealmsRegistries.ITEM_GROUPS.register("eldritch_realms_combat", () -> CreativeTabRegistry.create(builder -> builder.title(Component.translatable("itemgroup.eldritch_realms_combat"))
                    .icon(() -> new ItemStack(EldritchRealmsItems.SHADOWSTEEL_SWORD.get())).displayItems((displayContext, entries) -> {
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_SWORD.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_AXE.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_HELMET.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_CHESTPLATE.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_LEGGINGS.get());
                        entries.accept(EldritchRealmsItems.SHADOWSTEEL_BOOTS.get());

                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_SWORD.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_AXE.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_HELMET.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_CHESTPLATE.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_LEGGINGS.get());
                        entries.accept(EldritchRealmsItems.ENIGMATIC_IRON_BOOTS.get());

                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_SWORD.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_AXE.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_HELMET.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_CHESTPLATE.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_LEGGINGS.get());
                        entries.accept(EldritchRealmsItems.HALLOW_GOLD_BOOTS.get());

                    })));

    public static final RegistrySupplier<CreativeModeTab> ELDRITCH_REALMS_NATURAL_BLOCKS = EldritchRealmsRegistries.ITEM_GROUPS.register("eldritch_realms_natural_blocks", () -> CreativeTabRegistry.create(builder -> builder.title(Component.translatable("itemgroup.eldritch_realms_natural_blocks"))
                    .icon(() -> new ItemStack(EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get())).displayItems((displayContext, entries) -> {
                        entries.accept(EldritchRealmsBlocks.MYTHRAL_GRASS_BLOCK.get());
                        entries.accept(EldritchRealmsBlocks.VIRELUME_GRASS_BLOCK.get());
                        entries.accept(EldritchRealmsBlocks.NOCTURB_GRASS_BLOCK.get());
                        entries.accept(EldritchRealmsBlocks.MARRED_SOIL.get());
                        entries.accept(EldritchRealmsBlocks.TILLED_MARRED_SOIL.get());
                        entries.accept(EldritchRealmsBlocks.EERIE_GRAVEL.get());
                        entries.accept(EldritchRealmsBlocks.ASTRAL_SAND.get());
                        entries.accept(EldritchRealmsBlocks.EBON_OBSIDIAN.get());
                        entries.accept(EldritchRealmsBlocks.GLISTENING_EBON_OBSIDIAN.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_DREADQUARTZ_ORE.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_DREADQUARTZ_ORE.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get());
                        entries.accept(EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get());
                        entries.accept(EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_LOG.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_LOG.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_LEAVES.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_LEAVES.get());
                        entries.accept(EldritchRealmsBlocks.FLOWERING_PHONTUM_LEAVES.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_LEAVES.get());
                        entries.accept(EldritchRealmsBlocks.UMBRAM_OAK_SAPLING.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_SAPLING.get());
                        entries.accept(EldritchRealmsBlocks.ELDEM_SAPLING.get());
                        entries.accept(EldritchRealmsBlocks.MYTHRAL_GRASS.get());
                        entries.accept(EldritchRealmsBlocks.TALL_MYTHRAL_GRASS.get());
                        entries.accept(EldritchRealmsBlocks.VIRELUME_GRASS.get());
                        entries.accept(EldritchRealmsBlocks.TALL_VIRELUME_GRASS.get());
                        entries.accept(EldritchRealmsBlocks.NOCTURB_GRASS.get());
                        entries.accept(EldritchRealmsBlocks.TALL_NOCTURB_GRASS.get());
                        entries.accept(EldritchRealmsBlocks.PHONTUM_PETALS.get());
                        entries.accept(EldritchRealmsItems.ALK_WHEAT_SEEDS.get());
                        entries.accept(EldritchRealmsItems.ALK_WHEAT.get());

                    })));

    public static final RegistrySupplier<CreativeModeTab> ELDRITCH_REALMS_MOBS = EldritchRealmsRegistries.ITEM_GROUPS.register("eldritch_realms_mobs", () -> CreativeTabRegistry.create(builder -> builder.title(Component.translatable("itemgroup.eldritch_realms_mobs"))
                    .icon(() -> new ItemStack(EldritchRealmsItems.GLOOM_SPORE_SPAWN_EGG.get())).displayItems((displayContext, entries) -> {
                        entries.accept(EldritchRealmsItems.GLOOM_SPORE_SPAWN_EGG.get());
                        entries.accept(EldritchRealmsItems.GLIMMER_SPORE_SPAWN_EGG.get());

                    })));

    public static void registerItemGroups() {
        EldritchRealms.LOGGER.info("Registering Item Groups for " + EldritchRealms.MOD_ID);
    }

}
