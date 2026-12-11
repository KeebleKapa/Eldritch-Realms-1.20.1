package net.keeblekapa.eldritchrealms.item;

import dev.architectury.core.item.ArchitecturyBucketItem;
import dev.architectury.core.item.ArchitecturySpawnEggItem;
import dev.architectury.registry.registries.RegistrySupplier;
import net.keeblekapa.eldritchrealms.registry.EldritchRealmsRegistries;
import java.util.function.Supplier;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsBlocks;
import net.keeblekapa.eldritchrealms.block.EldritchRealmsFluids;
import net.keeblekapa.eldritchrealms.entity.EldritchRealmsEntities;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;

public class EldritchRealmsItems {

    /**
     * -----------------------------
     *            Food
     * -----------------------------
     **/
    public static final RegistrySupplier<Item> ALK_WHEAT_SEEDS =
            registerItem("alk_wheat_seeds",
                    () -> new ItemNameBlockItem(
                            EldritchRealmsBlocks.ALK_WHEAT.get(),
                            new Item.Properties()
                    ));
    public static final RegistrySupplier<Item> ALK_WHEAT = registerItem("alk_wheat", () -> new Item(new Item.Properties()));



    /**
     * -----------------------------
     *           Materials
     * -----------------------------
     **/
    public static final RegistrySupplier<Item> DREADQUARTZ = registerItem("dreadquartz", () -> new Item(new Item.Properties()));

    public static final RegistrySupplier<Item> ECLIPSIUM = registerItem("eclipsium", () -> new Item(new Item.Properties()));

    public static final RegistrySupplier<Item> GLOOMARBLE_DUST = registerItem("gloomarble_dust", () -> new Item(new Item.Properties()));

    public static final RegistrySupplier<Item> NEBULATIC_LAPIS = registerItem("nebulatic_lapis", () -> new Item(new Item.Properties()));

    // Shadowsteel
    public static final RegistrySupplier<Item> SHADOWSTEEL_INGOT = registerItem("shadowsteel_ingot", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_NUGGET = registerItem("shadowsteel_nugget", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_CLUMP = registerItem("shadowsteel_clump", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_DUST = registerItem("shadowsteel_dust", () -> new Item(new Item.Properties()));

    // Hallow Gold
    public static final RegistrySupplier<Item> HALLOW_GOLD_INGOT = registerItem("hallow_gold_ingot", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_NUGGET = registerItem("hallow_gold_nugget", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_CLUMP = registerItem("hallow_gold_clump", () -> new Item(new Item.Properties()));

    // Enigmatic Iron
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_INGOT = registerItem("enigmatic_iron_ingot", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_NUGGET = registerItem("enigmatic_iron_nugget", () -> new Item(new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_CLUMP = registerItem("enigmatic_iron_clump", () -> new Item(new Item.Properties()));

    // Extrotium



    // Eerie Water
    public static final RegistrySupplier<Item> EERIE_WATER_BUCKET = registerItem(
            "eerie_water_bucket",
            () -> new ArchitecturyBucketItem(
                    EldritchRealmsFluids.STILL_EERIE_WATER,
                    new Item.Properties()
                            .craftRemainder(Items.BUCKET)
                            .stacksTo(1)
            )
    );


    /**
     * -----------------------------
     *            Tools
     * -----------------------------
     **/

    // Shadowsteel
    public static final RegistrySupplier<Item> SHADOWSTEEL_SWORD = registerItem("shadowsteel_sword", () -> new SwordItem(EldritchRealmsToolMaterials.SHADOWSTEEL, 3, -2.4f, new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_SHOVEL = registerItem("shadowsteel_shovel", () -> new ShovelItem(EldritchRealmsToolMaterials.SHADOWSTEEL, 1.5f, -3.0f, new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_PICKAXE = registerItem("shadowsteel_pickaxe", () -> new PickaxeItem(EldritchRealmsToolMaterials.SHADOWSTEEL, 1, -2.8f, new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_AXE = registerItem("shadowsteel_axe", () -> new AxeItem(EldritchRealmsToolMaterials.SHADOWSTEEL, 5.0f, -3.0f, new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_HOE = registerItem("shadowsteel_hoe", () -> new HoeItem(EldritchRealmsToolMaterials.SHADOWSTEEL, -4, 0.0f, new Item.Properties()));

    // Enigmatic Iron
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_SWORD = registerItem("enigmatic_iron_sword", () -> new SwordItem(EldritchRealmsToolMaterials.ENIGMATIC_IRON, 3, -2.4f, new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_SHOVEL = registerItem("enigmatic_iron_shovel", () -> new ShovelItem(EldritchRealmsToolMaterials.ENIGMATIC_IRON, 1.5f, -3.0f, new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_PICKAXE = registerItem("enigmatic_iron_pickaxe", () -> new PickaxeItem(EldritchRealmsToolMaterials.ENIGMATIC_IRON, 1, -2.8f, new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_AXE = registerItem("enigmatic_iron_axe", () -> new AxeItem(EldritchRealmsToolMaterials.ENIGMATIC_IRON, 5.0f, -3.0f, new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_HOE = registerItem("enigmatic_iron_hoe", () -> new HoeItem(EldritchRealmsToolMaterials.ENIGMATIC_IRON, -4, 0.0f, new Item.Properties()));

    // Hallow Gold
    public static final RegistrySupplier<Item> HALLOW_GOLD_SWORD = registerItem("hallow_gold_sword", () -> new SwordItem(EldritchRealmsToolMaterials.HALLOW_GOLD, 3, -2.4f, new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_SHOVEL = registerItem("hallow_gold_shovel", () -> new ShovelItem(EldritchRealmsToolMaterials.HALLOW_GOLD, 1.5f, -3.0f, new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_PICKAXE = registerItem("hallow_gold_pickaxe", () -> new PickaxeItem(EldritchRealmsToolMaterials.HALLOW_GOLD, 1, -2.8f, new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_AXE = registerItem("hallow_gold_axe", () -> new AxeItem(EldritchRealmsToolMaterials.HALLOW_GOLD, 5.0f, -3.0f, new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_HOE = registerItem("hallow_gold_hoe", () -> new HoeItem(EldritchRealmsToolMaterials.HALLOW_GOLD, -4, 0.0f, new Item.Properties()));


    public static final RegistrySupplier<Item> REINFORCED_IRON_ROD = registerItem("reinforced_iron_rod", () -> new Item(new Item.Properties()));





    /**
     * -----------------------------
     *            Armor
     * -----------------------------
     **/

    // Shadowsteel
    public static final RegistrySupplier<Item> SHADOWSTEEL_HELMET = registerItem("shadowsteel_helmet",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.SHADOWSTEEL, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_CHESTPLATE = registerItem("shadowsteel_chestplate",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.SHADOWSTEEL, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_LEGGINGS = registerItem("shadowsteel_leggings",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.SHADOWSTEEL, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistrySupplier<Item> SHADOWSTEEL_BOOTS = registerItem("shadowsteel_boots",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.SHADOWSTEEL, ArmorItem.Type.BOOTS, new Item.Properties()));

    // Enigmatic Iron
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_HELMET = registerItem("enigmatic_iron_helmet",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.ENIGMATIC_IRON, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_CHESTPLATE = registerItem("enigmatic_iron_chestplate",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.ENIGMATIC_IRON, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_LEGGINGS = registerItem("enigmatic_iron_leggings",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.ENIGMATIC_IRON, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistrySupplier<Item> ENIGMATIC_IRON_BOOTS = registerItem("enigmatic_iron_boots",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.ENIGMATIC_IRON, ArmorItem.Type.BOOTS, new Item.Properties()));

    // Hallow Gold
    public static final RegistrySupplier<Item> HALLOW_GOLD_HELMET = registerItem("hallow_gold_helmet",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.HALLOW_GOLD, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_CHESTPLATE = registerItem("hallow_gold_chestplate",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.HALLOW_GOLD, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_LEGGINGS = registerItem("hallow_gold_leggings",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.HALLOW_GOLD, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistrySupplier<Item> HALLOW_GOLD_BOOTS = registerItem("hallow_gold_boots",
            () -> new ArmorItem(EldritchRealmsArmorMaterials.HALLOW_GOLD, ArmorItem.Type.BOOTS, new Item.Properties()));


    /**
     * -----------------------------
     *         Spawn Eggs
     * -----------------------------
     **/

    public static final RegistrySupplier<Item> GLOOM_SPORE_SPAWN_EGG = registerItem(
            "gloom_spore_spawn_egg",
            () -> new ArchitecturySpawnEggItem(
                    EldritchRealmsEntities.GLOOM_SPORE,
                    0x27AA8F, // Primary Color
                    0xD2E274, // Secondary Color
                    new Item.Properties()
            ));

    public static final RegistrySupplier<Item> GLIMMER_SPORE_SPAWN_EGG = registerItem(
            "glimmer_spore_spawn_egg",
            () -> new ArchitecturySpawnEggItem(
                    EldritchRealmsEntities.GLIMMER_SPORE,
                    0x7D2FC7, // Primary Color
                    0xD2E274, // Secondary Color
                    new Item.Properties()
            ));


    private static <T extends Item> RegistrySupplier<T> registerItem(
            String name, Supplier<T> item) {

        return EldritchRealmsRegistries.ITEMS.register(name, item);
    }

    public static void registerItems() {
        EldritchRealms.LOGGER.info("Registering items for " + EldritchRealms.MOD_ID);
    }

}
