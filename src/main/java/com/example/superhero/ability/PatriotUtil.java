package com.example.superhero.ability;

import com.example.superhero.registry.ModItems;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public final class PatriotUtil {
    private PatriotUtil() {
    }

    public static boolean isWearingFullSet(PlayerEntity player) {
        ItemStack head = player.getEquippedStack(EquipmentSlot.HEAD);
        ItemStack chest = player.getEquippedStack(EquipmentSlot.CHEST);
        ItemStack legs = player.getEquippedStack(EquipmentSlot.LEGS);
        ItemStack feet = player.getEquippedStack(EquipmentSlot.FEET);

        return head.isOf(ModItems.PATRIOT_HELMET)
                && chest.isOf(ModItems.PATRIOT_CHESTPLATE)
                && legs.isOf(ModItems.PATRIOT_LEGGINGS)
                && feet.isOf(ModItems.PATRIOT_BOOTS);
    }
}
