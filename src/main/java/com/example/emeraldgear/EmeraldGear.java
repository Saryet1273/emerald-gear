package com.example.emeraldgear;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;

public class EmeraldGear implements ModInitializer {
    // Характеристики меча: можно менять числа
    static final Tier TIER = new Tier() {
        public int getUses() { return 1200; }
        public float getSpeed() { return 8.0f; }
        public float getAttackDamageBonus() { return 3.0f; }
        public int getLevel() { return 3; }
        public int getEnchantmentValue() { return 22; }
        public Ingredient getRepairIngredient() { return Ingredient.of(Items.EMERALD); }
    };

    // Характеристики брони. Порядок: ботинки, поножи, нагрудник, шлем
    static final ArmorMaterial ARMOR = new ArmorMaterial() {
        final int[] base = {13, 15, 16, 11};
        final int[] defense = {3, 6, 8, 3};
        public int getDurabilityForSlot(EquipmentSlot s) { return base[s.getIndex()] * 30; }
        public int getDefenseForSlot(EquipmentSlot s) { return defense[s.getIndex()]; }
        public int getEnchantmentValue() { return 22; }
        public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_DIAMOND; }
        public Ingredient getRepairIngredient() { return Ingredient.of(Items.EMERALD); }
        public String getName() { return "emerald"; }
        public float getToughness() { return 2.0f; }
        public float getKnockbackResistance() { return 0.0f; }
    };

    static Item.Properties props() {
        return new Item.Properties().tab(CreativeModeTab.TAB_COMBAT);
    }

    static void add(String name, Item item) {
        Registry.register(Registry.ITEM, new ResourceLocation("emeraldgear", name), item);
    }

    @Override
    public void onInitialize() {
        add("emerald_sword", new SwordItem(TIER, 3, -2.4f, props()));
        add("emerald_helmet", new ArmorItem(ARMOR, EquipmentSlot.HEAD, props()));
        add("emerald_chestplate", new ArmorItem(ARMOR, EquipmentSlot.CHEST, props()));
        add("emerald_leggings", new ArmorItem(ARMOR, EquipmentSlot.LEGS, props()));
        add("emerald_boots", new ArmorItem(ARMOR, EquipmentSlot.FEET, props()));
    }
}
