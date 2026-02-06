package com.example.superhero.ability;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.UUID;

public final class PatriotAbilityHandler {
    private static final UUID KNOCKBACK_UUID = UUID.fromString("b0c4f2c4-8d9b-4f6e-96b4-93dbba871d1f");
    private static final EntityAttributeModifier KNOCKBACK_MODIFIER = new EntityAttributeModifier(
            KNOCKBACK_UUID,
            "Patriot knockback resistance",
            0.5,
            EntityAttributeModifier.Operation.ADDITION
    );

    private PatriotAbilityHandler() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(PatriotAbilityHandler::tick);
    }

    private static void tick(MinecraftServer server) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            EntityAttributeInstance instance = player.getAttributeInstance(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE);
            if (instance == null) {
                continue;
            }

            if (PatriotUtil.isWearingFullSet(player)) {
                if (instance.getModifier(KNOCKBACK_UUID) == null) {
                    instance.addTemporaryModifier(KNOCKBACK_MODIFIER);
                }
            } else if (instance.getModifier(KNOCKBACK_UUID) != null) {
                instance.removeModifier(KNOCKBACK_UUID);
            }
        }
    }
}
