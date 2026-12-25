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

package com.eternalgalaxymod.datagen;

import com.eternalgalaxymod.block.ModBlocks;
import com.eternalgalaxymod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

public class ModEnUsLangProvider extends FabricLanguageProvider {
    public ModEnUsLangProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "en_us");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.COPPER_POWDER, "Copper Powder");
        translationBuilder.add(ModItems.PYRITE, "Pyrite");

        //sediment
        translationBuilder.add(ModBlocks.BOULDER_CLAY, "Boulder Clay");
        translationBuilder.add(ModBlocks.LOESS, "Loess");

        //rock
        translationBuilder.add(ModBlocks.SHALE, "Shale");
        translationBuilder.add(ModBlocks.BLACK_SHALE, "Black Shale");
        translationBuilder.add(ModBlocks.BITUMINOUS_SHALE, "Bituminous Shale");
        translationBuilder.add(ModBlocks.GRANITE, "Granite");
        translationBuilder.add(ModBlocks.PINK_GRANITE, "Pink Granite");
        translationBuilder.add(ModBlocks.WHITE_GRANITE, "White Granite");
        translationBuilder.add(ModBlocks.PORPHYRITIC_GRANITE, "Porphyritic Granite");
        translationBuilder.add(ModBlocks.GRAPHIC_GRANITE, "Graphic Granite");
        translationBuilder.add(ModBlocks.HORNBLENDE_GRANITE, "Hornblende Granite");
        translationBuilder.add(ModBlocks.WHITE_MICROGRANITE, "White Microgranite");
        translationBuilder.add(ModBlocks.PINK_MICROGRANITE, "Pink Microgranite");
        translationBuilder.add(ModBlocks.PORPHYRITIC_MICROGRANITE, "Porphyritic Microgranite");
        translationBuilder.add(ModBlocks.LIMESTONE, "Limestone");
        translationBuilder.add(ModBlocks.KIMBERLITE, "Kimberlite");
        translationBuilder.add(ModBlocks.CARBONATITE, "Carbonatite");
        translationBuilder.add(ModBlocks.SCHIST, "Schist");
        translationBuilder.add(ModBlocks.GARNET_SCHIST, "Garnet Schist");
        translationBuilder.add(ModBlocks.FOLDED_SCHIST, "Folded Schist");
        translationBuilder.add(ModBlocks.MUSCOVITE_SCHIST, "Muscovite Schist");
        translationBuilder.add(ModBlocks.BIOTITE_SCHIST, "Biotite Schist");
        translationBuilder.add(ModBlocks.KYANITE_SCHIST, "Kyanite Schist");
        translationBuilder.add(ModBlocks.GABBRO, "Gabbro");
        translationBuilder.add(ModBlocks.LAYERED_GABBRO, "Layered Gabbro");
        translationBuilder.add(ModBlocks.OLIVINE_GABBRO, "Olivine Gabbro");
        translationBuilder.add(ModBlocks.LEUCOGABBRO, "Leucogabbro");
        translationBuilder.add(ModBlocks.BOJITE, "Bojite");
        translationBuilder.add(ModBlocks.PEGMATITE, "Pegmatite");
        translationBuilder.add(ModBlocks.FELDSPAR_PEGMATITE, "Feldspar Pegmatite");
        translationBuilder.add(ModBlocks.MICA_PEGMATITE, "Mica Pegmatite");
        translationBuilder.add(ModBlocks.TOURMALINE_PEGMATITE, "Tourmaline Pegmatite");
        translationBuilder.add(ModBlocks.DOLOSTONE,"Dolostone");
        translationBuilder.add(ModBlocks.HORNFELS, "Hornfels");
        translationBuilder.add(ModBlocks.CORDIERITE_HORNFELS, "Cordierite Hornfels");
        translationBuilder.add(ModBlocks.PYROXENE_HORNFELS, "Pyroxene Hornfels");
        translationBuilder.add(ModBlocks.GARNET_HORNFELS, "Garnet Hornfels");
        translationBuilder.add(ModBlocks.CHIASTOLITE_HORNFELS, "Chiastolite Hornfels");
        translationBuilder.add(ModBlocks.HALLEFLINTA, "Halleflinta");
        translationBuilder.add(ModBlocks.SERPENTINITE, "Serpentinite");
        translationBuilder.add(ModBlocks.BASALT, "Basalt");
        translationBuilder.add(ModBlocks.PORPHYRITIC_BASALT, "Porphyritic Basalt");
        translationBuilder.add(ModBlocks.VESICULAR_BASALT, "Vesicular Basalt");
        translationBuilder.add(ModBlocks.GNEISS, "Gneiss");
        translationBuilder.add(ModBlocks.FOLDED_GNEISS, "Folded Gneiss");
        translationBuilder.add(ModBlocks.AUGEN_GNEISS, "Augen Gneiss");
        translationBuilder.add(ModBlocks.GRANULAR_GNEISS, "Granular Gneiss");
        translationBuilder.add(ModBlocks.NORITE, "Norite");
        translationBuilder.add(ModBlocks.SKARN, "Skarn");
        translationBuilder.add(ModBlocks.EVAPORITE, "Evaporite");
        translationBuilder.add(ModBlocks.SYENITE, "Syenite");
        translationBuilder.add(ModBlocks.NEPHELINE_SYENITE, "Nepheline Syenite");
        translationBuilder.add(ModBlocks.LARVIKITE, "Larvikite");
        translationBuilder.add(ModBlocks.ANORTHOSITE, "Anorthosite");
        translationBuilder.add(ModBlocks.DOLERITE, "Dolerite");
        translationBuilder.add(ModBlocks.TROCTOLITE, "Troctolite");
        translationBuilder.add(ModBlocks.GARNET_PERIDOTITE, "Garnet Peridotite");
        translationBuilder.add(ModBlocks.DUNITE, "Dunite");
        translationBuilder.add(ModBlocks.PYROXENITE, "Pyroxenite");
        translationBuilder.add(ModBlocks.RHYOLITE, "Rhyolite");
        translationBuilder.add(ModBlocks.BANDED_RHYOLITE, "Banded Rhyolite");
        translationBuilder.add(ModBlocks.DACITE, "Dacite");
        translationBuilder.add(ModBlocks.ADAMELLITE, "Adamellite");
        translationBuilder.add(ModBlocks.XENOLITH, "Xenolith");
        translationBuilder.add(ModBlocks.QUARTZ_PORPHYRY, "Quartz Porphyry");
        translationBuilder.add(ModBlocks.GRANOPHYRE, "Granophyre");
        translationBuilder.add(ModBlocks.RHOMB_PORPHYRY, "Rhomb Porphyry");
        translationBuilder.add(ModBlocks.DIORITE, "Diorite");
        translationBuilder.add(ModBlocks.PINK_GRANODIORITE, "Pink Granodiorite");
        translationBuilder.add(ModBlocks.WHITE_GRANODIORITE, "White Granodiorite");
        translationBuilder.add(ModBlocks.OBSIDIAN, "Obsidian");
        translationBuilder.add(ModBlocks.SNOWFLAKE_OBSIDIAN, "Snowflake Obsidian");
        translationBuilder.add(ModBlocks.PITCHSTONE, "Pitchstone");
        translationBuilder.add(ModBlocks.PORPHYRITIC_PITCHSTONE, "Porphyritic Pitchstone");
        translationBuilder.add(ModBlocks.LAMPROPHYRE, "Lamprophyre");
        translationBuilder.add(ModBlocks.ANDESITE, "Andesite");
        translationBuilder.add(ModBlocks.PORPHYRITIC_ANDESITE, "Porphyritic Andesite");
        translationBuilder.add(ModBlocks.TRACHYTE, "Trachyte");
        translationBuilder.add(ModBlocks.PORPHYRITIC_TRACHYTE, "Porphyritic Trachyte");
        translationBuilder.add(ModBlocks.SPILITE, "Spilite");
        translationBuilder.add(ModBlocks.AGGLOMERATE, "Agglomerate");
        translationBuilder.add(ModBlocks.LITHIC_TUFF, "Lithic Tuff");
        translationBuilder.add(ModBlocks.CRYSTAL_TUFF, "Crystal Tuff");
        translationBuilder.add(ModBlocks.PUMICE, "Pumice");
        translationBuilder.add(ModBlocks.IGNIMBRITE, "Ignimbrite");
        translationBuilder.add(ModBlocks.PAHOEHOE_LAVA, "Pahoehoe Lava");
        translationBuilder.add(ModBlocks.GREEN_SLATE, "Green Slate");
        translationBuilder.add(ModBlocks.BLACK_SLATE, "Black Slate");
        translationBuilder.add(ModBlocks.PYRITIC_SLATE, "Pyritic Slate");
        translationBuilder.add(ModBlocks.SPOTTED_SLATE, "Spotted Slate");
        translationBuilder.add(ModBlocks.PHYLLITE, "Phyllite");
        translationBuilder.add(ModBlocks.MIGMATITE, "Migmatite");
        translationBuilder.add(ModBlocks.ECLOGITE, "Eclogite");
        translationBuilder.add(ModBlocks.GRANULITE, "Granulite");
        translationBuilder.add(ModBlocks.AMPHIBOLITE, "Amphibolite");
        translationBuilder.add(ModBlocks.GREEN_MARBLE, "Green Marble");
        translationBuilder.add(ModBlocks.BLUE_MARBLE, "Blue Marble");
        translationBuilder.add(ModBlocks.GREY_MARBLE, "Grey Marble");
        translationBuilder.add(ModBlocks.OLIVINE_MARBLE, "Olivine Marble");
        translationBuilder.add(ModBlocks.METAQUARTZITE, "Metaquartzite");
        translationBuilder.add(ModBlocks.PINK_ORTHOQUARTZITE, "Pink Orthoquartzite");
        translationBuilder.add(ModBlocks.GREY_ORTHOQUARTZITE, "Grey Orthoquartzite");
        translationBuilder.add(ModBlocks.MYLONITE, "Mylonite");
        translationBuilder.add(ModBlocks.QUARTZ_CONGLOMERATE, "Quartz Conglomerate");
        translationBuilder.add(ModBlocks.POLYGENETIC_CONGLOMERATE, "Polygenetic Conglomerate");
        translationBuilder.add(ModBlocks.BRECCIA, "Breccia");
        translationBuilder.add(ModBlocks.LIMESTONE_BRECCIA, "Limestone Breccia");
        translationBuilder.add(ModBlocks.SANDSTONE, "Sandstone");
        translationBuilder.add(ModBlocks.GLAUCONITIC_SANDSTONE, "Glauconitic Sandstone");
        translationBuilder.add(ModBlocks.RED_SANDSTONE, "Red Sandstone");
        translationBuilder.add(ModBlocks.MILLET_SEED_SANDSTONE, "Millet-Seed Sandstone");
        translationBuilder.add(ModBlocks.MICACEOUS_SANDSTONE, "Micaceous Sandstone");
        translationBuilder.add(ModBlocks.LIMONITIC_SANDSTONE, "Limonitic Sandstone");
        translationBuilder.add(ModBlocks.GREYWACKE, "Greywacke");
        translationBuilder.add(ModBlocks.ARKOSE, "Arkose");
        translationBuilder.add(ModBlocks.QUARTZ_GRITSTONE, "Quartz Gritstone");
        translationBuilder.add(ModBlocks.FELDSPATHIC_GRITSTONE, "Feldspathic Gritstone");
        translationBuilder.add(ModBlocks.SILTSTONE, "Siltstone");
        translationBuilder.add(ModBlocks.MUDSTONE, "Mudstone");
        translationBuilder.add(ModBlocks.CALCAREOUS_MUDSTONE, "Calcareous Mudstone");
        translationBuilder.add(ModBlocks.RED_MARL, "Red Marl");
        translationBuilder.add(ModBlocks.GREEN_MARL, "Green Marl");

        //ore
        translationBuilder.add(ModBlocks.BRASS_ORE, "Brass Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_BRASS_ORE, "Deepslate Brass Ore");
        translationBuilder.add(ModBlocks.PYRITE_ORE, "Pyrite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_PYRITE_ORE, "Deepslate Pyrite Ore");
        translationBuilder.add(ModBlocks.MAGNETITE_ORE, "Magnetite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_MAGNETITE_ORE, "Deepslate Magnetite Ore");
        translationBuilder.add(ModBlocks.ILMENITE_ORE, "Ilmenite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_ILMENITE_ORE, "Deepslate Ilmenite Ore");
        translationBuilder.add(ModBlocks.LIMONITE_ORE, "Limonite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_LIMONITE_ORE, "Deepslate Limonite Ore");
        translationBuilder.add(ModBlocks.HEMATITE_ORE, "Hematite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_HEMATITE_ORE, "Deepslate Hematite Ore");
        translationBuilder.add(ModBlocks.SIDERITE_ORE, "Siderite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_SIDERITE_ORE, "Deepslate Siderite Ore");
        translationBuilder.add(ModBlocks.CHALCOCITE_ORE, "Chalcocite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_CHALCOCITE_ORE, "Deepslate Chalcocite Ore");
        translationBuilder.add(ModBlocks.BORNITE_ORE, "Bornite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_BORNITE_ORE, "Deepslate Bornite Ore");
        translationBuilder.add(ModBlocks.MALACHITE_ORE, "Malachite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_MALACHITE_ORE, "Deepslate Malachite Ore");
        translationBuilder.add(ModBlocks.CHESSYLITE_ORE, "Chessylite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_CHESSYLITE_ORE, "Deepslate Chessylite Ore");
        translationBuilder.add(ModBlocks.CUPRITE_ORE, "Cuprite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_CUPRITE_ORE, "Deepslate Cuprite Ore");
        translationBuilder.add(ModBlocks.GALENA_ORE, "Galena Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_GALENA_ORE, "Deepslate Galena Ore");
        translationBuilder.add(ModBlocks.SPHALERITE_ORE, "Sphalerite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_SPHALERITE_ORE, "Deepslate Sphalerite Ore");
        translationBuilder.add(ModBlocks.SMITHSONITE_ORE, "Smithsonite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_SMITHSONITE_ORE, "Deepslate Smithsonite Ore");
        translationBuilder.add(ModBlocks.ZINCITE_ORE, "Zincite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_ZINCITE_ORE, "Deepslate Zincite Ore");
        translationBuilder.add(ModBlocks.CASSITERITE_ORE, "Cassiterite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_CASSITERITE_ORE, "Deepslate Cassiterite Ore");
        translationBuilder.add(ModBlocks.STANNITE_ORE, "Stannite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_STANNITE_ORE, "Deepslate Stannite Ore");
        translationBuilder.add(ModBlocks.NICKELINE_ORE, "Nickeline Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_NICKELINE_ORE, "Deepslate Nickeline Ore");
        translationBuilder.add(ModBlocks.ANNABERGITE_ORE, "Annabergite Ore");

        translationBuilder.add("itemGroup.eternal_galaxy_natural_items_group","Eternal Galaxy Natural Items");
        translationBuilder.add("itemGroup.eternal_galaxy_natural_blocks_group","Eternal Galaxy Natural Blocks");
    }
}
