/*
 * Copyright (C) 2026 70660
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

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
