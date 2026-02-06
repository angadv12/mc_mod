package com.example.superhero.item;

import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class RepulsorGauntletItem extends Item {
    private static final int COOLDOWN_TICKS = 10;

    public RepulsorGauntletItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.getItemCooldownManager().isCoolingDown(this)) {
            return TypedActionResult.fail(stack);
        }

        if (!world.isClient) {
            Vec3d look = user.getRotationVec(1.0f);
            SmallFireballEntity fireball = new SmallFireballEntity(world, user, look.x, look.y, look.z);
            fireball.setPosition(
                    user.getX() + look.x * 1.5,
                    user.getEyeY() - 0.1,
                    user.getZ() + look.z * 1.5
            );
            fireball.setVelocity(look.x, look.y, look.z, 1.5f, 0.0f);
            world.spawnEntity(fireball);

            stack.damage(1, user, p -> p.sendToolBreakStatus(hand));
            user.getItemCooldownManager().set(this, COOLDOWN_TICKS);
        }

        user.swingHand(hand);
        return TypedActionResult.success(stack, world.isClient());
    }
}
