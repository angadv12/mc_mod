package com.example.superhero.ability;

import com.example.superhero.registry.ModItems;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public final class TechGeniusUtil {
    private TechGeniusUtil() {
    }

    public static boolean isWearingFullSet(PlayerEntity player) {
        ItemStack head = player.getEquippedStack(EquipmentSlot.HEAD);
        ItemStack chest = player.getEquippedStack(EquipmentSlot.CHEST);
        ItemStack legs = player.getEquippedStack(EquipmentSlot.LEGS);
        ItemStack feet = player.getEquippedStack(EquipmentSlot.FEET);

        return head.isOf(ModItems.TECH_GENIUS_HELMET)
                && chest.isOf(ModItems.TECH_GENIUS_CHESTPLATE)
                && legs.isOf(ModItems.TECH_GENIUS_LEGGINGS)
                && feet.isOf(ModItems.TECH_GENIUS_BOOTS);
    }
}
