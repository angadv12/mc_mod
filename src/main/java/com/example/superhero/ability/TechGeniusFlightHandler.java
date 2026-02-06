package com.example.superhero.ability;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class TechGeniusFlightHandler {
    private static final int FLIGHT_TICKS = 20 * 8;
    private static final int COOLDOWN_TICKS = 20 * 12;
    private static final int CHESTPLATE_DAMAGE = 5;

    private static final Map<UUID, Integer> ACTIVE_FLIGHT = new HashMap<>();
    private static final Map<UUID, Integer> COOLDOWN = new HashMap<>();
    private static final Set<UUID> FORCED_FLIGHT = new HashSet<>();

    private TechGeniusFlightHandler() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(TechGeniusFlightHandler::tick);
    }

    public static void requestFlight(ServerPlayerEntity player) {
        if (!TechGeniusUtil.isWearingFullSet(player)) {
            return;
        }

        UUID id = player.getUuid();
        if (COOLDOWN.getOrDefault(id, 0) > 0) {
            return;
        }

        ItemStack chest = player.getEquippedStack(EquipmentSlot.CHEST);
        if (chest.isDamageable()) {
            chest.damage(CHESTPLATE_DAMAGE, player, p -> p.sendEquipmentBreakStatus(EquipmentSlot.CHEST));
        }

        startFlight(player);
        COOLDOWN.put(id, COOLDOWN_TICKS);
    }

    private static void startFlight(ServerPlayerEntity player) {
        UUID id = player.getUuid();
        if (!player.isCreative() && !player.isSpectator()) {
            player.getAbilities().allowFlying = true;
            player.getAbilities().flying = true;
            player.sendAbilitiesUpdate();
            FORCED_FLIGHT.add(id);
        }
        ACTIVE_FLIGHT.put(id, FLIGHT_TICKS);
    }

    private static void stopFlight(ServerPlayerEntity player) {
        UUID id = player.getUuid();
        if (FORCED_FLIGHT.remove(id) && !player.isCreative() && !player.isSpectator()) {
            player.getAbilities().flying = false;
            player.getAbilities().allowFlying = false;
            player.sendAbilitiesUpdate();
        }
    }

    private static void tick(MinecraftServer server) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (TechGeniusUtil.isWearingFullSet(player)) {
                player.fallDistance = 0.0f;
            }
        }

        Iterator<Map.Entry<UUID, Integer>> activeIterator = ACTIVE_FLIGHT.entrySet().iterator();
        while (activeIterator.hasNext()) {
            Map.Entry<UUID, Integer> entry = activeIterator.next();
            UUID id = entry.getKey();
            ServerPlayerEntity player = server.getPlayerManager().getPlayer(id);

            int remaining = entry.getValue() - 1;
            boolean wearing = player != null && TechGeniusUtil.isWearingFullSet(player);
            if (player == null || remaining <= 0 || !wearing) {
                if (player != null) {
                    stopFlight(player);
                }
                activeIterator.remove();
            } else {
                entry.setValue(remaining);
            }
        }

        Iterator<Map.Entry<UUID, Integer>> cooldownIterator = COOLDOWN.entrySet().iterator();
        while (cooldownIterator.hasNext()) {
            Map.Entry<UUID, Integer> entry = cooldownIterator.next();
            int remaining = entry.getValue() - 1;
            if (remaining <= 0) {
                cooldownIterator.remove();
            } else {
                entry.setValue(remaining);
            }
        }
    }
}
