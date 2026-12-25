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

        // sediment
        translationBuilder.add(ModBlocks.BOULDER_CLAY, "Boulder Clay");
        translationBuilder.add(ModBlocks.LOESS, "Loess");
        translationBuilder.add(ModBlocks.PEAT, "Peat");
        translationBuilder.add(ModBlocks.LATERITE, "Laterite");
        translationBuilder.add(ModBlocks.KAOLIN, "Kaolin");
        translationBuilder.add(ModBlocks.BENTONITE, "Bentonite");

        // rock - sedimentary
        // shale
        translationBuilder.add(ModBlocks.SHALE, "Shale");
        translationBuilder.add(ModBlocks.BLACK_SHALE, "Black Shale");
        translationBuilder.add(ModBlocks.BITUMINOUS_SHALE, "Bituminous Shale");
        translationBuilder.add(ModBlocks.OIL_SHALE, "Oil Shale");
        // sandstone
        translationBuilder.add(ModBlocks.SANDSTONE, "Sandstone");
        translationBuilder.add(ModBlocks.GLAUCONITIC_SANDSTONE, "Glauconitic Sandstone");
        translationBuilder.add(ModBlocks.RED_SANDSTONE, "Red Sandstone");
        translationBuilder.add(ModBlocks.MILLET_SEED_SANDSTONE, "Millet-Seed Sandstone");
        translationBuilder.add(ModBlocks.MICACEOUS_SANDSTONE, "Micaceous Sandstone");
        translationBuilder.add(ModBlocks.LIMONITIC_SANDSTONE, "Limonitic Sandstone");
        translationBuilder.add(ModBlocks.GREYWACKE, "Greywacke");
        translationBuilder.add(ModBlocks.ARKOSE, "Arkose");
        // gritstone
        translationBuilder.add(ModBlocks.QUARTZ_GRITSTONE, "Quartz Gritstone");
        translationBuilder.add(ModBlocks.FELDSPATHIC_GRITSTONE, "Feldspathic Gritstone");
        // mudstone / siltstone
        translationBuilder.add(ModBlocks.SILTSTONE, "Siltstone");
        translationBuilder.add(ModBlocks.MUDSTONE, "Mudstone");
        translationBuilder.add(ModBlocks.CALCAREOUS_MUDSTONE, "Calcareous Mudstone");
        // marl
        translationBuilder.add(ModBlocks.RED_MARL, "Red Marl");
        translationBuilder.add(ModBlocks.GREEN_MARL, "Green Marl");
        // limestone
        translationBuilder.add(ModBlocks.LIMESTONE, "Limestone");
        translationBuilder.add(ModBlocks.CHALK, "Chalk");
        translationBuilder.add(ModBlocks.RED_CHALK, "Red Chalk");
        translationBuilder.add(ModBlocks.OOLITIC_LIMESTONE, "Oolitic Limestone");
        translationBuilder.add(ModBlocks.PISOLITIC_LIMESTONE, "Pisolitic Limestone");
        translationBuilder.add(ModBlocks.COQUINA, "Coquina");
        translationBuilder.add(ModBlocks.STROMATOLITE, "Stromatolite");
        translationBuilder.add(ModBlocks.REEF_LIMESTONE, "Reef Limestone");
        // dolostone
        translationBuilder.add(ModBlocks.DOLOSTONE,"Dolostone");
        // evaporite
        translationBuilder.add(ModBlocks.ROCK_SALT, "Rock Salt");
        translationBuilder.add(ModBlocks.ROCK_GYPSUM, "Rock Gypsum");
        translationBuilder.add(ModBlocks.ANHYDRITE, "Anhydrite");
        // coal
        translationBuilder.add(ModBlocks.BITUMINOUS_COAL, "Bituminous Coal");
        translationBuilder.add(ModBlocks.ANTHRACITE, "Anthracite");
        translationBuilder.add(ModBlocks.LIGNITE, "Lignite");
        translationBuilder.add(ModBlocks.JET, "Jet");
        // chert
        translationBuilder.add(ModBlocks.CHERT, "Chert");
        // diatomite
        translationBuilder.add(ModBlocks.DIATOMITE, "Diatomite");
        // radiolarite
        translationBuilder.add(ModBlocks.RADIOLARITE, "Radiolarite");
        // geyserite
        translationBuilder.add(ModBlocks.GEYSERITE, "Geyserite");
        // phosphorite
        translationBuilder.add(ModBlocks.PHOSPHORITE, "Phosphorite");
        // potash rock
        translationBuilder.add(ModBlocks.POTASH_ROCK, "Potash Rock");
        // tufa
        translationBuilder.add(ModBlocks.TUFA, "Tufa");
        // travertine
        translationBuilder.add(ModBlocks.TRAVERTINE, "Travertine");
        // banded iron formation
        translationBuilder.add(ModBlocks.BANDED_IRON_FORMATION, "Banded Iron Formation");
        // tillite
        translationBuilder.add(ModBlocks.TILLITE, "Tillite");
        // bauxite
        translationBuilder.add(ModBlocks.BAUXITE, "Bauxite");
        // conglomerate
        translationBuilder.add(ModBlocks.QUARTZ_CONGLOMERATE, "Quartz Conglomerate");
        translationBuilder.add(ModBlocks.POLYGENETIC_CONGLOMERATE, "Polygenetic Conglomerate");
        // breccia
        translationBuilder.add(ModBlocks.BRECCIA, "Breccia");
        translationBuilder.add(ModBlocks.LIMESTONE_BRECCIA, "Limestone Breccia");
        // orthoquartzite
        translationBuilder.add(ModBlocks.PINK_ORTHOQUARTZITE, "Pink Orthoquartzite");
        translationBuilder.add(ModBlocks.GREY_ORTHOQUARTZITE, "Grey Orthoquartzite");

        // rock - igneous
        // granite
        translationBuilder.add(ModBlocks.GRANITE, "Granite");
        translationBuilder.add(ModBlocks.PINK_GRANITE, "Pink Granite");
        translationBuilder.add(ModBlocks.WHITE_GRANITE, "White Granite");
        translationBuilder.add(ModBlocks.PORPHYRITIC_GRANITE, "Porphyritic Granite");
        translationBuilder.add(ModBlocks.GRAPHIC_GRANITE, "Graphic Granite");
        translationBuilder.add(ModBlocks.HORNBLENDE_GRANITE, "Hornblende Granite");
        translationBuilder.add(ModBlocks.WHITE_MICROGRANITE, "White Microgranite");
        translationBuilder.add(ModBlocks.PINK_MICROGRANITE, "Pink Microgranite");
        translationBuilder.add(ModBlocks.PORPHYRITIC_MICROGRANITE, "Porphyritic Microgranite");
        // diorite / granodiorite
        translationBuilder.add(ModBlocks.DIORITE, "Diorite");
        translationBuilder.add(ModBlocks.PINK_GRANODIORITE, "Pink Granodiorite");
        translationBuilder.add(ModBlocks.WHITE_GRANODIORITE, "White Granodiorite");
        translationBuilder.add(ModBlocks.TONALITE, "Tonalite");
        // gabbro
        translationBuilder.add(ModBlocks.GABBRO, "Gabbro");
        translationBuilder.add(ModBlocks.LAYERED_GABBRO, "Layered Gabbro");
        translationBuilder.add(ModBlocks.OLIVINE_GABBRO, "Olivine Gabbro");
        translationBuilder.add(ModBlocks.LEUCOGABBRO, "Leucogabbro");
        translationBuilder.add(ModBlocks.BOJITE, "Bojite");
        // pegmatite
        translationBuilder.add(ModBlocks.PEGMATITE, "Pegmatite");
        translationBuilder.add(ModBlocks.FELDSPAR_PEGMATITE, "Feldspar Pegmatite");
        translationBuilder.add(ModBlocks.MICA_PEGMATITE, "Mica Pegmatite");
        translationBuilder.add(ModBlocks.TOURMALINE_PEGMATITE, "Tourmaline Pegmatite");
        // peridotite
        translationBuilder.add(ModBlocks.DUNITE, "Dunite");
        translationBuilder.add(ModBlocks.GARNET_PERIDOTITE, "Garnet Peridotite");
        translationBuilder.add(ModBlocks.HARZBURGITE, "Harzburgite");
        translationBuilder.add(ModBlocks.LHERZOLITE, "Lherzolite");
        // basalt
        translationBuilder.add(ModBlocks.BASALT, "Basalt");
        translationBuilder.add(ModBlocks.PORPHYRITIC_BASALT, "Porphyritic Basalt");
        translationBuilder.add(ModBlocks.VESICULAR_BASALT, "Vesicular Basalt");
        // andesite
        translationBuilder.add(ModBlocks.ANDESITE, "Andesite");
        translationBuilder.add(ModBlocks.PORPHYRITIC_ANDESITE, "Porphyritic Andesite");
        // rhyolite / dacite
        translationBuilder.add(ModBlocks.RHYOLITE, "Rhyolite");
        translationBuilder.add(ModBlocks.BANDED_RHYOLITE, "Banded Rhyolite");
        translationBuilder.add(ModBlocks.DACITE, "Dacite");
        // trachyte
        translationBuilder.add(ModBlocks.TRACHYTE, "Trachyte");
        translationBuilder.add(ModBlocks.PORPHYRITIC_TRACHYTE, "Porphyritic Trachyte");
        // latite
        translationBuilder.add(ModBlocks.LATITE, "Latite");
        // syenite
        translationBuilder.add(ModBlocks.SYENITE, "Syenite");
        translationBuilder.add(ModBlocks.NEPHELINE_SYENITE, "Nepheline Syenite");
        translationBuilder.add(ModBlocks.LARVIKITE, "Larvikite");
        // monzonite
        translationBuilder.add(ModBlocks.MONZONITE, "Monzonite");
        translationBuilder.add(ModBlocks.ADAMELLITE, "Adamellite");
        // phonolite
        translationBuilder.add(ModBlocks.PHONOLITE, "Phonolite");
        // nephelinite
        translationBuilder.add(ModBlocks.NEPHELINITE, "Nephelinite");
        // basanite
        translationBuilder.add(ModBlocks.BASANITE, "Basanite");
        // porphyry
        translationBuilder.add(ModBlocks.QUARTZ_PORPHYRY, "Quartz Porphyry");
        translationBuilder.add(ModBlocks.GRANOPHYRE, "Granophyre");
        translationBuilder.add(ModBlocks.RHOMB_PORPHYRY, "Rhomb Porphyry");
        // obsidian
        translationBuilder.add(ModBlocks.OBSIDIAN, "Obsidian");
        translationBuilder.add(ModBlocks.SNOWFLAKE_OBSIDIAN, "Snowflake Obsidian");
        // pitchstone
        translationBuilder.add(ModBlocks.PITCHSTONE, "Pitchstone");
        translationBuilder.add(ModBlocks.PORPHYRITIC_PITCHSTONE, "Porphyritic Pitchstone");
        // tuff
        translationBuilder.add(ModBlocks.LITHIC_TUFF, "Lithic Tuff");
        translationBuilder.add(ModBlocks.CRYSTAL_TUFF, "Crystal Tuff");
        translationBuilder.add(ModBlocks.IGNIMBRITE, "Ignimbrite");
        translationBuilder.add(ModBlocks.AGGLOMERATE, "Agglomerate");
        translationBuilder.add(ModBlocks.ANORTHOSITE, "Anorthosite");
        translationBuilder.add(ModBlocks.CARBONATITE, "Carbonatite");
        translationBuilder.add(ModBlocks.CHARNOCKITE, "Charnockite");
        translationBuilder.add(ModBlocks.DOLERITE, "Dolerite");
        translationBuilder.add(ModBlocks.HORNBLENDITE, "Hornblendite");
        translationBuilder.add(ModBlocks.KIMBERLITE, "Kimberlite");
        translationBuilder.add(ModBlocks.KOMATIITE, "Komatiite");
        translationBuilder.add(ModBlocks.LAMPROPHYRE, "Lamprophyre");
        translationBuilder.add(ModBlocks.NORITE, "Norite");
        translationBuilder.add(ModBlocks.PAHOEHOE_LAVA, "Pahoehoe Lava");
        translationBuilder.add(ModBlocks.PICRITE, "Picrite");
        translationBuilder.add(ModBlocks.PUMICE, "Pumice");
        translationBuilder.add(ModBlocks.PYROXENITE, "Pyroxenite");
        translationBuilder.add(ModBlocks.SPILITE, "Spilite");
        translationBuilder.add(ModBlocks.TROCTOLITE, "Troctolite");
        translationBuilder.add(ModBlocks.XENOLITH, "Xenolith");

        // rock - metamorphic
        // schist
        translationBuilder.add(ModBlocks.SCHIST, "Schist");
        translationBuilder.add(ModBlocks.GARNET_SCHIST, "Garnet Schist");
        translationBuilder.add(ModBlocks.FOLDED_SCHIST, "Folded Schist");
        translationBuilder.add(ModBlocks.MUSCOVITE_SCHIST, "Muscovite Schist");
        translationBuilder.add(ModBlocks.BIOTITE_SCHIST, "Biotite Schist");
        translationBuilder.add(ModBlocks.KYANITE_SCHIST, "Kyanite Schist");
        translationBuilder.add(ModBlocks.BLUESCHIST, "Blueschist");
        translationBuilder.add(ModBlocks.GREENSCHIST, "Greenschist");
        translationBuilder.add(ModBlocks.TALC_SCHIST, "Talc Schist");
        translationBuilder.add(ModBlocks.GRAPHITE_SCHIST, "Graphite Schist");
        translationBuilder.add(ModBlocks.STAUROLITE_SCHIST, "Staurolite Schist");
        // gneiss
        translationBuilder.add(ModBlocks.GNEISS, "Gneiss");
        translationBuilder.add(ModBlocks.FOLDED_GNEISS, "Folded Gneiss");
        translationBuilder.add(ModBlocks.AUGEN_GNEISS, "Augen Gneiss");
        translationBuilder.add(ModBlocks.GRANULAR_GNEISS, "Granular Gneiss");
        // hornfels
        translationBuilder.add(ModBlocks.HORNFELS, "Hornfels");
        translationBuilder.add(ModBlocks.CORDIERITE_HORNFELS, "Cordierite Hornfels");
        translationBuilder.add(ModBlocks.PYROXENE_HORNFELS, "Pyroxene Hornfels");
        translationBuilder.add(ModBlocks.GARNET_HORNFELS, "Garnet Hornfels");
        translationBuilder.add(ModBlocks.CHIASTOLITE_HORNFELS, "Chiastolite Hornfels");
        translationBuilder.add(ModBlocks.HALLEFLINTA, "Halleflinta");
        // slate
        translationBuilder.add(ModBlocks.GREEN_SLATE, "Green Slate");
        translationBuilder.add(ModBlocks.BLACK_SLATE, "Black Slate");
        translationBuilder.add(ModBlocks.PYRITIC_SLATE, "Pyritic Slate");
        translationBuilder.add(ModBlocks.SPOTTED_SLATE, "Spotted Slate");
        // marble
        translationBuilder.add(ModBlocks.GREEN_MARBLE, "Green Marble");
        translationBuilder.add(ModBlocks.BLUE_MARBLE, "Blue Marble");
        translationBuilder.add(ModBlocks.GREY_MARBLE, "Grey Marble");
        translationBuilder.add(ModBlocks.OLIVINE_MARBLE, "Olivine Marble");
        translationBuilder.add(ModBlocks.AMPHIBOLITE, "Amphibolite");
        translationBuilder.add(ModBlocks.CATACLASITE, "Cataclasite");
        translationBuilder.add(ModBlocks.ECLOGITE, "Eclogite");
        translationBuilder.add(ModBlocks.GRANULITE, "Granulite");
        translationBuilder.add(ModBlocks.GREISEN, "Greisen");
        translationBuilder.add(ModBlocks.METAQUARTZITE, "Metaquartzite");
        translationBuilder.add(ModBlocks.MIGMATITE, "Migmatite");
        translationBuilder.add(ModBlocks.MYLONITE, "Mylonite");
        translationBuilder.add(ModBlocks.PHYLLITE, "Phyllite");
        translationBuilder.add(ModBlocks.PSEUDOTACHYLYTE, "Pseudotachylyte");
        translationBuilder.add(ModBlocks.SERPENTINITE, "Serpentinite");
        translationBuilder.add(ModBlocks.SKARN, "Skarn");
        translationBuilder.add(ModBlocks.SOAPSTONE, "Soapstone");

        // ore
        translationBuilder.add(ModBlocks.CHALCOPYRITE_ORE, "Chalcopyrite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_CHALCOPYRITE_ORE, "Deepslate Chalcopyrite Ore");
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
        translationBuilder.add(ModBlocks.PYRITE_ORE, "Pyrite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_PYRITE_ORE, "Deepslate Pyrite Ore");
        translationBuilder.add(ModBlocks.MAGNETITE_ORE, "Magnetite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_MAGNETITE_ORE, "Deepslate Magnetite Ore");
        translationBuilder.add(ModBlocks.HEMATITE_ORE, "Hematite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_HEMATITE_ORE, "Deepslate Hematite Ore");
        translationBuilder.add(ModBlocks.ILMENITE_ORE, "Ilmenite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_ILMENITE_ORE, "Deepslate Ilmenite Ore");
        translationBuilder.add(ModBlocks.LIMONITE_ORE, "Limonite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_LIMONITE_ORE, "Deepslate Limonite Ore");
        translationBuilder.add(ModBlocks.SIDERITE_ORE, "Siderite Ore");
        translationBuilder.add(ModBlocks.DEEPSLATE_SIDERITE_ORE, "Deepslate Siderite Ore");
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
