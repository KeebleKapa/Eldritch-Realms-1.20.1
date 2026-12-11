package net.keeblekapa.eldritchrealms.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.item.EldritchRealmsItems;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import java.util.List;
import java.util.function.Consumer;

public class EldritchRealmsRecipeProvider extends FabricRecipeProvider {
    public static final List<ItemLike> CRACKED_ABYSSAL_GRANITE_BRICKS_SMELTING = List.of(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get());
    public static final List<ItemLike> VEILSTONE_SMELTING = List.of(EldritchRealmsBlocks.COBBLED_VEILSTONE.get());
    public static final List<ItemLike> SMOOTH_VEILSTONE_SMELTING = List.of(EldritchRealmsBlocks.VEILSTONE.get());
    public static final List<ItemLike> CRACKED_SHADOWSLATE_BRICKS_SMELTING = List.of(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());
    public static final List<ItemLike> CRACKED_SHADOWSLATE_TILES_SMELTING = List.of(EldritchRealmsBlocks.SHADOWSLATE_TILES.get());
    public static final List<ItemLike> SMOOTH_ASTRAL_SANDSTONE_SMELTING = List.of(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get());
    public static final List<ItemLike> SMOOTH_DREADQUARTZ_SMELTING = List.of(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
    public static final List<ItemLike> DREADQUARTZ_SMELTING = List.of(EldritchRealmsBlocks.VEILSTONE_DREADQUARTZ_ORE.get(), EldritchRealmsBlocks.SHADOWSLATE_DREADQUARTZ_ORE.get());
    public static final List<ItemLike> ASTRAL_SAND_GLASS_SMELTING = List.of(EldritchRealmsBlocks.ASTRAL_SAND.get());
    public static final List<ItemLike> ALK_WHEAT_SMELTING = List.of(EldritchRealmsItems.ALK_WHEAT.get());

    public EldritchRealmsRecipeProvider(FabricDataOutput output) {super(output);}

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> exporter) {


        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------


        // Abyssal Granite
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.ABYSSAL_GRANITE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get())));

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get());

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get(), 1)
                .requires(EldritchRealmsBlocks.ABYSSAL_GRANITE.get())
                .requires(Blocks.VINE)
                .unlockedBy(getHasName(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(Blocks.VINE), has(Blocks.VINE))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get(), 1)
                .requires(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get())
                .requires(Blocks.VINE)
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(Blocks.VINE), has(Blocks.VINE))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get(), 1)
                .requires(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get())
                .requires(Blocks.VINE)
                .unlockedBy(getHasName(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(Blocks.VINE), has(Blocks.VINE))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get(), 1)
                .requires(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get())
                .requires(Blocks.VINE)
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(Blocks.VINE), has(Blocks.VINE))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get())));

        oreSmelting(exporter, CRACKED_ABYSSAL_GRANITE_BRICKS_SMELTING, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get(),
                0.1f, 200, "cracked_abyssal_granite_bricks_smelting");

        // Abyssal Granite Stairs
        stairBuilder(EldritchRealmsBlocks.ABYSSAL_GRANITE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ABYSSAL_GRANITE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get())));

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_STAIRS.get(), EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_STAIRS.get(), EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get());

        // Abyssal Granite Slabs
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ABYSSAL_GRANITE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get()), has(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get()), has(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get())));

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_SLAB.get(), EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_SLAB.get(), EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get(), 2);

        // Abyssal Granite Walls
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.POLISHED_ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.ABYSSAL_GRANITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.CRACKED_ABYSSAL_GRANITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICK_WALL.get(), EldritchRealmsBlocks.CRACKED_MOSSY_ABYSSAL_GRANITE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.MOSSY_ABYSSAL_GRANITE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE_WALL.get(), EldritchRealmsBlocks.MOSSY_POLISHED_ABYSSAL_GRANITE.get());

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        // Veilstone
        oreSmelting(exporter, SMOOTH_VEILSTONE_SMELTING, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_VEILSTONE.get(),
                0.1f, 200, "smooth_veilstone_smelting");

        oreSmelting(exporter, VEILSTONE_SMELTING, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE.get(),
                0.1f, 200, "veilstone_smelting");


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICKS.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.VEILSTONE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.VEILSTONE.get()), has(EldritchRealmsBlocks.VEILSTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.VEILSTONE_BRICKS.get())));
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICKS.get(), EldritchRealmsBlocks.VEILSTONE.get());

        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_WALL.get(), EldritchRealmsBlocks.VEILSTONE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_VEILSTONE_WALL.get(), EldritchRealmsBlocks.SMOOTH_VEILSTONE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICK_WALL.get(), EldritchRealmsBlocks.VEILSTONE_BRICKS.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.COBBLED_VEILSTONE_WALL.get(), EldritchRealmsBlocks.COBBLED_VEILSTONE.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICK_WALL.get(), EldritchRealmsBlocks.VEILSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICK_WALL.get(), EldritchRealmsBlocks.VEILSTONE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_WALL.get(), EldritchRealmsBlocks.VEILSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.COBBLED_VEILSTONE_WALL.get(), EldritchRealmsBlocks.COBBLED_VEILSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_VEILSTONE_WALL.get(), EldritchRealmsBlocks.SMOOTH_VEILSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.VEILSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.VEILSTONE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_STAIRS.get(), EldritchRealmsBlocks.VEILSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.COBBLED_VEILSTONE_STAIRS.get(), EldritchRealmsBlocks.COBBLED_VEILSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_VEILSTONE_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_VEILSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.VEILSTONE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.VEILSTONE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_SLAB.get(), EldritchRealmsBlocks.VEILSTONE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.COBBLED_VEILSTONE_SLAB.get(), EldritchRealmsBlocks.COBBLED_VEILSTONE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_VEILSTONE_SLAB.get(), EldritchRealmsBlocks.SMOOTH_VEILSTONE.get(), 2);


        stairBuilder(EldritchRealmsBlocks.COBBLED_VEILSTONE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.COBBLED_VEILSTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.COBBLED_VEILSTONE.get()), has(EldritchRealmsBlocks.COBBLED_VEILSTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.COBBLED_VEILSTONE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.VEILSTONE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.VEILSTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.VEILSTONE.get()), has(EldritchRealmsBlocks.VEILSTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.VEILSTONE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.SMOOTH_VEILSTONE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get()), has(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SMOOTH_VEILSTONE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.VEILSTONE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.VEILSTONE_BRICKS.get()), has(EldritchRealmsBlocks.VEILSTONE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.VEILSTONE_BRICK_STAIRS.get())));


        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.COBBLED_VEILSTONE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.COBBLED_VEILSTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.COBBLED_VEILSTONE.get()), has(EldritchRealmsBlocks.COBBLED_VEILSTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.COBBLED_VEILSTONE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.VEILSTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.VEILSTONE.get()), has(EldritchRealmsBlocks.VEILSTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.VEILSTONE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_VEILSTONE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get()), has(EldritchRealmsBlocks.SMOOTH_VEILSTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SMOOTH_VEILSTONE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.VEILSTONE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.VEILSTONE_BRICKS.get()), has(EldritchRealmsBlocks.VEILSTONE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.VEILSTONE_BRICK_SLAB.get())));

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        // Gloomarble
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.GLOOMARBLE.get())
                .pattern("XXX")
                .pattern("XXX")
                .pattern("XXX")
                .define('X', EldritchRealmsItems.GLOOMARBLE_DUST.get())
                .unlockedBy(getHasName(EldritchRealmsItems.GLOOMARBLE_DUST.get()), has(EldritchRealmsItems.GLOOMARBLE_DUST.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsItems.GLOOMARBLE_DUST.get())));


        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------


        // Shadowslate
        oreSmelting(exporter, CRACKED_SHADOWSLATE_BRICKS_SMELTING, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get(),
                0.1f, 200, "cracked_shadowslate_bricks_smelting");

        oreSmelting(exporter, CRACKED_SHADOWSLATE_TILES_SMELTING, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get(),
                0.1f, 200, "cracked_shadowslate_tiles_smelting");


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.SHADOWSLATE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSLATE.get()), has(EldritchRealmsBlocks.SHADOWSLATE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get())));
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get(), EldritchRealmsBlocks.SHADOWSLATE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get()), has(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get())));
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILES.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get()), has(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SHADOWSLATE_TILES.get())));
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILES.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILES.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILES.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());


        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE_TILES.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_WALL.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_WALL.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get());


        stairBuilder(EldritchRealmsBlocks.SHADOWSLATE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.SHADOWSLATE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSLATE.get()), has(EldritchRealmsBlocks.SHADOWSLATE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SHADOWSLATE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get()), has(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get()), has(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.SHADOWSLATE_TILES.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSLATE_TILES.get()), has(EldritchRealmsBlocks.SHADOWSLATE_TILES.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get()), has(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get())));

        stairBuilder(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get()), has(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_STAIRS.get())));


        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.SHADOWSLATE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSLATE.get()), has(EldritchRealmsBlocks.SHADOWSLATE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SHADOWSLATE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get()), has(EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get()), has(EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.SHADOWSLATE_TILES.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSLATE_TILES.get()), has(EldritchRealmsBlocks.SHADOWSLATE_TILES.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get()), has(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get()), has(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_SLAB.get())));


        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE_STAIRS.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_STAIRS.get(), EldritchRealmsBlocks.SHADOWSLATE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_STAIRS.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_STAIRS.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE_SLAB.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_SLAB.get(), EldritchRealmsBlocks.SHADOWSLATE_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_SLAB.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_SLAB.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get(), 2);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_SHADOWSLATE_WALL.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get(), EldritchRealmsBlocks.POLISHED_SHADOWSLATE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_BRICK_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSLATE_TILE_WALL.get(), EldritchRealmsBlocks.SHADOWSLATE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILE_WALL.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_TILES.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICK_WALL.get(), EldritchRealmsBlocks.CRACKED_SHADOWSLATE_BRICKS.get());

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        // Crimson Cobble
        stairBuilder(EldritchRealmsBlocks.CRIMSON_COBBLE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRIMSON_COBBLE.get()), has(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRIMSON_COBBLE_STAIRS.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRIMSON_COBBLE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRIMSON_COBBLE.get()), has(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.CRIMSON_COBBLE_SLAB.get())));

        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRIMSON_COBBLE_WALL.get(), EldritchRealmsBlocks.CRIMSON_COBBLE.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRIMSON_COBBLE_STAIRS.get(), EldritchRealmsBlocks.CRIMSON_COBBLE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRIMSON_COBBLE_SLAB.get(), EldritchRealmsBlocks.CRIMSON_COBBLE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CRIMSON_COBBLE_WALL.get(), EldritchRealmsBlocks.CRIMSON_COBBLE.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.STONE_AXE)
                .pattern(" SS")
                .pattern(" WS")
                .pattern(" W ")
                .define('S', EldritchRealmsBlocks.CRIMSON_COBBLE.get())
                .define('W', Items.STICK)
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRIMSON_COBBLE.get()), has(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(Items.STONE_AXE) + "_from_crimson"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.STONE_HOE)
                .pattern(" SS")
                .pattern(" W ")
                .pattern(" W ")
                .define('S', EldritchRealmsBlocks.CRIMSON_COBBLE.get())
                .define('W', Items.STICK)
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRIMSON_COBBLE.get()), has(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(Items.STONE_HOE) + "_from_crimson"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.STONE_PICKAXE)
                .pattern("SSS")
                .pattern(" W ")
                .pattern(" W ")
                .define('S', EldritchRealmsBlocks.CRIMSON_COBBLE.get())
                .define('W', Items.STICK)
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRIMSON_COBBLE.get()), has(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(Items.STONE_PICKAXE) + "_from_crimson"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.STONE_SHOVEL)
                .pattern(" S ")
                .pattern(" W ")
                .pattern(" W ")
                .define('S', EldritchRealmsBlocks.CRIMSON_COBBLE.get())
                .define('W', Items.STICK)
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRIMSON_COBBLE.get()), has(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(Items.STONE_SHOVEL) + "_from_crimson"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.STONE_SWORD)
                .pattern(" S ")
                .pattern(" S ")
                .pattern(" W ")
                .define('S', EldritchRealmsBlocks.CRIMSON_COBBLE.get())
                .define('W', Items.STICK)
                .unlockedBy(getHasName(EldritchRealmsBlocks.CRIMSON_COBBLE.get()), has(EldritchRealmsBlocks.CRIMSON_COBBLE.get()))
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(Items.STONE_SWORD) + "_from_crimson"));


        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        // Eldritch Limestone
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get(), 2)
                .pattern("X")
                .pattern("X")
                .define('X', EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()), has(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()), has(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get()), has(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get())));


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get()), has(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get()) + "_from_bricks"));

        stairBuilder(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()), has(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_STAIRS.get())));
        stairBuilder(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get()), has(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get())));
        stairBuilder(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get(), Ingredient.of(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get()), has(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get())));

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()), has(EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_SLAB.get())));
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get()), has(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get())));
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get(), Ingredient.of(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get()))
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get()), has(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get())));

        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_WALL.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_WALL.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get());


        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_PILLAR.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_STAIRS.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_SLAB.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_WALL.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_WALL.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_STAIRS.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_SLAB.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE_WALL.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get(), EldritchRealmsBlocks.POLISHED_ELDRITCH_LIMESTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICK_WALL.get(), EldritchRealmsBlocks.ELDRITCH_LIMESTONE_BRICKS.get());

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsItems.DREADQUARTZ.get())
                .unlockedBy(getHasName(EldritchRealmsItems.DREADQUARTZ.get()), has(EldritchRealmsItems.DREADQUARTZ.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get()), has(EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get())));

        oreSmelting(exporter, SMOOTH_DREADQUARTZ_SMELTING, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get(),
                0.2f, 200, "smooth_dreadquartz_smelting");

        oreSmelting(exporter, DREADQUARTZ_SMELTING, RecipeCategory.MISC, EldritchRealmsItems.DREADQUARTZ.get(),
                2f, 200, "dreadquartz_ore_smelting");

        oreBlasting(exporter, DREADQUARTZ_SMELTING, RecipeCategory.MISC, EldritchRealmsItems.DREADQUARTZ.get(),
                2f, 100, "dreadquartz_ore_blasting");

        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_WALL.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_WALL.get(), EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get());
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICK_WALL.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get());

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_PILLAR.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_PILLAR.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CHISELED_DREADQUARTZ.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.CHISELED_DREADQUARTZ.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_STAIRS.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_SLAB.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_WALL.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICK_STAIRS.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICK_SLAB.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICK_WALL.get(), EldritchRealmsBlocks.DREADQUARTZ_BLOCK.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_SLAB.get(), EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_DREADQUARTZ_WALL.get(), EldritchRealmsBlocks.SMOOTH_DREADQUARTZ.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICK_STAIRS.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICK_SLAB.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.DREADQUARTZ_BRICK_WALL.get(), EldritchRealmsBlocks.DREADQUARTZ_BRICKS.get());


        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.ASTRAL_SAND.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ASTRAL_SAND.get()), has(EldritchRealmsBlocks.ASTRAL_SAND.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get())));


        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_STAIRS.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_SLAB.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE.get(), 2);
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_WALL.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_WALL.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE.get());


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get(), 4)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.ASTRAL_SANDSTONE.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get()), has(EldritchRealmsBlocks.ASTRAL_SANDSTONE.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get())));


        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_STAIRS.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get(), 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_SLAB.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE.get(), 2);
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_WALL.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_WALL.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICKS.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ASTRAL_SANDSTONE_BRICK_WALL.get(), EldritchRealmsBlocks.ASTRAL_SANDSTONE.get());


        oreSmelting(exporter, SMOOTH_ASTRAL_SANDSTONE_SMELTING, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get(),
                0.2f, 200, "smooth_astral_sandstone_smelting");


        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_SLAB.get(), EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get(), 2);
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_WALL.get(), EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE_WALL.get(), EldritchRealmsBlocks.SMOOTH_ASTRAL_SANDSTONE.get());

        oreSmelting(exporter, ASTRAL_SAND_GLASS_SMELTING, RecipeCategory.BUILDING_BLOCKS, Blocks.PURPLE_STAINED_GLASS,
                0.2f, 200, "astral_sand_glass_smelting");

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get(), 4)
                        .requires(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get())
                        .unlockedBy(getHasName(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get()), has(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get()))
                        .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get()) + "_from_log"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get(), 4)
                        .requires(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get())
                        .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get()), has(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get()))
                        .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get()) + "_from_stripped_log"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get(), 4)
                        .requires(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get())
                        .unlockedBy(getHasName(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get()), has(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get()))
                        .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get()) + "_from_wood"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get(), 4)
                        .requires(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get())
                        .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get()), has(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get()))
                        .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get()) + "_from_stripped_wood"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get(), 3)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.UMBRAM_OAK_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get()), has(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get(), 3)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get()), has(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, EldritchRealmsBlocks.UMBRAM_OAK_BUTTON.get(), 1)
                .requires(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get()), has(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.UMBRAM_OAK_BUTTON.get())));


        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.PHONTUM_PLANKS.get(), 4)
                .requires(EldritchRealmsBlocks.PHONTUM_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.PHONTUM_LOG.get()), has(EldritchRealmsBlocks.PHONTUM_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.PHONTUM_PLANKS.get()) + "_from_log"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.PHONTUM_PLANKS.get(), 4)
                .requires(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get()), has(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.PHONTUM_PLANKS.get()) + "_from_stripped_log"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.PHONTUM_PLANKS.get(), 4)
                .requires(EldritchRealmsBlocks.PHONTUM_WOOD.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.PHONTUM_WOOD.get()), has(EldritchRealmsBlocks.PHONTUM_WOOD.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.PHONTUM_PLANKS.get()) + "_from_wood"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.PHONTUM_PLANKS.get(), 4)
                .requires(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get()), has(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.PHONTUM_PLANKS.get()) + "_from_stripped_wood"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.PHONTUM_WOOD.get(), 3)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.PHONTUM_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.PHONTUM_LOG.get()), has(EldritchRealmsBlocks.PHONTUM_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.PHONTUM_WOOD.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get(), 3)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get()), has(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get())));


        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, EldritchRealmsBlocks.PHONTUM_BUTTON.get(), 1)
                .requires(EldritchRealmsBlocks.PHONTUM_PLANKS.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.PHONTUM_PLANKS.get()), has(EldritchRealmsBlocks.PHONTUM_PLANKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.PHONTUM_BUTTON.get())));

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDEM_PLANKS.get(), 4)
                .requires(EldritchRealmsBlocks.ELDEM_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDEM_LOG.get()), has(EldritchRealmsBlocks.ELDEM_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDEM_PLANKS.get()) + "_from_log"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDEM_PLANKS.get(), 4)
                .requires(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get()), has(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDEM_PLANKS.get()) + "_from_stripped_log"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDEM_PLANKS.get(), 4)
                .requires(EldritchRealmsBlocks.ELDEM_WOOD.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDEM_WOOD.get()), has(EldritchRealmsBlocks.ELDEM_WOOD.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDEM_PLANKS.get()) + "_from_wood"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDEM_PLANKS.get(), 4)
                .requires(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get()), has(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDEM_PLANKS.get()) + "_from_stripped_wood"));


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ELDEM_WOOD.get(), 3)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.ELDEM_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDEM_LOG.get()), has(EldritchRealmsBlocks.ELDEM_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDEM_WOOD.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get(), 3)
                .pattern("XX")
                .pattern("XX")
                .define('X', EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get()), has(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get())));


        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, EldritchRealmsBlocks.ELDEM_BUTTON.get(), 1)
                .requires(EldritchRealmsBlocks.ELDEM_PLANKS.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.ELDEM_PLANKS.get()), has(EldritchRealmsBlocks.ELDEM_PLANKS.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.ELDEM_BUTTON.get())));

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BROWN_DYE, 1)
                .requires(EldritchRealmsBlocks.SABLEBELL.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.SABLEBELL.get()), has(EldritchRealmsBlocks.SABLEBELL.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.SABLEBELL.get())));

        oreSmelting(exporter, ALK_WHEAT_SMELTING, RecipeCategory.FOOD, Items.WHEAT, 1f, 200, "alk_wheat_smelting");




        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------


        // Shadowsteel Recipes

        oreSmelting(exporter, List.of(EldritchRealmsItems.SHADOWSTEEL_DUST.get()), RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_NUGGET.get(), 3f, 300, "shadowsteel_nugget_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsItems.SHADOWSTEEL_DUST.get()), RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_NUGGET.get(), 3f, 150, "shadowsteel_nugget_blasting");
        oreSmelting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_NUGGET.get(), 3f, 300, "shadowsteel_nugget_from_veilstone_ore_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_SHADOWSTEEL_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_NUGGET.get(), 3f, 150, "shadowsteel_nugget_from_veilstone_ore_blasting");
        oreSmelting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_NUGGET.get(), 3f, 300, "shadowsteel_nugget_from_shadowslate_ore_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_SHADOWSTEEL_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_NUGGET.get(), 3f, 150, "shadowsteel_nugget_from_shadowslate_ore_blasting");

        oreSmelting(exporter, List.of(EldritchRealmsItems.SHADOWSTEEL_CLUMP.get()), RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_INGOT.get(), 3f, 300, "shadowsteel_ingot_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsItems.SHADOWSTEEL_CLUMP.get()), RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_INGOT.get(), 3f, 150, "shadowsteel_ingot_blasting");

        threeByThreePacker(exporter, RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_CLUMP.get(), EldritchRealmsItems.SHADOWSTEEL_NUGGET.get());

        offerFullEquipmentRecipePack(exporter, EldritchRealmsItems.SHADOWSTEEL_INGOT.get(), EldritchRealmsItems.REINFORCED_IRON_ROD.get(), EldritchRealmsItems.SHADOWSTEEL_SWORD.get(),
                EldritchRealmsItems.SHADOWSTEEL_PICKAXE.get(), EldritchRealmsItems.SHADOWSTEEL_AXE.get(), EldritchRealmsItems.SHADOWSTEEL_SHOVEL.get(), EldritchRealmsItems.SHADOWSTEEL_HOE.get(),
                EldritchRealmsItems.SHADOWSTEEL_HELMET.get(), EldritchRealmsItems.SHADOWSTEEL_CHESTPLATE.get(), EldritchRealmsItems.SHADOWSTEEL_LEGGINGS.get(), EldritchRealmsItems.SHADOWSTEEL_BOOTS.get());


        // Hallow Gold Recipes

        oreSmelting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.HALLOW_GOLD_NUGGET.get(), 3f, 300, "hallow_gold_nugget_from_veilstone_ore_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_HALLOW_GOLD_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.HALLOW_GOLD_NUGGET.get(), 3f, 150, "hallow_gold_nugget_from_veilstone_ore_blasting");
        oreSmelting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.HALLOW_GOLD_NUGGET.get(), 3f, 300, "hallow_gold_nugget_from_shadowslate_ore_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_HALLOW_GOLD_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.HALLOW_GOLD_NUGGET.get(), 3f, 150, "hallow_gold_nugget_from_shadowslate_ore_blasting");

        oreSmelting(exporter, List.of(EldritchRealmsItems.HALLOW_GOLD_CLUMP.get()), RecipeCategory.MISC, EldritchRealmsItems.HALLOW_GOLD_INGOT.get(), 3f, 300, "hallow_gold_ingot_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsItems.HALLOW_GOLD_CLUMP.get()), RecipeCategory.MISC, EldritchRealmsItems.HALLOW_GOLD_INGOT.get(), 3f, 150, "hallow_gold_ingot_blasting");

        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, EldritchRealmsItems.HALLOW_GOLD_CLUMP.get(), RecipeCategory.BUILDING_BLOCKS, EldritchRealmsItems.HALLOW_GOLD_NUGGET.get());
        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, EldritchRealmsItems.HALLOW_GOLD_INGOT.get(), RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.HALLOW_GOLD_BLOCK.get());

        offerFullEquipmentRecipePack(exporter, EldritchRealmsItems.HALLOW_GOLD_INGOT.get(), EldritchRealmsItems.REINFORCED_IRON_ROD.get(), EldritchRealmsItems.HALLOW_GOLD_SWORD.get(),
                EldritchRealmsItems.HALLOW_GOLD_PICKAXE.get(), EldritchRealmsItems.HALLOW_GOLD_AXE.get(), EldritchRealmsItems.HALLOW_GOLD_SHOVEL.get(), EldritchRealmsItems.HALLOW_GOLD_HOE.get(),
                EldritchRealmsItems.HALLOW_GOLD_HELMET.get(), EldritchRealmsItems.HALLOW_GOLD_CHESTPLATE.get(), EldritchRealmsItems.HALLOW_GOLD_LEGGINGS.get(), EldritchRealmsItems.HALLOW_GOLD_BOOTS.get());


        // Enigmatic Iron Recipes

        oreSmelting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get(), 3f, 300, "enigmatic_iron_nugget_from_veilstone_ore_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_ENIGMATIC_IRON_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get(), 3f, 150, "enigmatic_iron_nugget_from_veilstone_ore_blasting");
        oreSmelting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get(), 3f, 300, "enigmatic_iron_nugget_from_shadowslate_ore_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_ENIGMATIC_IRON_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get(), 3f, 150, "enigmatic_iron_nugget_from_shadowslate_ore_blasting");

        oreSmelting(exporter, List.of(EldritchRealmsItems.ENIGMATIC_IRON_CLUMP.get()), RecipeCategory.MISC, EldritchRealmsItems.ENIGMATIC_IRON_INGOT.get(), 3f, 300, "enigmatic_iron_ingot_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsItems.ENIGMATIC_IRON_CLUMP.get()), RecipeCategory.MISC, EldritchRealmsItems.ENIGMATIC_IRON_INGOT.get(), 3f, 150, "enigmatic_iron_ingot_blasting");

        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, EldritchRealmsItems.ENIGMATIC_IRON_CLUMP.get(), RecipeCategory.BUILDING_BLOCKS, EldritchRealmsItems.ENIGMATIC_IRON_NUGGET.get());
        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, EldritchRealmsItems.ENIGMATIC_IRON_INGOT.get(), RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ENIGMATIC_IRON_BLOCK.get());

        offerFullEquipmentRecipePack(exporter, EldritchRealmsItems.ENIGMATIC_IRON_INGOT.get(), EldritchRealmsItems.REINFORCED_IRON_ROD.get(), EldritchRealmsItems.ENIGMATIC_IRON_SWORD.get(),
                EldritchRealmsItems.ENIGMATIC_IRON_PICKAXE.get(), EldritchRealmsItems.ENIGMATIC_IRON_AXE.get(), EldritchRealmsItems.ENIGMATIC_IRON_SHOVEL.get(), EldritchRealmsItems.ENIGMATIC_IRON_HOE.get(),
                EldritchRealmsItems.ENIGMATIC_IRON_HELMET.get(), EldritchRealmsItems.ENIGMATIC_IRON_CHESTPLATE.get(), EldritchRealmsItems.ENIGMATIC_IRON_LEGGINGS.get(), EldritchRealmsItems.ENIGMATIC_IRON_BOOTS.get());



        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, EldritchRealmsItems.ECLIPSIUM.get(), RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.ECLIPSIUM_BLOCK.get());

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Blocks.IRON_BARS, 4)
                .pattern("###")
                .pattern("###")
                .define('#', EldritchRealmsItems.REINFORCED_IRON_ROD.get())
                .unlockedBy(getHasName(EldritchRealmsItems.REINFORCED_IRON_ROD.get()), has(EldritchRealmsItems.REINFORCED_IRON_ROD.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(Blocks.IRON_BARS) + "_from_iron_rod"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EldritchRealmsItems.REINFORCED_IRON_ROD.get(), 2)
                .pattern("#")
                .pattern("%")
                .pattern("%")
                .define('#', Items.NETHERITE_INGOT)
                .define('%', Items.IRON_INGOT)
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsItems.REINFORCED_IRON_ROD.get())));


        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        nineBlockStorageRecipes(exporter, RecipeCategory.MISC, EldritchRealmsItems.NEBULATIC_LAPIS.get(), RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.NEBULATIC_LAPIS_BLOCK.get());
        oreSmelting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.NEBULATIC_LAPIS.get(), 1.5f, 300, "nebulatic_lapis_from_veilstone_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_NEBULATIC_LAPIS_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.NEBULATIC_LAPIS.get(), 1.5f, 150, "nebulatic_lapis_from_veilstone_blasting");
        oreSmelting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.NEBULATIC_LAPIS.get(), 1.5f, 300, "nebulatic_lapis_from_shadowslate_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_NEBULATIC_LAPIS_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.NEBULATIC_LAPIS.get(), 1.5f, 150, "nebulatic_lapis_from_shadowslate_blasting");



        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------


        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get(), 4)
                        .pattern("##")
                        .pattern("##")
                        .define('#', EldritchRealmsBlocks.ENIGMA_BASALT.get())
                        .unlockedBy(getHasName(EldritchRealmsBlocks.ENIGMA_BASALT.get()), has(EldritchRealmsBlocks.ENIGMA_BASALT.get()))
                        .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get())));

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICKS.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_SLAB.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get());
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_WALL.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get());

        oreSmelting(exporter, List.of(EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get()), RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get(), 0.1f, 200, "smooth_enigma_basalt_from_polished_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.POLISHED_ENIGMA_BASALT.get()), RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get(), 0.1f, 200, "smooth_enigma_basalt_from_polished_blasting");
        createStoneBlockRecipePack(exporter, EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_SLAB.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_WALL.get());
        createStoneBlockRecipePack(exporter, EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICKS.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_STAIRS.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_SLAB.get(), EldritchRealmsBlocks.SMOOTH_ENIGMA_BASALT_BRICK_WALL.get());


        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get())
                        .pattern("###")
                        .pattern("###")
                        .pattern("###")
                        .define('#', EldritchRealmsItems.SHADOWSTEEL_INGOT.get())
                        .unlockedBy(getHasName(EldritchRealmsItems.SHADOWSTEEL_INGOT.get()), has(EldritchRealmsItems.SHADOWSTEEL_INGOT.get()))
                        .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, EldritchRealmsItems.SHADOWSTEEL_INGOT.get(), 9)
                .requires(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get())
                .unlockedBy(getHasName(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get()), has(EldritchRealmsBlocks.SHADOWSTEEL_BLOCK.get()))
                .save(exporter, new ResourceLocation(getSimpleRecipeName(EldritchRealmsItems.SHADOWSTEEL_INGOT.get())));

        //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        oreSmelting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.ECLIPSIUM.get(), 3f, 300, "eclipsium_from_veilstone_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.VEILSTONE_ECLIPSIUM_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.ECLIPSIUM.get(), 3f, 150, "eclipsium_from_veilstone_blasting");
        oreSmelting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.ECLIPSIUM.get(), 3f, 300, "eclipsium_from_shadowslate_smelting");
        oreBlasting(exporter, List.of(EldritchRealmsBlocks.SHADOWSLATE_ECLIPSIUM_ORE.get()), RecipeCategory.MISC, EldritchRealmsItems.ECLIPSIUM.get(), 3f, 150, "eclipsium_from_shadowslate_blasting");



    }

    private static void createStoneBlockRecipePack(Consumer<FinishedRecipe> exporter, ItemLike mainBlock, ItemLike stairsBlock, ItemLike slabBlock, ItemLike wallBlock) {
        stairBuilder(stairsBlock, Ingredient.of(mainBlock));
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, slabBlock, Ingredient.of(mainBlock));
        wall(exporter, RecipeCategory.BUILDING_BLOCKS, wallBlock, mainBlock);

        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, stairsBlock, mainBlock);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, slabBlock, mainBlock, 2);
        stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, wallBlock, mainBlock);
    }

    private static void offerFullEquipmentRecipePack(Consumer<FinishedRecipe> exporter, ItemLike equipmentMaterial, ItemLike stickItem, ItemLike swordItem,
                                                        ItemLike pickaxeItem, ItemLike axeItem, ItemLike shovelItem, ItemLike hoeItem, ItemLike helmetItem,
                                                            ItemLike chestplateItem, ItemLike leggingsItem, ItemLike bootsItem) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, swordItem, 1)
                .define('#', equipmentMaterial)
                .define('$', stickItem)
                .pattern("#")
                .pattern("#")
                .pattern("$")
                .group("sword")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(swordItem, equipmentMaterial));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, pickaxeItem, 1)
                .define('#', equipmentMaterial)
                .define('$', stickItem)
                .pattern("###")
                .pattern(" $ ")
                .pattern(" $ ")
                .group("pickaxe")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(pickaxeItem, equipmentMaterial));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, axeItem, 1)
                .define('#', equipmentMaterial)
                .define('$', stickItem)
                .pattern("##")
                .pattern("#$")
                .pattern(" $")
                .group("axe")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(axeItem, equipmentMaterial));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, shovelItem, 1)
                .define('#', equipmentMaterial)
                .define('$', stickItem)
                .pattern("#")
                .pattern("$")
                .pattern("$")
                .group("shovel")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(shovelItem, equipmentMaterial));
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, hoeItem, 1)
                .define('#', equipmentMaterial)
                .define('$', stickItem)
                .pattern("##")
                .pattern("$ ")
                .pattern("$ ")
                .group("hoe")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(hoeItem, equipmentMaterial));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, helmetItem, 1)
                .define('#', equipmentMaterial)
                .pattern("###")
                .pattern("# #")
                .group("helmet")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(helmetItem, equipmentMaterial));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, chestplateItem, 1)
                .define('#', equipmentMaterial)
                .pattern("# #")
                .pattern("###")
                .pattern("###")
                .group("chestplate")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(chestplateItem, equipmentMaterial));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, leggingsItem, 1)
                .define('#', equipmentMaterial)
                .pattern("###")
                .pattern("# #")
                .pattern("# #")
                .group("leggings")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(leggingsItem, equipmentMaterial));
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, bootsItem, 1)
                .define('#', equipmentMaterial)
                .pattern("# #")
                .pattern("# #")
                .group("boots")
                .unlockedBy(getHasName(equipmentMaterial), has(equipmentMaterial))
                .save(exporter, getConversionRecipeName(bootsItem, equipmentMaterial));
    }

    private static void createSwordRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike stickItem, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, output, 1)
                .define('#', input)
                .define('$', stickItem)
                .pattern("#")
                .pattern("#")
                .pattern("$")
                .group("sword")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createPickaxeRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike stickItem, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .define('$', stickItem)
                .pattern("###")
                .pattern(" $ ")
                .pattern(" $ ")
                .group("pickaxe")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createAxeRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike stickItem, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .define('$', stickItem)
                .pattern("##")
                .pattern("#$")
                .pattern(" $")
                .group("axe")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createShovelRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike stickItem, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .define('$', stickItem)
                .pattern("#")
                .pattern("$")
                .pattern("$")
                .group("shovel")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createHoeRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike stickItem, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .define('$', stickItem)
                .pattern("##")
                .pattern("$ ")
                .pattern("$ ")
                .group("hoe")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createSwordWithIronRodRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, output, 1)
                .define('#', input)
                .define('$', EldritchRealmsItems.REINFORCED_IRON_ROD.get())
                .pattern("#")
                .pattern("#")
                .pattern("$")
                .group("sword")
                .unlockedBy(getHasName(input), has(input))
                .unlockedBy(getHasName(EldritchRealmsItems.REINFORCED_IRON_ROD.get()), has(EldritchRealmsItems.REINFORCED_IRON_ROD.get()))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createPickaxeWithIronRodRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .define('$', EldritchRealmsItems.REINFORCED_IRON_ROD.get())
                .pattern("###")
                .pattern(" $ ")
                .pattern(" $ ")
                .group("pickaxe")
                .unlockedBy(getHasName(input), has(input))
                .unlockedBy(getHasName(EldritchRealmsItems.REINFORCED_IRON_ROD.get()), has(EldritchRealmsItems.REINFORCED_IRON_ROD.get()))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createAxeWithIronRodRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .define('$', EldritchRealmsItems.REINFORCED_IRON_ROD.get())
                .pattern("##")
                .pattern("#$")
                .pattern(" $")
                .group("axe")
                .unlockedBy(getHasName(input), has(input))
                .unlockedBy(getHasName(EldritchRealmsItems.REINFORCED_IRON_ROD.get()), has(EldritchRealmsItems.REINFORCED_IRON_ROD.get()))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createShovelWithIronRodRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .define('$', EldritchRealmsItems.REINFORCED_IRON_ROD.get())
                .pattern("#")
                .pattern("$")
                .pattern("$")
                .group("shovel")
                .unlockedBy(getHasName(input), has(input))
                .unlockedBy(getHasName(EldritchRealmsItems.REINFORCED_IRON_ROD.get()), has(EldritchRealmsItems.REINFORCED_IRON_ROD.get()))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createHoeWithIronRodRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, output, 1)
                .define('#', input)
                .define('$', EldritchRealmsItems.REINFORCED_IRON_ROD.get())
                .pattern("##")
                .pattern("$ ")
                .pattern("$ ")
                .group("hoe")
                .unlockedBy(getHasName(input), has(input))
                .unlockedBy(getHasName(EldritchRealmsItems.REINFORCED_IRON_ROD.get()), has(EldritchRealmsItems.REINFORCED_IRON_ROD.get()))
                .save(exporter, getConversionRecipeName(output, input));
    }


    private static void createHelmetRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, output, 1)
                .define('#', input)
                .pattern("###")
                .pattern("# #")
                .group("helmet")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createChestplateRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, output, 1)
                .define('#', input)
                .pattern("# #")
                .pattern("###")
                .pattern("###")
                .group("chestplate")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createLeggingsRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, output, 1)
                .define('#', input)
                .pattern("###")
                .pattern("# #")
                .pattern("# #")
                .group("leggings")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }

    private static void createBootsRecipe(Consumer<FinishedRecipe> exporter, ItemLike output, ItemLike input) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, output, 1)
                .define('#', input)
                .pattern("# #")
                .pattern("# #")
                .group("boots")
                .unlockedBy(getHasName(input), has(input))
                .save(exporter, getConversionRecipeName(output, input));
    }


}
