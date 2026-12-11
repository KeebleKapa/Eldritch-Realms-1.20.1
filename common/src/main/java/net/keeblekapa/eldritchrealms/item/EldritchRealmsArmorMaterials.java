package net.keeblekapa.eldritchrealms.item;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import java.util.function.Supplier;

public enum EldritchRealmsArmorMaterials implements ArmorMaterial {
        SHADOWSTEEL("shadowsteel", 42, new int[] {11, 16, 15, 13}, 18,
                SoundEvents.ARMOR_EQUIP_IRON, 2f, 0.05f, () -> Ingredient.of(EldritchRealmsItems.SHADOWSTEEL_INGOT.get())),

        ENIGMATIC_IRON("enigmatic_iron", 38, new int[] {9, 14, 12, 11}, 18,
                SoundEvents.ARMOR_EQUIP_IRON, 1.75f, 0.025f, () -> Ingredient.of(EldritchRealmsItems.ENIGMATIC_IRON_INGOT.get())),

        HALLOW_GOLD("hallow_gold", 32, new int[] {7, 12, 10, 9}, 26,
                SoundEvents.ARMOR_EQUIP_GOLD, 0, 0, () -> Ingredient.of(EldritchRealmsItems.HALLOW_GOLD_INGOT.get()))
    ;


    private final String name;
    private final int durabilityMultiplier;
    private final int enchantability;
    private final int[] protectionAmounts;
    private final SoundEvent equipSound;
    private final float toughness;
    private final float knockbackResistance;
    private final Supplier<Ingredient> repairIngredient;

    private static final int[] BASE_DURABILITY = { 11, 16, 15, 13 };

    EldritchRealmsArmorMaterials(String name, int durabilityMultiplier, int[] protectionAmounts, int enchantability, SoundEvent equipSound,
                                 float toughness, float knockbackResistance, Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.enchantability = enchantability;
        this.protectionAmounts = protectionAmounts;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
    }


    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return BASE_DURABILITY[type.ordinal()] * this.durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return protectionAmounts[type.ordinal()];
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantability;
    }

    @Override
    public SoundEvent getEquipSound() {
        return this.equipSound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public String getName() {
        return EldritchRealms.MOD_ID + ":" + this.name;
    }

    @Override
    public float getToughness() {
        return this.toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return this.knockbackResistance;
    }
}
