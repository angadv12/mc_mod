package com.example.superhero;

import com.example.superhero.ability.TechGeniusFlightHandler;
import com.example.superhero.ability.PatriotAbilityHandler;
import com.example.superhero.ability.TitanAbilityHandler;
import com.example.superhero.network.ModNetworking;
import com.example.superhero.registry.ModArmorMaterials;
import com.example.superhero.registry.ModEntities;
import com.example.superhero.registry.ModItems;
import com.example.superhero.registry.ModLootTableModifiers;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SuperheroMod implements ModInitializer {
    public static final String MOD_ID = "superhero";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModArmorMaterials.register();
        ModEntities.register();
        ModItems.register();
        ModNetworking.registerC2S();
        TechGeniusFlightHandler.register();
        TitanAbilityHandler.register();
        PatriotAbilityHandler.register();
        ModLootTableModifiers.register();
    }

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }
}
