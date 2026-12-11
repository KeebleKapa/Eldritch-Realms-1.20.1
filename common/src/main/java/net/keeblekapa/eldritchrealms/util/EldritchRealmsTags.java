package net.keeblekapa.eldritchrealms.util;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class EldritchRealmsTags {


    public static class Blocks {

        public static final TagKey<Block> ELDRITCH_TOP_GROUND_BLOCKS =
                createTag("eldritch_plants_can_place_on");

        public static final TagKey<Block> ELDRITCH_CROPS_CAN_PLACE_ON =
                createTag("eldritch_crops_can_place_on");

        public static final TagKey<Block> ELDRITCH_REALMS_GRASS =
                createTag("eldritch_realms_grass");




        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, new ResourceLocation(EldritchRealms.MOD_ID, name));
        }
    }

    public static class Items {



        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, new ResourceLocation(EldritchRealms.MOD_ID, name));
        }
    }

    public static class Fluids {
        public static final TagKey<net.minecraft.world.level.material.Fluid> EERIE_WATER =
                createTag("eerie_water");

        private static TagKey<net.minecraft.world.level.material.Fluid> createTag(String name) {
            return TagKey.create(Registries.FLUID, new ResourceLocation(EldritchRealms.MOD_ID, name));
        }
    }

}
