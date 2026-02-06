package com.example.superhero.registry;

import com.example.superhero.SuperheroMod;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Util;

import java.util.EnumMap;

public final class ModArmorMaterials {
    public static final ArmorMaterial TECH_GENIUS = new SimpleArmorMaterial(
            "tech_genius",
            27,
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.HELMET, 3);
                map.put(ArmorItem.Type.CHESTPLATE, 8);
                map.put(ArmorItem.Type.LEGGINGS, 6);
                map.put(ArmorItem.Type.BOOTS, 3);
            }),
            18,
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            Ingredient.ofItems(Items.IRON_INGOT),
            2.0f,
            0.1f
    );

    public static final ArmorMaterial TITAN = new SimpleArmorMaterial(
            "titan",
            30,
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.HELMET, 3);
                map.put(ArmorItem.Type.CHESTPLATE, 8);
                map.put(ArmorItem.Type.LEGGINGS, 6);
                map.put(ArmorItem.Type.BOOTS, 3);
            }),
            10,
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            Ingredient.ofItems(Items.SLIME_BALL),
            1.0f,
            0.0f
    );

    public static final ArmorMaterial PATRIOT = new SimpleArmorMaterial(
            "patriot",
            25,
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.HELMET, 2);
                map.put(ArmorItem.Type.CHESTPLATE, 6);
                map.put(ArmorItem.Type.LEGGINGS, 5);
                map.put(ArmorItem.Type.BOOTS, 2);
            }),
            14,
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            Ingredient.ofItems(Items.IRON_INGOT),
            1.0f,
            0.0f
    );

    public static final ArmorMaterial THUNDER_GOD = new SimpleArmorMaterial(
            "thunder_god",
            30,
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.HELMET, 3);
                map.put(ArmorItem.Type.CHESTPLATE, 8);
                map.put(ArmorItem.Type.LEGGINGS, 6);
                map.put(ArmorItem.Type.BOOTS, 3);
            }),
            18,
            SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
            Ingredient.ofItems(Items.NETHERITE_INGOT),
            2.0f,
            0.1f
    );

    private ModArmorMaterials() {
    }

    public static void register() {
        // Force class loading.
    }

    private static final class SimpleArmorMaterial implements ArmorMaterial {
        private static final EnumMap<ArmorItem.Type, Integer> BASE_DURABILITY = Util.make(
                new EnumMap<>(ArmorItem.Type.class),
                map -> {
                    map.put(ArmorItem.Type.BOOTS, 13);
                    map.put(ArmorItem.Type.LEGGINGS, 15);
                    map.put(ArmorItem.Type.CHESTPLATE, 16);
                    map.put(ArmorItem.Type.HELMET, 11);
                }
        );

        private final String name;
        private final int durabilityMultiplier;
        private final EnumMap<ArmorItem.Type, Integer> protectionAmounts;
        private final int enchantability;
        private final SoundEvent equipSound;
        private final Ingredient repairIngredient;
        private final float toughness;
        private final float knockbackResistance;

        private SimpleArmorMaterial(
                String name,
                int durabilityMultiplier,
                EnumMap<ArmorItem.Type, Integer> protectionAmounts,
                int enchantability,
                SoundEvent equipSound,
                Ingredient repairIngredient,
                float toughness,
                float knockbackResistance
        ) {
            this.name = name;
            this.durabilityMultiplier = durabilityMultiplier;
            this.protectionAmounts = protectionAmounts;
            this.enchantability = enchantability;
            this.equipSound = equipSound;
            this.repairIngredient = repairIngredient;
            this.toughness = toughness;
            this.knockbackResistance = knockbackResistance;
        }

        @Override
        public int getDurability(ArmorItem.Type type) {
            return BASE_DURABILITY.get(type) * this.durabilityMultiplier;
        }

        @Override
        public int getProtection(ArmorItem.Type type) {
            return this.protectionAmounts.get(type);
        }

        @Override
        public int getEnchantability() {
            return this.enchantability;
        }

        @Override
        public SoundEvent getEquipSound() {
            return this.equipSound;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return this.repairIngredient;
        }

        @Override
        public String getName() {
            return SuperheroMod.MOD_ID + ":" + this.name;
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
}
