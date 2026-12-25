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
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelsProvider extends FabricModelProvider {
    public ModModelsProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        // sediment
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BOULDER_CLAY);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LOESS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PEAT);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LATERITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.KAOLIN);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BENTONITE);

        // rock - sedimentary
        // shale
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SHALE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BLACK_SHALE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BITUMINOUS_SHALE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OIL_SHALE);
        // sandstone
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SANDSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GLAUCONITIC_SANDSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RED_SANDSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MILLET_SEED_SANDSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MICACEOUS_SANDSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LIMONITIC_SANDSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GREYWACKE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ARKOSE);
        // gritstone
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.QUARTZ_GRITSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FELDSPATHIC_GRITSTONE);
        // mudstone / siltstone
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SILTSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MUDSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CALCAREOUS_MUDSTONE);
        // marl
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RED_MARL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GREEN_MARL);
        // limestone
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LIMESTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHALK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RED_CHALK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OOLITIC_LIMESTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PISOLITIC_LIMESTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.COQUINA);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.STROMATOLITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.REEF_LIMESTONE);
        // dolostone
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DOLOSTONE);
        // evaporite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ROCK_SALT);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ROCK_GYPSUM);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ANHYDRITE);
        // coal
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BITUMINOUS_COAL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ANTHRACITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LIGNITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.JET);
        // chert
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHERT);
        // diatomite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DIATOMITE);
        // radiolarite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RADIOLARITE);
        // geyserite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GEYSERITE);
        // phosphorite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PHOSPHORITE);
        // potash rock
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.POTASH_ROCK);
        // tufa
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TUFA);
        // travertine
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TRAVERTINE);
        // banded iron formation
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BANDED_IRON_FORMATION);
        // tillite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILLITE);
        // bauxite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BAUXITE);
        // conglomerate
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.QUARTZ_CONGLOMERATE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.POLYGENETIC_CONGLOMERATE);
        // breccia
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BRECCIA);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LIMESTONE_BRECCIA);
        // orthoquartzite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PINK_ORTHOQUARTZITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GREY_ORTHOQUARTZITE);

        // rock - igneous
        // granite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GRANITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PINK_GRANITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.WHITE_GRANITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PORPHYRITIC_GRANITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GRAPHIC_GRANITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.HORNBLENDE_GRANITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.WHITE_MICROGRANITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PINK_MICROGRANITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PORPHYRITIC_MICROGRANITE);
        // diorite / granodiorite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DIORITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PINK_GRANODIORITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.WHITE_GRANODIORITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TONALITE);
        // gabbro
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GABBRO);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LAYERED_GABBRO);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OLIVINE_GABBRO);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LEUCOGABBRO);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BOJITE);
        // pegmatite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PEGMATITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FELDSPAR_PEGMATITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MICA_PEGMATITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TOURMALINE_PEGMATITE);
        // peridotite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DUNITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GARNET_PERIDOTITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.HARZBURGITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LHERZOLITE);
        // basalt
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BASALT);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PORPHYRITIC_BASALT);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.VESICULAR_BASALT);
        // andesite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ANDESITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PORPHYRITIC_ANDESITE);
        // rhyolite / dacite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RHYOLITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BANDED_RHYOLITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DACITE);
        // trachyte
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TRACHYTE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PORPHYRITIC_TRACHYTE);
        // latite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LATITE);
        // syenite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SYENITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.NEPHELINE_SYENITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARVIKITE);
        // monzonite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MONZONITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ADAMELLITE);
        // phonolite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PHONOLITE);
        // nephelinite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.NEPHELINITE);
        // basanite
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BASANITE);
        // porphyry
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.QUARTZ_PORPHYRY);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GRANOPHYRE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RHOMB_PORPHYRY);
        // obsidian
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OBSIDIAN);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SNOWFLAKE_OBSIDIAN);
        // pitchstone
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PITCHSTONE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PORPHYRITIC_PITCHSTONE);
        // tuff
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LITHIC_TUFF);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CRYSTAL_TUFF);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.IGNIMBRITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.AGGLOMERATE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ANORTHOSITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CARBONATITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHARNOCKITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DOLERITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.HORNBLENDITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.KIMBERLITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.KOMATIITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LAMPROPHYRE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.NORITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PAHOEHOE_LAVA);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PICRITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PUMICE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PYROXENITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SPILITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TROCTOLITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.XENOLITH);

        // rock - metamorphic
        // schist
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GARNET_SCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FOLDED_SCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MUSCOVITE_SCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BIOTITE_SCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.KYANITE_SCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BLUESCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GREENSCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TALC_SCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GRAPHITE_SCHIST);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.STAUROLITE_SCHIST);
        // gneiss
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GNEISS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FOLDED_GNEISS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.AUGEN_GNEISS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GRANULAR_GNEISS);
        // hornfels
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.HORNFELS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CORDIERITE_HORNFELS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PYROXENE_HORNFELS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GARNET_HORNFELS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHIASTOLITE_HORNFELS);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.HALLEFLINTA);
        // slate
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GREEN_SLATE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BLACK_SLATE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PYRITIC_SLATE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SPOTTED_SLATE);
        // marble
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GREEN_MARBLE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BLUE_MARBLE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GREY_MARBLE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OLIVINE_MARBLE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.AMPHIBOLITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CATACLASITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ECLOGITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GRANULITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GREISEN);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.METAQUARTZITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MIGMATITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MYLONITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PHYLLITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PSEUDOTACHYLYTE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SERPENTINITE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SKARN);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SOAPSTONE);

        // ore
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHALCOPYRITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_CHALCOPYRITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHALCOCITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_CHALCOCITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BORNITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_BORNITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MALACHITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_MALACHITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHESSYLITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_CHESSYLITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CUPRITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_CUPRITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PYRITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_PYRITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MAGNETITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_MAGNETITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.HEMATITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_HEMATITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ILMENITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_ILMENITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LIMONITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_LIMONITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SIDERITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_SIDERITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GALENA_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_GALENA_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SPHALERITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_SPHALERITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SMITHSONITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_SMITHSONITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ZINCITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_ZINCITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CASSITERITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_CASSITERITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.STANNITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_STANNITE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.NICKELINE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_NICKELINE_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ANNABERGITE_ORE);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.COPPER_POWDER, Models.GENERATED);
        itemModelGenerator.register(ModItems.PYRITE, Models.GENERATED);
    }
}
