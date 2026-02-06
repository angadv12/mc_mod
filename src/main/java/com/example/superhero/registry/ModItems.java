package com.example.superhero.registry;

import com.example.superhero.SuperheroMod;
import com.example.superhero.item.MjolnirItem;
import com.example.superhero.item.RepulsorGauntletItem;
import com.example.superhero.item.VibraniumShieldItem;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModItems {
    public static final Item TECH_GENIUS_HELMET = register("tech_genius_helmet",
            new ArmorItem(ModArmorMaterials.TECH_GENIUS, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item TECH_GENIUS_CHESTPLATE = register("tech_genius_chestplate",
            new ArmorItem(ModArmorMaterials.TECH_GENIUS, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item TECH_GENIUS_LEGGINGS = register("tech_genius_leggings",
            new ArmorItem(ModArmorMaterials.TECH_GENIUS, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item TECH_GENIUS_BOOTS = register("tech_genius_boots",
            new ArmorItem(ModArmorMaterials.TECH_GENIUS, ArmorItem.Type.BOOTS, new Item.Settings()));

    public static final Item TITAN_HELMET = register("titan_helmet",
            new ArmorItem(ModArmorMaterials.TITAN, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item TITAN_CHESTPLATE = register("titan_chestplate",
            new ArmorItem(ModArmorMaterials.TITAN, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item TITAN_LEGGINGS = register("titan_leggings",
            new ArmorItem(ModArmorMaterials.TITAN, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item TITAN_BOOTS = register("titan_boots",
            new ArmorItem(ModArmorMaterials.TITAN, ArmorItem.Type.BOOTS, new Item.Settings()));

    public static final Item PATRIOT_HELMET = register("patriot_helmet",
            new ArmorItem(ModArmorMaterials.PATRIOT, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item PATRIOT_CHESTPLATE = register("patriot_chestplate",
            new ArmorItem(ModArmorMaterials.PATRIOT, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item PATRIOT_LEGGINGS = register("patriot_leggings",
            new ArmorItem(ModArmorMaterials.PATRIOT, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item PATRIOT_BOOTS = register("patriot_boots",
            new ArmorItem(ModArmorMaterials.PATRIOT, ArmorItem.Type.BOOTS, new Item.Settings()));

    public static final Item THUNDER_GOD_HELMET = register("thunder_god_helmet",
            new ArmorItem(ModArmorMaterials.THUNDER_GOD, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item THUNDER_GOD_CHESTPLATE = register("thunder_god_chestplate",
            new ArmorItem(ModArmorMaterials.THUNDER_GOD, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item THUNDER_GOD_LEGGINGS = register("thunder_god_leggings",
            new ArmorItem(ModArmorMaterials.THUNDER_GOD, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item THUNDER_GOD_BOOTS = register("thunder_god_boots",
            new ArmorItem(ModArmorMaterials.THUNDER_GOD, ArmorItem.Type.BOOTS, new Item.Settings()));

    public static final Item REPULSOR_GAUNTLET = register("repulsor_gauntlet",
            new RepulsorGauntletItem(new Item.Settings().maxDamage(350)));

    public static final Item VIBRANIUM_SHIELD = register("vibranium_shield",
            new VibraniumShieldItem(new Item.Settings().maxDamage(950)));
    public static final Item MJOLNIR = register("mjolnir",
            new MjolnirItem(new Item.Settings().maxDamage(1250)));

    public static final Item RADIOACTIVE_ISOTOPE = register("radioactive_isotope",
            new Item(new Item.Settings()));
    public static final Item SUPER_SOLDIER_SERUM = register("super_soldier_serum",
            new Item(new Item.Settings()));
    public static final Item STABILIZED_SERUM = register("stabilized_serum",
            new Item(new Item.Settings()));
    public static final Item URU_METAL = register("uru_metal",
            new Item(new Item.Settings()));
    public static final Item ARC_REACTOR_CORE = register("arc_reactor_core",
            new Item(new Item.Settings()));
    public static final Item REFINED_URU_METAL = register("refined_uru_metal",
            new Item(new Item.Settings()));
    public static final Item CHARGED_ARC_REACTOR_CORE = register("charged_arc_reactor_core",
            new Item(new Item.Settings()));

    private ModItems() {
    }

    public static void register() {
        // Force class loading.
    }

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, SuperheroMod.id(name), item);
    }
}
