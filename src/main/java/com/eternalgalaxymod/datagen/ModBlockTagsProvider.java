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
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;


public class ModBlockTagsProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagsProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(BlockTags.SHOVEL_MINEABLE)
                // sediment
                .add(ModBlocks.BOULDER_CLAY)
                .add(ModBlocks.LOESS)
                .add(ModBlocks.PEAT)
                .add(ModBlocks.LATERITE)
                .add(ModBlocks.KAOLIN)
                .add(ModBlocks.BENTONITE);

        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                // rock - sedimentary
                // shale
                .add(ModBlocks.SHALE)
                .add(ModBlocks.BLACK_SHALE)
                .add(ModBlocks.BITUMINOUS_SHALE)
                .add(ModBlocks.OIL_SHALE)
                // sandstone
                .add(ModBlocks.SANDSTONE)
                .add(ModBlocks.GLAUCONITIC_SANDSTONE)
                .add(ModBlocks.RED_SANDSTONE)
                .add(ModBlocks.MILLET_SEED_SANDSTONE)
                .add(ModBlocks.MICACEOUS_SANDSTONE)
                .add(ModBlocks.LIMONITIC_SANDSTONE)
                .add(ModBlocks.GREYWACKE)
                .add(ModBlocks.ARKOSE)
                // gritstone
                .add(ModBlocks.QUARTZ_GRITSTONE)
                .add(ModBlocks.FELDSPATHIC_GRITSTONE)
                // mudstone / siltstone
                .add(ModBlocks.SILTSTONE)
                .add(ModBlocks.MUDSTONE)
                .add(ModBlocks.CALCAREOUS_MUDSTONE)
                // marl
                .add(ModBlocks.RED_MARL)
                .add(ModBlocks.GREEN_MARL)
                // limestone
                .add(ModBlocks.LIMESTONE)
                .add(ModBlocks.CHALK)
                .add(ModBlocks.RED_CHALK)
                .add(ModBlocks.OOLITIC_LIMESTONE)
                .add(ModBlocks.PISOLITIC_LIMESTONE)
                .add(ModBlocks.COQUINA)
                .add(ModBlocks.STROMATOLITE)
                .add(ModBlocks.REEF_LIMESTONE)
                // dolostone
                .add(ModBlocks.DOLOSTONE)
                // evaporite
                .add(ModBlocks.ROCK_SALT)
                .add(ModBlocks.ROCK_GYPSUM)
                .add(ModBlocks.ANHYDRITE)
                // coal
                .add(ModBlocks.BITUMINOUS_COAL)
                .add(ModBlocks.ANTHRACITE)
                .add(ModBlocks.LIGNITE)
                .add(ModBlocks.JET)
                // chert
                .add(ModBlocks.CHERT)
                // diatomite
                .add(ModBlocks.DIATOMITE)
                // radiolarite
                .add(ModBlocks.RADIOLARITE)
                // geyserite
                .add(ModBlocks.GEYSERITE)
                // phosphorite
                .add(ModBlocks.PHOSPHORITE)
                // potash rock
                .add(ModBlocks.POTASH_ROCK)
                // tufa
                .add(ModBlocks.TUFA)
                // travertine
                .add(ModBlocks.TRAVERTINE)
                // banded iron formation
                .add(ModBlocks.BANDED_IRON_FORMATION)
                // tillite
                .add(ModBlocks.TILLITE)
                // bauxite
                .add(ModBlocks.BAUXITE)
                // conglomerate
                .add(ModBlocks.QUARTZ_CONGLOMERATE)
                .add(ModBlocks.POLYGENETIC_CONGLOMERATE)
                // breccia
                .add(ModBlocks.BRECCIA)
                .add(ModBlocks.LIMESTONE_BRECCIA)
                // orthoquartzite
                .add(ModBlocks.PINK_ORTHOQUARTZITE)
                .add(ModBlocks.GREY_ORTHOQUARTZITE)

                // rock - igneous
                // granite
                .add(ModBlocks.GRANITE)
                .add(ModBlocks.PINK_GRANITE)
                .add(ModBlocks.WHITE_GRANITE)
                .add(ModBlocks.PORPHYRITIC_GRANITE)
                .add(ModBlocks.GRAPHIC_GRANITE)
                .add(ModBlocks.HORNBLENDE_GRANITE)
                .add(ModBlocks.WHITE_MICROGRANITE)
                .add(ModBlocks.PINK_MICROGRANITE)
                .add(ModBlocks.PORPHYRITIC_MICROGRANITE)
                // diorite / granodiorite
                .add(ModBlocks.DIORITE)
                .add(ModBlocks.PINK_GRANODIORITE)
                .add(ModBlocks.WHITE_GRANODIORITE)
                .add(ModBlocks.TONALITE)
                // gabbro
                .add(ModBlocks.GABBRO)
                .add(ModBlocks.LAYERED_GABBRO)
                .add(ModBlocks.OLIVINE_GABBRO)
                .add(ModBlocks.LEUCOGABBRO)
                .add(ModBlocks.BOJITE)
                // pegmatite
                .add(ModBlocks.PEGMATITE)
                .add(ModBlocks.FELDSPAR_PEGMATITE)
                .add(ModBlocks.MICA_PEGMATITE)
                .add(ModBlocks.TOURMALINE_PEGMATITE)
                // peridotite
                .add(ModBlocks.DUNITE)
                .add(ModBlocks.GARNET_PERIDOTITE)
                .add(ModBlocks.HARZBURGITE)
                .add(ModBlocks.LHERZOLITE)
                // basalt
                .add(ModBlocks.BASALT)
                .add(ModBlocks.PORPHYRITIC_BASALT)
                .add(ModBlocks.VESICULAR_BASALT)
                // andesite
                .add(ModBlocks.ANDESITE)
                .add(ModBlocks.PORPHYRITIC_ANDESITE)
                // rhyolite / dacite
                .add(ModBlocks.RHYOLITE)
                .add(ModBlocks.BANDED_RHYOLITE)
                .add(ModBlocks.DACITE)
                // trachyte
                .add(ModBlocks.TRACHYTE)
                .add(ModBlocks.PORPHYRITIC_TRACHYTE)
                // latite
                .add(ModBlocks.LATITE)
                // syenite
                .add(ModBlocks.SYENITE)
                .add(ModBlocks.NEPHELINE_SYENITE)
                .add(ModBlocks.LARVIKITE)
                // monzonite
                .add(ModBlocks.MONZONITE)
                .add(ModBlocks.ADAMELLITE)
                // phonolite
                .add(ModBlocks.PHONOLITE)
                // nephelinite
                .add(ModBlocks.NEPHELINITE)
                // basanite
                .add(ModBlocks.BASANITE)
                // porphyry
                .add(ModBlocks.QUARTZ_PORPHYRY)
                .add(ModBlocks.GRANOPHYRE)
                .add(ModBlocks.RHOMB_PORPHYRY)
                // obsidian
                .add(ModBlocks.OBSIDIAN)
                .add(ModBlocks.SNOWFLAKE_OBSIDIAN)
                // pitchstone
                .add(ModBlocks.PITCHSTONE)
                .add(ModBlocks.PORPHYRITIC_PITCHSTONE)
                // tuff
                .add(ModBlocks.LITHIC_TUFF)
                .add(ModBlocks.CRYSTAL_TUFF)
                .add(ModBlocks.IGNIMBRITE)
                .add(ModBlocks.AGGLOMERATE)
                .add(ModBlocks.ANORTHOSITE)
                .add(ModBlocks.CARBONATITE)
                .add(ModBlocks.CHARNOCKITE)
                .add(ModBlocks.DOLERITE)
                .add(ModBlocks.HORNBLENDITE)
                .add(ModBlocks.KIMBERLITE)
                .add(ModBlocks.KOMATIITE)
                .add(ModBlocks.LAMPROPHYRE)
                .add(ModBlocks.NORITE)
                .add(ModBlocks.PAHOEHOE_LAVA)
                .add(ModBlocks.PICRITE)
                .add(ModBlocks.PUMICE)
                .add(ModBlocks.PYROXENITE)
                .add(ModBlocks.SPILITE)
                .add(ModBlocks.TROCTOLITE)
                .add(ModBlocks.XENOLITH)

                // rock - metamorphic
                // schist
                .add(ModBlocks.SCHIST)
                .add(ModBlocks.GARNET_SCHIST)
                .add(ModBlocks.FOLDED_SCHIST)
                .add(ModBlocks.MUSCOVITE_SCHIST)
                .add(ModBlocks.BIOTITE_SCHIST)
                .add(ModBlocks.KYANITE_SCHIST)
                .add(ModBlocks.BLUESCHIST)
                .add(ModBlocks.GREENSCHIST)
                .add(ModBlocks.TALC_SCHIST)
                .add(ModBlocks.GRAPHITE_SCHIST)
                .add(ModBlocks.STAUROLITE_SCHIST)
                // gneiss
                .add(ModBlocks.GNEISS)
                .add(ModBlocks.FOLDED_GNEISS)
                .add(ModBlocks.AUGEN_GNEISS)
                .add(ModBlocks.GRANULAR_GNEISS)
                // hornfels
                .add(ModBlocks.HORNFELS)
                .add(ModBlocks.CORDIERITE_HORNFELS)
                .add(ModBlocks.PYROXENE_HORNFELS)
                .add(ModBlocks.GARNET_HORNFELS)
                .add(ModBlocks.CHIASTOLITE_HORNFELS)
                .add(ModBlocks.HALLEFLINTA)
                // slate
                .add(ModBlocks.GREEN_SLATE)
                .add(ModBlocks.BLACK_SLATE)
                .add(ModBlocks.PYRITIC_SLATE)
                .add(ModBlocks.SPOTTED_SLATE)
                // marble
                .add(ModBlocks.GREEN_MARBLE)
                .add(ModBlocks.BLUE_MARBLE)
                .add(ModBlocks.GREY_MARBLE)
                .add(ModBlocks.OLIVINE_MARBLE)
                .add(ModBlocks.AMPHIBOLITE)
                .add(ModBlocks.CATACLASITE)
                .add(ModBlocks.ECLOGITE)
                .add(ModBlocks.GRANULITE)
                .add(ModBlocks.GREISEN)
                .add(ModBlocks.METAQUARTZITE)
                .add(ModBlocks.MIGMATITE)
                .add(ModBlocks.MYLONITE)
                .add(ModBlocks.PHYLLITE)
                .add(ModBlocks.PSEUDOTACHYLYTE)
                .add(ModBlocks.SERPENTINITE)
                .add(ModBlocks.SKARN)
                .add(ModBlocks.SOAPSTONE)

                // ore
                .add(ModBlocks.CHALCOPYRITE_ORE)
                .add(ModBlocks.DEEPSLATE_CHALCOPYRITE_ORE)
                .add(ModBlocks.CHALCOCITE_ORE)
                .add(ModBlocks.DEEPSLATE_CHALCOCITE_ORE)
                .add(ModBlocks.BORNITE_ORE)
                .add(ModBlocks.DEEPSLATE_BORNITE_ORE)
                .add(ModBlocks.MALACHITE_ORE)
                .add(ModBlocks.DEEPSLATE_MALACHITE_ORE)
                .add(ModBlocks.CHESSYLITE_ORE)
                .add(ModBlocks.DEEPSLATE_CHESSYLITE_ORE)
                .add(ModBlocks.CUPRITE_ORE)
                .add(ModBlocks.DEEPSLATE_CUPRITE_ORE)
                .add(ModBlocks.PYRITE_ORE)
                .add(ModBlocks.DEEPSLATE_PYRITE_ORE)
                .add(ModBlocks.MAGNETITE_ORE)
                .add(ModBlocks.DEEPSLATE_MAGNETITE_ORE)
                .add(ModBlocks.HEMATITE_ORE)
                .add(ModBlocks.DEEPSLATE_HEMATITE_ORE)
                .add(ModBlocks.ILMENITE_ORE)
                .add(ModBlocks.DEEPSLATE_ILMENITE_ORE)
                .add(ModBlocks.LIMONITE_ORE)
                .add(ModBlocks.DEEPSLATE_LIMONITE_ORE)
                .add(ModBlocks.SIDERITE_ORE)
                .add(ModBlocks.DEEPSLATE_SIDERITE_ORE)
                .add(ModBlocks.GALENA_ORE)
                .add(ModBlocks.DEEPSLATE_GALENA_ORE)
                .add(ModBlocks.SPHALERITE_ORE)
                .add(ModBlocks.DEEPSLATE_SPHALERITE_ORE)
                .add(ModBlocks.SMITHSONITE_ORE)
                .add(ModBlocks.DEEPSLATE_SMITHSONITE_ORE)
                .add(ModBlocks.ZINCITE_ORE)
                .add(ModBlocks.DEEPSLATE_ZINCITE_ORE)
                .add(ModBlocks.CASSITERITE_ORE)
                .add(ModBlocks.DEEPSLATE_CASSITERITE_ORE)
                .add(ModBlocks.STANNITE_ORE)
                .add(ModBlocks.DEEPSLATE_STANNITE_ORE)
                .add(ModBlocks.NICKELINE_ORE)
                .add(ModBlocks.DEEPSLATE_NICKELINE_ORE)
                .add(ModBlocks.ANNABERGITE_ORE);

        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                // rock - stone tier (mohs 3.0-4.9)
                .add(ModBlocks.SANDSTONE)
                .add(ModBlocks.GLAUCONITIC_SANDSTONE)
                .add(ModBlocks.RED_SANDSTONE)
                .add(ModBlocks.MILLET_SEED_SANDSTONE)
                .add(ModBlocks.MICACEOUS_SANDSTONE)
                .add(ModBlocks.LIMONITIC_SANDSTONE)
                .add(ModBlocks.GREYWACKE)
                .add(ModBlocks.ARKOSE)
                .add(ModBlocks.QUARTZ_GRITSTONE)
                .add(ModBlocks.FELDSPATHIC_GRITSTONE)
                .add(ModBlocks.SILTSTONE)
                .add(ModBlocks.LIMESTONE)
                .add(ModBlocks.OOLITIC_LIMESTONE)
                .add(ModBlocks.PISOLITIC_LIMESTONE)
                .add(ModBlocks.STROMATOLITE)
                .add(ModBlocks.REEF_LIMESTONE)
                .add(ModBlocks.DOLOSTONE)
                .add(ModBlocks.ANHYDRITE)
                .add(ModBlocks.GEYSERITE)
                .add(ModBlocks.PHOSPHORITE)
                .add(ModBlocks.TRAVERTINE)
                .add(ModBlocks.TILLITE)
                .add(ModBlocks.QUARTZ_CONGLOMERATE)
                .add(ModBlocks.POLYGENETIC_CONGLOMERATE)
                .add(ModBlocks.BRECCIA)
                .add(ModBlocks.LIMESTONE_BRECCIA)
                .add(ModBlocks.VESICULAR_BASALT)
                .add(ModBlocks.CRYSTAL_TUFF)
                .add(ModBlocks.IGNIMBRITE)
                .add(ModBlocks.CARBONATITE)
                .add(ModBlocks.KIMBERLITE)
                .add(ModBlocks.PAHOEHOE_LAVA)
                .add(ModBlocks.XENOLITH)
                .add(ModBlocks.SCHIST)
                .add(ModBlocks.GARNET_SCHIST)
                .add(ModBlocks.FOLDED_SCHIST)
                .add(ModBlocks.MUSCOVITE_SCHIST)
                .add(ModBlocks.BIOTITE_SCHIST)
                .add(ModBlocks.KYANITE_SCHIST)
                .add(ModBlocks.BLUESCHIST)
                .add(ModBlocks.GREENSCHIST)
                .add(ModBlocks.STAUROLITE_SCHIST)
                .add(ModBlocks.GREEN_SLATE)
                .add(ModBlocks.BLACK_SLATE)
                .add(ModBlocks.PYRITIC_SLATE)
                .add(ModBlocks.SPOTTED_SLATE)
                .add(ModBlocks.GREEN_MARBLE)
                .add(ModBlocks.BLUE_MARBLE)
                .add(ModBlocks.GREY_MARBLE)
                .add(ModBlocks.OLIVINE_MARBLE)
                .add(ModBlocks.CATACLASITE)
                .add(ModBlocks.MYLONITE)
                .add(ModBlocks.SERPENTINITE)
                // ore
                .add(ModBlocks.CHALCOPYRITE_ORE)
                .add(ModBlocks.DEEPSLATE_CHALCOPYRITE_ORE)
                .add(ModBlocks.CHALCOCITE_ORE)
                .add(ModBlocks.DEEPSLATE_CHALCOCITE_ORE)
                .add(ModBlocks.BORNITE_ORE)
                .add(ModBlocks.DEEPSLATE_BORNITE_ORE)
                .add(ModBlocks.MALACHITE_ORE)
                .add(ModBlocks.DEEPSLATE_MALACHITE_ORE)
                .add(ModBlocks.CHESSYLITE_ORE)
                .add(ModBlocks.DEEPSLATE_CHESSYLITE_ORE)
                .add(ModBlocks.CUPRITE_ORE)
                .add(ModBlocks.DEEPSLATE_CUPRITE_ORE)
                .add(ModBlocks.PYRITE_ORE)
                .add(ModBlocks.DEEPSLATE_PYRITE_ORE)
                .add(ModBlocks.MAGNETITE_ORE)
                .add(ModBlocks.DEEPSLATE_MAGNETITE_ORE)
                .add(ModBlocks.HEMATITE_ORE)
                .add(ModBlocks.DEEPSLATE_HEMATITE_ORE)
                .add(ModBlocks.ILMENITE_ORE)
                .add(ModBlocks.DEEPSLATE_ILMENITE_ORE)
                .add(ModBlocks.LIMONITE_ORE)
                .add(ModBlocks.DEEPSLATE_LIMONITE_ORE)
                .add(ModBlocks.SIDERITE_ORE)
                .add(ModBlocks.DEEPSLATE_SIDERITE_ORE)
                .add(ModBlocks.ANNABERGITE_ORE)
                ;

        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                // rock - iron tier (mohs 5.0-6.4)
                .add(ModBlocks.RADIOLARITE)
                .add(ModBlocks.BANDED_IRON_FORMATION)
                .add(ModBlocks.DIORITE)
                .add(ModBlocks.TONALITE)
                .add(ModBlocks.GABBRO)
                .add(ModBlocks.LAYERED_GABBRO)
                .add(ModBlocks.OLIVINE_GABBRO)
                .add(ModBlocks.LEUCOGABBRO)
                .add(ModBlocks.BOJITE)
                .add(ModBlocks.PEGMATITE)
                .add(ModBlocks.FELDSPAR_PEGMATITE)
                .add(ModBlocks.MICA_PEGMATITE)
                .add(ModBlocks.TOURMALINE_PEGMATITE)
                .add(ModBlocks.HARZBURGITE)
                .add(ModBlocks.LHERZOLITE)
                .add(ModBlocks.BASALT)
                .add(ModBlocks.PORPHYRITIC_BASALT)
                .add(ModBlocks.ANDESITE)
                .add(ModBlocks.PORPHYRITIC_ANDESITE)
                .add(ModBlocks.RHYOLITE)
                .add(ModBlocks.BANDED_RHYOLITE)
                .add(ModBlocks.DACITE)
                .add(ModBlocks.TRACHYTE)
                .add(ModBlocks.PORPHYRITIC_TRACHYTE)
                .add(ModBlocks.LATITE)
                .add(ModBlocks.SYENITE)
                .add(ModBlocks.NEPHELINE_SYENITE)
                .add(ModBlocks.LARVIKITE)
                .add(ModBlocks.MONZONITE)
                .add(ModBlocks.ADAMELLITE)
                .add(ModBlocks.PHONOLITE)
                .add(ModBlocks.NEPHELINITE)
                .add(ModBlocks.BASANITE)
                .add(ModBlocks.QUARTZ_PORPHYRY)
                .add(ModBlocks.GRANOPHYRE)
                .add(ModBlocks.RHOMB_PORPHYRY)
                .add(ModBlocks.PITCHSTONE)
                .add(ModBlocks.PORPHYRITIC_PITCHSTONE)
                .add(ModBlocks.ANORTHOSITE)
                .add(ModBlocks.DOLERITE)
                .add(ModBlocks.HORNBLENDITE)
                .add(ModBlocks.KOMATIITE)
                .add(ModBlocks.LAMPROPHYRE)
                .add(ModBlocks.NORITE)
                .add(ModBlocks.PICRITE)
                .add(ModBlocks.PYROXENITE)
                .add(ModBlocks.SPILITE)
                .add(ModBlocks.TROCTOLITE)
                .add(ModBlocks.GNEISS)
                .add(ModBlocks.FOLDED_GNEISS)
                .add(ModBlocks.AUGEN_GNEISS)
                .add(ModBlocks.GRANULAR_GNEISS)
                .add(ModBlocks.HORNFELS)
                .add(ModBlocks.CORDIERITE_HORNFELS)
                .add(ModBlocks.PYROXENE_HORNFELS)
                .add(ModBlocks.GARNET_HORNFELS)
                .add(ModBlocks.CHIASTOLITE_HORNFELS)
                .add(ModBlocks.HALLEFLINTA)
                .add(ModBlocks.AMPHIBOLITE)
                .add(ModBlocks.GRANULITE)
                .add(ModBlocks.GREISEN)
                .add(ModBlocks.MIGMATITE)
                .add(ModBlocks.PSEUDOTACHYLYTE)
                .add(ModBlocks.SKARN)
                // ore
                .add(ModBlocks.GALENA_ORE)
                .add(ModBlocks.DEEPSLATE_GALENA_ORE)
                .add(ModBlocks.SPHALERITE_ORE)
                .add(ModBlocks.DEEPSLATE_SPHALERITE_ORE)
                .add(ModBlocks.SMITHSONITE_ORE)
                .add(ModBlocks.DEEPSLATE_SMITHSONITE_ORE)
                .add(ModBlocks.ZINCITE_ORE)
                .add(ModBlocks.DEEPSLATE_ZINCITE_ORE)
                .add(ModBlocks.CASSITERITE_ORE)
                .add(ModBlocks.DEEPSLATE_CASSITERITE_ORE)
                .add(ModBlocks.STANNITE_ORE)
                .add(ModBlocks.DEEPSLATE_STANNITE_ORE)
                .add(ModBlocks.NICKELINE_ORE)
                .add(ModBlocks.DEEPSLATE_NICKELINE_ORE)
                ;

        getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                // rock - diamond tier (mohs >= 6.5; obsidian glass per vanilla habit)
                .add(ModBlocks.CHERT)
                .add(ModBlocks.PINK_ORTHOQUARTZITE)
                .add(ModBlocks.GREY_ORTHOQUARTZITE)
                .add(ModBlocks.GRANITE)
                .add(ModBlocks.PINK_GRANITE)
                .add(ModBlocks.WHITE_GRANITE)
                .add(ModBlocks.PORPHYRITIC_GRANITE)
                .add(ModBlocks.GRAPHIC_GRANITE)
                .add(ModBlocks.HORNBLENDE_GRANITE)
                .add(ModBlocks.WHITE_MICROGRANITE)
                .add(ModBlocks.PINK_MICROGRANITE)
                .add(ModBlocks.PORPHYRITIC_MICROGRANITE)
                .add(ModBlocks.PINK_GRANODIORITE)
                .add(ModBlocks.WHITE_GRANODIORITE)
                .add(ModBlocks.DUNITE)
                .add(ModBlocks.GARNET_PERIDOTITE)
                .add(ModBlocks.OBSIDIAN)
                .add(ModBlocks.SNOWFLAKE_OBSIDIAN)
                .add(ModBlocks.CHARNOCKITE)
                .add(ModBlocks.ECLOGITE)
                .add(ModBlocks.METAQUARTZITE)
                ;
    }
}
