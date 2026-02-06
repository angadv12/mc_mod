package com.example.superhero.entity;

import com.example.superhero.registry.ModEntities;
import com.example.superhero.registry.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

public class MjolnirEntity extends ThrownItemEntity {
    private static final float RETURN_SPEED = 1.6f;
    private static final double RETURN_DISTANCE = 1.5;
    private static final int MAX_FLIGHT_TICKS = 40;
    private static final float IMPACT_DAMAGE = 8.0f;

    private boolean returning;
    private int flightTicks;
    private boolean struck;

    public MjolnirEntity(EntityType<? extends MjolnirEntity> entityType, World world) {
        super(entityType, world);
    }

    public MjolnirEntity(World world, LivingEntity owner, ItemStack stack) {
        super(ModEntities.MJOLNIR, owner, world);
        this.setItem(stack);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.MJOLNIR;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) {
            return;
        }

        if (!this.isGlowing()) {
            this.setGlowing(true);
        }

        flightTicks++;
        if (!returning && flightTicks > MAX_FLIGHT_TICKS) {
            startReturn();
        }

        if (this.getWorld() instanceof ServerWorld serverWorld && serverWorld.getTime() % 2 == 0) {
            serverWorld.spawnParticles(
                    ParticleTypes.ELECTRIC_SPARK,
                    this.getX(),
                    this.getY() + 0.2,
                    this.getZ(),
                    returning ? 4 : 2,
                    0.15,
                    0.15,
                    0.15,
                    0.02
            );
        }

        if (returning) {
            Entity owner = getOwner();
            if (!(owner instanceof LivingEntity livingOwner) || !owner.isAlive()) {
                this.dropStack(this.getStack());
                this.discard();
                return;
            }

            Vec3d targetPos = livingOwner.getEyePos();
            Vec3d toOwner = targetPos.subtract(this.getPos());
            double distance = toOwner.length();
            if (distance < RETURN_DISTANCE) {
                if (livingOwner instanceof PlayerEntity player) {
                    ItemStack stack = this.getStack();
                    if (!player.getInventory().insertStack(stack)) {
                        player.dropItem(stack, false);
                    }
                } else {
                    this.dropStack(this.getStack());
                }
                this.discard();
                return;
            }

            Vec3d velocity = toOwner.normalize().multiply(RETURN_SPEED);
            this.setVelocity(velocity);
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        Entity target = entityHitResult.getEntity();
        Entity owner = getOwner();
        DamageSource source = this.getDamageSources().thrown(this, owner);
        target.damage(source, IMPACT_DAMAGE);
        strikeLightning(target, owner);
        startReturn();
    }

    @Override
    protected void onBlockHit(BlockHitResult blockHitResult) {
        super.onBlockHit(blockHitResult);
        startReturn();
    }

    private void strikeLightning(Entity target, Entity owner) {
        if (struck || !(getWorld() instanceof ServerWorld serverWorld)) {
            return;
        }
        struck = true;
        LightningEntity lightning = EntityType.LIGHTNING_BOLT.create(serverWorld);
        if (lightning == null) {
            return;
        }
        lightning.refreshPositionAfterTeleport(target.getX(), target.getY(), target.getZ());
        if (owner instanceof ServerPlayerEntity player) {
            lightning.setChanneler(player);
        }
        serverWorld.spawnEntity(lightning);
        serverWorld.emitGameEvent(GameEvent.LIGHTNING_STRIKE, target.getPos(), GameEvent.Emitter.of(lightning));
    }

    private void startReturn() {
        if (!returning) {
            returning = true;
            this.setNoGravity(true);
            this.noClip = true;
            this.getWorld().playSoundFromEntity(null, this, SoundEvents.ITEM_TRIDENT_RETURN, SoundCategory.PLAYERS, 1.0f, 1.0f);
        }
    }
}
