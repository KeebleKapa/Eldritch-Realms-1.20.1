package net.keeblekapa.eldritchrealms.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.item.EldritchRealmsItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class EldritchRealmsItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public EldritchRealmsItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {

        this.getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_LOG.get().asItem())
                .add(EldritchRealmsBlocks.UMBRAM_OAK_WOOD.get().asItem())
                .add(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_LOG.get().asItem())
                .add(EldritchRealmsBlocks.STRIPPED_UMBRAM_OAK_WOOD.get().asItem())
                .add(EldritchRealmsBlocks.PHONTUM_LOG.get().asItem())
                .add(EldritchRealmsBlocks.PHONTUM_WOOD.get().asItem())
                .add(EldritchRealmsBlocks.STRIPPED_PHONTUM_LOG.get().asItem())
                .add(EldritchRealmsBlocks.STRIPPED_PHONTUM_WOOD.get().asItem())
                .add(EldritchRealmsBlocks.ELDEM_LOG.get().asItem())
                .add(EldritchRealmsBlocks.ELDEM_WOOD.get().asItem())
                .add(EldritchRealmsBlocks.STRIPPED_ELDEM_LOG.get().asItem())
                .add(EldritchRealmsBlocks.STRIPPED_ELDEM_WOOD.get().asItem())

        ;


        this.getOrCreateTagBuilder(ItemTags.PLANKS)
                .add(EldritchRealmsBlocks.UMBRAM_OAK_PLANKS.get().asItem())
                .add(EldritchRealmsBlocks.PHONTUM_PLANKS.get().asItem())
                .add(EldritchRealmsBlocks.ELDEM_PLANKS.get().asItem())

        ;

        this.getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(EldritchRealmsItems.SHADOWSTEEL_SWORD.get())
                .add(EldritchRealmsItems.ENIGMATIC_IRON_SWORD.get())
                .add(EldritchRealmsItems.HALLOW_GOLD_SWORD.get())
        ;
        this.getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(EldritchRealmsItems.SHADOWSTEEL_SHOVEL.get())
                .add(EldritchRealmsItems.ENIGMATIC_IRON_SHOVEL.get())
                .add(EldritchRealmsItems.HALLOW_GOLD_SHOVEL.get())

        ;
        this.getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(EldritchRealmsItems.SHADOWSTEEL_PICKAXE.get())
                .add(EldritchRealmsItems.ENIGMATIC_IRON_PICKAXE.get())
                .add(EldritchRealmsItems.HALLOW_GOLD_PICKAXE.get())

        ;
        this.getOrCreateTagBuilder(ItemTags.AXES)
                .add(EldritchRealmsItems.SHADOWSTEEL_AXE.get())
                .add(EldritchRealmsItems.ENIGMATIC_IRON_AXE.get())
                .add(EldritchRealmsItems.HALLOW_GOLD_AXE.get())

        ;
        this.getOrCreateTagBuilder(ItemTags.HOES)
                .add(EldritchRealmsItems.SHADOWSTEEL_HOE.get())
                .add(EldritchRealmsItems.ENIGMATIC_IRON_HOE.get())
                .add(EldritchRealmsItems.HALLOW_GOLD_HOE.get())

        ;
        this.getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(EldritchRealmsItems.SHADOWSTEEL_HELMET.get(), EldritchRealmsItems.SHADOWSTEEL_CHESTPLATE.get(), EldritchRealmsItems.SHADOWSTEEL_LEGGINGS.get(), EldritchRealmsItems.SHADOWSTEEL_BOOTS.get())
                .add(EldritchRealmsItems.ENIGMATIC_IRON_HELMET.get(), EldritchRealmsItems.ENIGMATIC_IRON_CHESTPLATE.get(), EldritchRealmsItems.ENIGMATIC_IRON_LEGGINGS.get(), EldritchRealmsItems.ENIGMATIC_IRON_BOOTS.get())
                .add(EldritchRealmsItems.HALLOW_GOLD_HELMET.get(), EldritchRealmsItems.HALLOW_GOLD_CHESTPLATE.get(), EldritchRealmsItems.HALLOW_GOLD_LEGGINGS.get(), EldritchRealmsItems.HALLOW_GOLD_BOOTS.get())


        ;

    }
}
