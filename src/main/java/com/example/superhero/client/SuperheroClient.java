package com.example.superhero.client;

import com.example.superhero.network.ModNetworking;
import com.example.superhero.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SuperheroClient implements ClientModInitializer {
    private static KeyBinding FLIGHT_KEY;

    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.MJOLNIR, FlyingItemEntityRenderer::new);

        FLIGHT_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.superhero.tech_genius_flight",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "category.superhero"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (FLIGHT_KEY.wasPressed()) {
                if (client.player != null) {
                    ClientPlayNetworking.send(ModNetworking.TECH_GENIUS_FLIGHT_ID, PacketByteBufs.create());
                }
            }
        });
    }
}
