package com.example.superhero.item;

import com.example.superhero.entity.MjolnirEntity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.UseAction;
import net.minecraft.world.World;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class MjolnirItem extends Item {
    private static final int MIN_CHARGE_TICKS = 10;

    public MjolnirItem(Settings settings) {
        super(settings);
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.SPEAR;
    }

    @Override
    public int getMaxUseTime(ItemStack stack) {
        return 72000;
    }

    @Override
    public void onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
        if (!(user instanceof PlayerEntity player)) {
            return;
        }

        int usedTicks = getMaxUseTime(stack) - remainingUseTicks;
        if (usedTicks < MIN_CHARGE_TICKS) {
            return;
        }

        if (!world.isClient) {
            ItemStack thrownStack = stack.copy();
            thrownStack.damage(1, player, p -> p.sendToolBreakStatus(user.getActiveHand()));
            thrownStack.addEnchantment(Enchantments.LOYALTY, 3);

            MjolnirEntity entity = new MjolnirEntity(world, player, thrownStack);
            entity.setVelocity(player, player.getPitch(), player.getYaw(), 0.0f, 2.6f, 1.0f);
            world.spawnEntity(entity);
            world.playSoundFromEntity(null, entity, SoundEvents.ITEM_TRIDENT_THROW, SoundCategory.PLAYERS, 1.0f, 1.0f);

            if (!player.getAbilities().creativeMode) {
                player.getInventory().removeOne(stack);
            }
        }

        player.incrementStat(Stats.USED.getOrCreateStat(this));
    }

    @Override
    public ItemStack getDefaultStack() {
        ItemStack stack = super.getDefaultStack();
        stack.addEnchantment(Enchantments.LOYALTY, 3);
        return stack;
    }

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return false;
    }
}
