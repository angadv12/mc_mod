package com.example.superhero.ability;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

public final class TitanAbilityHandler {
    private static final int EFFECT_DURATION_TICKS = 20 * 11;

    private TitanAbilityHandler() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(TitanAbilityHandler::tick);
    }

    private static void tick(MinecraftServer server) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (TitanUtil.isWearingFullSet(player)) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, EFFECT_DURATION_TICKS, 1, true, false, true));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, EFFECT_DURATION_TICKS, 1, true, false, true));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, EFFECT_DURATION_TICKS, 0, true, false, true));
            }
        }
    }
}
