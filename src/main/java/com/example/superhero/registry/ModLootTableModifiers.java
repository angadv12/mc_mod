package com.example.superhero.registry;

import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.util.Identifier;

public final class ModLootTableModifiers {
    private static final Identifier DUNGEON_CHEST = new Identifier("minecraft", "chests/simple_dungeon");
    private static final Identifier MINESHAFT_CHEST = new Identifier("minecraft", "chests/abandoned_mineshaft");
    private static final Identifier STRONGHOLD_LIBRARY = new Identifier("minecraft", "chests/stronghold_library");
    private static final Identifier ZOMBIE = new Identifier("minecraft", "entities/zombie");
    private static final Identifier IRON_GOLEM = new Identifier("minecraft", "entities/iron_golem");

    private ModLootTableModifiers() {
    }

    public static void register() {
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            if (id.equals(DUNGEON_CHEST) || id.equals(MINESHAFT_CHEST) || id.equals(STRONGHOLD_LIBRARY)) {
                LootPool.Builder pool = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.25f))
                        .with(ItemEntry.builder(ModItems.RADIOACTIVE_ISOTOPE).weight(5))
                        .with(ItemEntry.builder(ModItems.SUPER_SOLDIER_SERUM).weight(3))
                        .with(ItemEntry.builder(ModItems.URU_METAL).weight(2))
                        .with(ItemEntry.builder(ModItems.ARC_REACTOR_CORE).weight(3));
                tableBuilder.pool(pool);
            }

            if (id.equals(ZOMBIE)) {
                LootPool.Builder pool = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.03f))
                        .with(ItemEntry.builder(ModItems.RADIOACTIVE_ISOTOPE));
                tableBuilder.pool(pool);
            }

            if (id.equals(IRON_GOLEM)) {
                LootPool.Builder pool = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.05f))
                        .with(ItemEntry.builder(ModItems.ARC_REACTOR_CORE));
                tableBuilder.pool(pool);
            }
        });
    }
}
