package com.eternalgalaxymod.item;

import com.eternalgalaxymod.EternalGalaxyMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item COPPER_POWDER = registerItems("powder/copper_powder", new Item(new Item.Settings()));

    public static final Item PYRITE = registerItems("mineral/pyrite", new Item(new Item.Settings()));
    public static  Item registerItems(String id, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(EternalGalaxyMod.MOD_ID, id) ,item);
    }

    public static void registerItems() {
    }
}
