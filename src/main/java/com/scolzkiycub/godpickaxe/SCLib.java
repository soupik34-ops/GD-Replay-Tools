package com.scolzkiycub.godpickaxe;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class SCLib implements ModInitializer {
    public static final String MOD_ID = "god_pickaxe";

    private static final RegistryKey<Item> GOD_PICKAXE_KEY = RegistryKey.of(
        RegistryKeys.ITEM,
        Identifier.of(MOD_ID, "god_pickaxe")
    );

    public static final Item GOD_PICKAXE = Registry.register(
        Registries.ITEM,
        GOD_PICKAXE_KEY.getValue(),
        new Item(new Item.Settings()
            .registryKey(GOD_PICKAXE_KEY)
            .pickaxe(ToolMaterial.NETHERITE, 16.0F, -2.8F)
            .maxDamage(5000))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(entries -> entries.add(GOD_PICKAXE));
    }
}
