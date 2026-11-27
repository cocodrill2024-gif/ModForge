package com.arcane.item;

import com.arcane.Arcanedepths;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    // Register your custom items here.
    public static final Item ARCANE_CRYSTAL = registerItem("arcane_crystal",
            new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM,
                Identifier.of(Arcanedepths.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Arcanedepths.LOGGER.info("Registering items for Arcane Depths");
    }
}
