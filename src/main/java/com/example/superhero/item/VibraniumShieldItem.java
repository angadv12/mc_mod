package com.example.superhero.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShieldItem;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.UUID;

public class VibraniumShieldItem extends ShieldItem {
    private static final UUID SPEED_UUID = UUID.fromString("6af95b6f-9a9f-4e4e-9f8d-6f4b6d1a1f20");
    private static final EntityAttributeModifier SPEED_MODIFIER = new EntityAttributeModifier(
            SPEED_UUID,
            "Vibranium shield speed",
            0.25,
            EntityAttributeModifier.Operation.MULTIPLY_TOTAL
    );

    public VibraniumShieldItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        TypedActionResult<ItemStack> result = super.use(world, user, hand);
        if (!world.isClient) {
            world.playSoundFromEntity(null, user, SoundEvents.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 0.9f, 1.2f);
            applySpeedModifier(user);
        }
        return result;
    }

    @Override
    public void onStoppedUsing(ItemStack stack, World world, net.minecraft.entity.LivingEntity user, int remainingUseTicks) {
        super.onStoppedUsing(stack, world, user, remainingUseTicks);
        if (!world.isClient && user instanceof PlayerEntity player) {
            removeSpeedModifier(player);
        }
    }

    @Override
    public void usageTick(World world, net.minecraft.entity.LivingEntity user, ItemStack stack, int remainingUseTicks) {
        super.usageTick(world, user, stack, remainingUseTicks);
        if (!world.isClient && user instanceof PlayerEntity player) {
            applySpeedModifier(player);
            if (world instanceof ServerWorld serverWorld && remainingUseTicks % 4 == 0) {
                serverWorld.spawnParticles(
                        ParticleTypes.ELECTRIC_SPARK,
                        user.getX(),
                        user.getEyeY() - 0.2,
                        user.getZ(),
                        3,
                        0.2,
                        0.2,
                        0.2,
                        0.01
                );
            }
        }
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);
        if (!world.isClient && entity instanceof PlayerEntity player) {
            if (!player.isUsingItem() || player.getActiveItem() != stack) {
                removeSpeedModifier(player);
            }
        }
    }

    private void applySpeedModifier(PlayerEntity player) {
        EntityAttributeInstance instance = player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
        if (instance != null && instance.getModifier(SPEED_UUID) == null) {
            instance.addTemporaryModifier(SPEED_MODIFIER);
        }
    }

    private void removeSpeedModifier(PlayerEntity player) {
        EntityAttributeInstance instance = player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
        if (instance != null && instance.getModifier(SPEED_UUID) != null) {
            instance.removeModifier(SPEED_UUID);
        }
    }
}
