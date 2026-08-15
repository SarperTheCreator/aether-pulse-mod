package com.aetherpulse;

import net.fabricmc.api.ModInitializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public class AetherPulseMod implements ModInitializer {
    public static final String MOD_ID = "aetherpulse";

    // Özel Eşyamızın Tanımı
    public static final Item AETHER_CORE = new AetherCoreItem(new Item.Settings().maxCount(1).fireproof());

    @Override
    public void onInitialize() {
        // Eşyayı Oyuna Kaydetme
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "aether_core"), AETHER_CORE);

        // Kreatif Menüsünde (Tools sekmesine) Ekleme
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(content -> {
            content.add(AETHER_CORE);
        });
    }
}