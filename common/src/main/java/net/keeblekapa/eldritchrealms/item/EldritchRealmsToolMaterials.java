package net.keeblekapa.eldritchrealms.item;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import java.util.function.Supplier;

public enum EldritchRealmsToolMaterials implements Tier {

    SHADOWSTEEL("shadowsteel", 5, 2560, 9.5f, 4.5f, 18,
            () -> Ingredient.of(EldritchRealmsItems.SHADOWSTEEL_INGOT.get())),

    HALLOW_GOLD("hallow_gold", 3, 640, 20.0f, 3.5f, 26,
            () -> Ingredient.of(EldritchRealmsItems.HALLOW_GOLD_INGOT.get())),

    ENIGMATIC_IRON("enigmatic_iron", 4, 1532, 9.0f, 4.0f, 18,
            () -> Ingredient.of(EldritchRealmsItems.ENIGMATIC_IRON_INGOT.get()))

    ;



    private final String name;
    private final int miningLevel;
    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Supplier<Ingredient> repairIngredient;

    private EldritchRealmsToolMaterials(String name, int miningLevel, int itemDurability, float miningSpeed,
                                       float attackDamage, int enchantability, Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.miningLevel = miningLevel;
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = repairIngredient;
    }


    public String getName() {
        return EldritchRealms.MOD_ID + ":" + this.name;
    }

    @Override
    public int getUses() {
        return this.itemDurability;
    }

    @Override
    public float getSpeed() {
        return this.miningSpeed;
    }

    @Override
    public float getAttackDamageBonus() {
        return this.attackDamage;
    }

    @Override
    public int getLevel() {
        return this.miningLevel;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }
}
