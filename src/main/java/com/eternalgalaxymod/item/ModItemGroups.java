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
import com.eternalgalaxymod.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final RegistryKey<ItemGroup> ETERNAL_GALAXY_NATURAL_ITEMS_GROUP = register("eternal_galaxy_natural_items_group");
    public static final RegistryKey<ItemGroup> ETERNAL_GALAXY_NATURAL_BLOCKS_GROUP = register("eternal_galaxy_natural_blocks_group");
    private static RegistryKey<ItemGroup> register(String id) {
        return RegistryKey.of(RegistryKeys.ITEM_GROUP, new Identifier(EternalGalaxyMod.MOD_ID, id));
    }

    public static void registerGroups() {
        Registry.register(
                Registries.ITEM_GROUP,
                ETERNAL_GALAXY_NATURAL_ITEMS_GROUP,
                ItemGroup.create(null,-1)
                        .displayName(Text.translatable("itemGroup.eternal_galaxy_natural_items_group"))
                        .icon(() -> new ItemStack(ModItems.COPPER_POWDER))
                        .entries((displayContext, entries) -> {
                            entries.add(ModItems.COPPER_POWDER);
                            entries.add(ModItems.PYRITE);
                        })
                        .build()
        );

        Registry.register(
                Registries.ITEM_GROUP,
                ETERNAL_GALAXY_NATURAL_BLOCKS_GROUP,
                ItemGroup.create(null,-1)
                        .displayName(Text.translatable("itemGroup.eternal_galaxy_natural_blocks_group"))
                        .icon(() -> new ItemStack(ModBlocks.CHALCOPYRITE_ORE))
                        .entries((displayContext, entries) -> {
                            // sediment
                            entries.add(ModBlocks.BOULDER_CLAY);
                            entries.add(ModBlocks.LOESS);
                            entries.add(ModBlocks.PEAT);
                            entries.add(ModBlocks.LATERITE);
                            entries.add(ModBlocks.KAOLIN);
                            entries.add(ModBlocks.BENTONITE);

                            // rock - sedimentary
                            // shale
                            entries.add(ModBlocks.SHALE);
                            entries.add(ModBlocks.BLACK_SHALE);
                            entries.add(ModBlocks.BITUMINOUS_SHALE);
                            entries.add(ModBlocks.OIL_SHALE);
                            // sandstone
                            entries.add(ModBlocks.SANDSTONE);
                            entries.add(ModBlocks.GLAUCONITIC_SANDSTONE);
                            entries.add(ModBlocks.RED_SANDSTONE);
                            entries.add(ModBlocks.MILLET_SEED_SANDSTONE);
                            entries.add(ModBlocks.MICACEOUS_SANDSTONE);
                            entries.add(ModBlocks.LIMONITIC_SANDSTONE);
                            entries.add(ModBlocks.GREYWACKE);
                            entries.add(ModBlocks.ARKOSE);
                            // gritstone
                            entries.add(ModBlocks.QUARTZ_GRITSTONE);
                            entries.add(ModBlocks.FELDSPATHIC_GRITSTONE);
                            // mudstone / siltstone
                            entries.add(ModBlocks.SILTSTONE);
                            entries.add(ModBlocks.MUDSTONE);
                            entries.add(ModBlocks.CALCAREOUS_MUDSTONE);
                            // marl
                            entries.add(ModBlocks.RED_MARL);
                            entries.add(ModBlocks.GREEN_MARL);
                            // limestone
                            entries.add(ModBlocks.LIMESTONE);
                            entries.add(ModBlocks.CHALK);
                            entries.add(ModBlocks.RED_CHALK);
                            entries.add(ModBlocks.OOLITIC_LIMESTONE);
                            entries.add(ModBlocks.PISOLITIC_LIMESTONE);
                            entries.add(ModBlocks.COQUINA);
                            entries.add(ModBlocks.STROMATOLITE);
                            entries.add(ModBlocks.REEF_LIMESTONE);
                            // dolostone
                            entries.add(ModBlocks.DOLOSTONE);
                            // evaporite
                            entries.add(ModBlocks.ROCK_SALT);
                            entries.add(ModBlocks.ROCK_GYPSUM);
                            entries.add(ModBlocks.ANHYDRITE);
                            // coal
                            entries.add(ModBlocks.BITUMINOUS_COAL);
                            entries.add(ModBlocks.ANTHRACITE);
                            entries.add(ModBlocks.LIGNITE);
                            entries.add(ModBlocks.JET);
                            // chert
                            entries.add(ModBlocks.CHERT);
                            // diatomite
                            entries.add(ModBlocks.DIATOMITE);
                            // radiolarite
                            entries.add(ModBlocks.RADIOLARITE);
                            // geyserite
                            entries.add(ModBlocks.GEYSERITE);
                            // phosphorite
                            entries.add(ModBlocks.PHOSPHORITE);
                            // potash rock
                            entries.add(ModBlocks.POTASH_ROCK);
                            // tufa
                            entries.add(ModBlocks.TUFA);
                            // travertine
                            entries.add(ModBlocks.TRAVERTINE);
                            // banded iron formation
                            entries.add(ModBlocks.BANDED_IRON_FORMATION);
                            // tillite
                            entries.add(ModBlocks.TILLITE);
                            // bauxite
                            entries.add(ModBlocks.BAUXITE);
                            // conglomerate
                            entries.add(ModBlocks.QUARTZ_CONGLOMERATE);
                            entries.add(ModBlocks.POLYGENETIC_CONGLOMERATE);
                            // breccia
                            entries.add(ModBlocks.BRECCIA);
                            entries.add(ModBlocks.LIMESTONE_BRECCIA);
                            // orthoquartzite
                            entries.add(ModBlocks.PINK_ORTHOQUARTZITE);
                            entries.add(ModBlocks.GREY_ORTHOQUARTZITE);

                            // rock - igneous
                            // granite
                            entries.add(ModBlocks.GRANITE);
                            entries.add(ModBlocks.PINK_GRANITE);
                            entries.add(ModBlocks.WHITE_GRANITE);
                            entries.add(ModBlocks.PORPHYRITIC_GRANITE);
                            entries.add(ModBlocks.GRAPHIC_GRANITE);
                            entries.add(ModBlocks.HORNBLENDE_GRANITE);
                            entries.add(ModBlocks.WHITE_MICROGRANITE);
                            entries.add(ModBlocks.PINK_MICROGRANITE);
                            entries.add(ModBlocks.PORPHYRITIC_MICROGRANITE);
                            // diorite / granodiorite
                            entries.add(ModBlocks.DIORITE);
                            entries.add(ModBlocks.PINK_GRANODIORITE);
                            entries.add(ModBlocks.WHITE_GRANODIORITE);
                            entries.add(ModBlocks.TONALITE);
                            // gabbro
                            entries.add(ModBlocks.GABBRO);
                            entries.add(ModBlocks.LAYERED_GABBRO);
                            entries.add(ModBlocks.OLIVINE_GABBRO);
                            entries.add(ModBlocks.LEUCOGABBRO);
                            entries.add(ModBlocks.BOJITE);
                            // pegmatite
                            entries.add(ModBlocks.PEGMATITE);
                            entries.add(ModBlocks.FELDSPAR_PEGMATITE);
                            entries.add(ModBlocks.MICA_PEGMATITE);
                            entries.add(ModBlocks.TOURMALINE_PEGMATITE);
                            // peridotite
                            entries.add(ModBlocks.DUNITE);
                            entries.add(ModBlocks.GARNET_PERIDOTITE);
                            entries.add(ModBlocks.HARZBURGITE);
                            entries.add(ModBlocks.LHERZOLITE);
                            // basalt
                            entries.add(ModBlocks.BASALT);
                            entries.add(ModBlocks.PORPHYRITIC_BASALT);
                            entries.add(ModBlocks.VESICULAR_BASALT);
                            // andesite
                            entries.add(ModBlocks.ANDESITE);
                            entries.add(ModBlocks.PORPHYRITIC_ANDESITE);
                            // rhyolite / dacite
                            entries.add(ModBlocks.RHYOLITE);
                            entries.add(ModBlocks.BANDED_RHYOLITE);
                            entries.add(ModBlocks.DACITE);
                            // trachyte
                            entries.add(ModBlocks.TRACHYTE);
                            entries.add(ModBlocks.PORPHYRITIC_TRACHYTE);
                            // latite
                            entries.add(ModBlocks.LATITE);
                            // syenite
                            entries.add(ModBlocks.SYENITE);
                            entries.add(ModBlocks.NEPHELINE_SYENITE);
                            entries.add(ModBlocks.LARVIKITE);
                            // monzonite
                            entries.add(ModBlocks.MONZONITE);
                            entries.add(ModBlocks.ADAMELLITE);
                            // phonolite
                            entries.add(ModBlocks.PHONOLITE);
                            // nephelinite
                            entries.add(ModBlocks.NEPHELINITE);
                            // basanite
                            entries.add(ModBlocks.BASANITE);
                            // porphyry
                            entries.add(ModBlocks.QUARTZ_PORPHYRY);
                            entries.add(ModBlocks.GRANOPHYRE);
                            entries.add(ModBlocks.RHOMB_PORPHYRY);
                            // obsidian
                            entries.add(ModBlocks.OBSIDIAN);
                            entries.add(ModBlocks.SNOWFLAKE_OBSIDIAN);
                            // pitchstone
                            entries.add(ModBlocks.PITCHSTONE);
                            entries.add(ModBlocks.PORPHYRITIC_PITCHSTONE);
                            // tuff
                            entries.add(ModBlocks.LITHIC_TUFF);
                            entries.add(ModBlocks.CRYSTAL_TUFF);
                            entries.add(ModBlocks.IGNIMBRITE);
                            entries.add(ModBlocks.AGGLOMERATE);
                            entries.add(ModBlocks.ANORTHOSITE);
                            entries.add(ModBlocks.CARBONATITE);
                            entries.add(ModBlocks.CHARNOCKITE);
                            entries.add(ModBlocks.DOLERITE);
                            entries.add(ModBlocks.HORNBLENDITE);
                            entries.add(ModBlocks.KIMBERLITE);
                            entries.add(ModBlocks.KOMATIITE);
                            entries.add(ModBlocks.LAMPROPHYRE);
                            entries.add(ModBlocks.NORITE);
                            entries.add(ModBlocks.PAHOEHOE_LAVA);
                            entries.add(ModBlocks.PICRITE);
                            entries.add(ModBlocks.PUMICE);
                            entries.add(ModBlocks.PYROXENITE);
                            entries.add(ModBlocks.SPILITE);
                            entries.add(ModBlocks.TROCTOLITE);
                            entries.add(ModBlocks.XENOLITH);

                            // rock - metamorphic
                            // schist
                            entries.add(ModBlocks.SCHIST);
                            entries.add(ModBlocks.GARNET_SCHIST);
                            entries.add(ModBlocks.FOLDED_SCHIST);
                            entries.add(ModBlocks.MUSCOVITE_SCHIST);
                            entries.add(ModBlocks.BIOTITE_SCHIST);
                            entries.add(ModBlocks.KYANITE_SCHIST);
                            entries.add(ModBlocks.BLUESCHIST);
                            entries.add(ModBlocks.GREENSCHIST);
                            entries.add(ModBlocks.TALC_SCHIST);
                            entries.add(ModBlocks.GRAPHITE_SCHIST);
                            entries.add(ModBlocks.STAUROLITE_SCHIST);
                            // gneiss
                            entries.add(ModBlocks.GNEISS);
                            entries.add(ModBlocks.FOLDED_GNEISS);
                            entries.add(ModBlocks.AUGEN_GNEISS);
                            entries.add(ModBlocks.GRANULAR_GNEISS);
                            // hornfels
                            entries.add(ModBlocks.HORNFELS);
                            entries.add(ModBlocks.CORDIERITE_HORNFELS);
                            entries.add(ModBlocks.PYROXENE_HORNFELS);
                            entries.add(ModBlocks.GARNET_HORNFELS);
                            entries.add(ModBlocks.CHIASTOLITE_HORNFELS);
                            entries.add(ModBlocks.HALLEFLINTA);
                            // slate
                            entries.add(ModBlocks.GREEN_SLATE);
                            entries.add(ModBlocks.BLACK_SLATE);
                            entries.add(ModBlocks.PYRITIC_SLATE);
                            entries.add(ModBlocks.SPOTTED_SLATE);
                            // marble
                            entries.add(ModBlocks.GREEN_MARBLE);
                            entries.add(ModBlocks.BLUE_MARBLE);
                            entries.add(ModBlocks.GREY_MARBLE);
                            entries.add(ModBlocks.OLIVINE_MARBLE);
                            entries.add(ModBlocks.AMPHIBOLITE);
                            entries.add(ModBlocks.CATACLASITE);
                            entries.add(ModBlocks.ECLOGITE);
                            entries.add(ModBlocks.GRANULITE);
                            entries.add(ModBlocks.GREISEN);
                            entries.add(ModBlocks.METAQUARTZITE);
                            entries.add(ModBlocks.MIGMATITE);
                            entries.add(ModBlocks.MYLONITE);
                            entries.add(ModBlocks.PHYLLITE);
                            entries.add(ModBlocks.PSEUDOTACHYLYTE);
                            entries.add(ModBlocks.SERPENTINITE);
                            entries.add(ModBlocks.SKARN);
                            entries.add(ModBlocks.SOAPSTONE);

                            // ore
                            entries.add(ModBlocks.CHALCOPYRITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_CHALCOPYRITE_ORE);
                            entries.add(ModBlocks.CHALCOCITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_CHALCOCITE_ORE);
                            entries.add(ModBlocks.BORNITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_BORNITE_ORE);
                            entries.add(ModBlocks.MALACHITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_MALACHITE_ORE);
                            entries.add(ModBlocks.CHESSYLITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_CHESSYLITE_ORE);
                            entries.add(ModBlocks.CUPRITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_CUPRITE_ORE);
                            entries.add(ModBlocks.PYRITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_PYRITE_ORE);
                            entries.add(ModBlocks.MAGNETITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_MAGNETITE_ORE);
                            entries.add(ModBlocks.HEMATITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_HEMATITE_ORE);
                            entries.add(ModBlocks.ILMENITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_ILMENITE_ORE);
                            entries.add(ModBlocks.LIMONITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_LIMONITE_ORE);
                            entries.add(ModBlocks.SIDERITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_SIDERITE_ORE);
                            entries.add(ModBlocks.GALENA_ORE);
                            entries.add(ModBlocks.DEEPSLATE_GALENA_ORE);
                            entries.add(ModBlocks.SPHALERITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_SPHALERITE_ORE);
                            entries.add(ModBlocks.SMITHSONITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_SMITHSONITE_ORE);
                            entries.add(ModBlocks.ZINCITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_ZINCITE_ORE);
                            entries.add(ModBlocks.CASSITERITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_CASSITERITE_ORE);
                            entries.add(ModBlocks.STANNITE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_STANNITE_ORE);
                            entries.add(ModBlocks.NICKELINE_ORE);
                            entries.add(ModBlocks.DEEPSLATE_NICKELINE_ORE);
                            entries.add(ModBlocks.ANNABERGITE_ORE);
                        })
                        .build()
        );
    }

}
