package com.scolzkiycub.godpickaxe;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class GodPickaxe implements ModInitializer {
    public static final String MOD_ID = "god_pickaxe";
    public static final Item RUBY = Registry.register(
        Registries.ITEM, Identifier.of(MOD_ID, "ruby"),
        new Item(new Item.Settings())
    );
    public static final Item GOD_PICKAXE = Registry.register(
        Registries.ITEM, Identifier.of(MOD_ID, "god_pickaxe"),
        new PickaxeItem(ToolMaterial.NETHERITE, 16.0F, -2.8F,
            new Item.Settings().maxDamage(5000))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
            .register(entries -> entries.add(RUBY));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(entries -> entries.add(GOD_PICKAXE));
    }
}
