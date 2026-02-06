package com.example.superhero.network;

import com.example.superhero.SuperheroMod;
import com.example.superhero.ability.TechGeniusFlightHandler;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;

public final class ModNetworking {
    public static final Identifier TECH_GENIUS_FLIGHT_ID = SuperheroMod.id("tech_genius_flight");

    private ModNetworking() {
    }

    public static void registerC2S() {
        ServerPlayNetworking.registerGlobalReceiver(TECH_GENIUS_FLIGHT_ID, (server, player, handler, buf, responseSender) ->
                server.execute(() -> TechGeniusFlightHandler.requestFlight(player))
        );
    }
}
