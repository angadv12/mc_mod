package com.example.superhero.registry;

import com.example.superhero.SuperheroMod;
import com.example.superhero.entity.MjolnirEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModEntities {
    public static final EntityType<MjolnirEntity> MJOLNIR = Registry.register(
            Registries.ENTITY_TYPE,
            SuperheroMod.id("mjolnir"),
            EntityType.Builder.<MjolnirEntity>create(MjolnirEntity::new, SpawnGroup.MISC)
                    .setDimensions(0.5f, 0.5f)
                    .maxTrackingRange(4)
                    .trackingTickInterval(10)
                    .build("mjolnir")
    );

    private ModEntities() {
    }

    public static void register() {
        // Force class loading.
    }
}
