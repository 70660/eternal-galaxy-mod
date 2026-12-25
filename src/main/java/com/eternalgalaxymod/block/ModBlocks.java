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

package com.eternalgalaxymod.block;

import com.eternalgalaxymod.EternalGalaxyMod;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.enums.Instrument;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
    // sediment
    public static final Block BOULDER_CLAY = register("sedimentblock/boulder_clay", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .strength(1.5F, 6.0F)
            .sounds(BlockSoundGroup.GRAVEL)));
    public static final Block LOESS = register("sedimentblock/loess", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .strength(1.5F, 6.0F)
            .sounds(BlockSoundGroup.SAND)));
    public static final Block PEAT = register("sedimentblock/peat", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .strength(1.5F, 6.0F)
            .sounds(BlockSoundGroup.GRASS)));
    public static final Block LATERITE = register("sedimentblock/laterite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .strength(1.5F, 6.0F)
            .sounds(BlockSoundGroup.GRAVEL)));
    public static final Block KAOLIN = register("sedimentblock/kaolin", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .strength(1.5F, 6.0F)
            .sounds(BlockSoundGroup.SAND)));
    public static final Block BENTONITE = register("sedimentblock/bentonite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .strength(1.5F, 6.0F)
            .sounds(BlockSoundGroup.GRAVEL)));

    // rock - sedimentary
    // shale
    public static final Block SHALE = register("rockblock/sedimentary/shale", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block BLACK_SHALE = register("rockblock/sedimentary/black_shale", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block BITUMINOUS_SHALE = register("rockblock/sedimentary/bituminous_shale", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block OIL_SHALE = register("rockblock/sedimentary/oil_shale", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // sandstone
    public static final Block SANDSTONE = register("rockblock/sedimentary/sandstone/sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GLAUCONITIC_SANDSTONE = register("rockblock/sedimentary/sandstone/glauconitic_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block RED_SANDSTONE = register("rockblock/sedimentary/sandstone/red_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block MILLET_SEED_SANDSTONE = register("rockblock/sedimentary/sandstone/millet_seed_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block MICACEOUS_SANDSTONE = register("rockblock/sedimentary/sandstone/micaceous_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LIMONITIC_SANDSTONE = register("rockblock/sedimentary/sandstone/limonitic_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GREYWACKE = register("rockblock/sedimentary/sandstone/greywacke", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block ARKOSE = register("rockblock/sedimentary/sandstone/arkose", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // gritstone
    public static final Block QUARTZ_GRITSTONE = register("rockblock/sedimentary/gritstone/quartz_gritstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block FELDSPATHIC_GRITSTONE = register("rockblock/sedimentary/gritstone/feldspathic_gritstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // mudstone / siltstone
    public static final Block SILTSTONE = register("rockblock/sedimentary/siltstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block MUDSTONE = register("rockblock/sedimentary/mudstone/mudstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block CALCAREOUS_MUDSTONE = register("rockblock/sedimentary/mudstone/calcareous_mudstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // marl
    public static final Block RED_MARL = register("rockblock/sedimentary/marl/red_marl", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GREEN_MARL = register("rockblock/sedimentary/marl/green_marl", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // limestone
    public static final Block LIMESTONE = register("rockblock/sedimentary/limestone/limestone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block CHALK = register("rockblock/sedimentary/limestone/chalk",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block RED_CHALK = register("rockblock/sedimentary/limestone/red_chalk",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block OOLITIC_LIMESTONE = register("rockblock/sedimentary/limestone/oolitic_limestone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PISOLITIC_LIMESTONE = register("rockblock/sedimentary/limestone/pisolitic_limestone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block COQUINA = register("rockblock/sedimentary/limestone/coquina", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block STROMATOLITE = register("rockblock/sedimentary/limestone/stromatolite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block REEF_LIMESTONE = register("rockblock/sedimentary/limestone/reef_limestone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // dolostone
    public static final Block DOLOSTONE = register("rockblock/sedimentary/dolostone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F,6.0F)));
    // evaporite
    public static final Block ROCK_SALT = register("rockblock/sedimentary/evaporite/rock_salt", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block ROCK_GYPSUM = register("rockblock/sedimentary/evaporite/rock_gypsum", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block ANHYDRITE = register("rockblock/sedimentary/evaporite/anhydrite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // coal
    public static final Block BITUMINOUS_COAL = register("rockblock/sedimentary/coal/bituminous_coal", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block ANTHRACITE = register("rockblock/sedimentary/coal/anthracite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LIGNITE = register("rockblock/sedimentary/coal/lignite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block JET = register("rockblock/sedimentary/coal/jet", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // chert
    public static final Block CHERT = register("rockblock/sedimentary/chert", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // diatomite
    public static final Block DIATOMITE = register("rockblock/sedimentary/diatomite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // radiolarite
    public static final Block RADIOLARITE = register("rockblock/sedimentary/radiolarite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // geyserite
    public static final Block GEYSERITE = register("rockblock/sedimentary/geyserite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // phosphorite
    public static final Block PHOSPHORITE = register("rockblock/sedimentary/phosphorite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // potash rock
    public static final Block POTASH_ROCK = register("rockblock/sedimentary/potash_rock", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // tufa
    public static final Block TUFA = register("rockblock/sedimentary/tufa", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // travertine
    public static final Block TRAVERTINE = register("rockblock/sedimentary/travertine", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // banded iron formation
    public static final Block BANDED_IRON_FORMATION = register("rockblock/sedimentary/banded_iron_formation", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // tillite
    public static final Block TILLITE = register("rockblock/sedimentary/tillite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // bauxite
    public static final Block BAUXITE = register("rockblock/sedimentary/bauxite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // conglomerate
    public static final Block QUARTZ_CONGLOMERATE = register("rockblock/sedimentary/conglomerate/quartz_conglomerate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block POLYGENETIC_CONGLOMERATE = register("rockblock/sedimentary/conglomerate/polygenetic_conglomerate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // breccia
    public static final Block BRECCIA = register("rockblock/sedimentary/breccia/breccia",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LIMESTONE_BRECCIA = register("rockblock/sedimentary/breccia/limestone_breccia",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // orthoquartzite
    public static final Block PINK_ORTHOQUARTZITE = register("rockblock/sedimentary/orthoquartzite/pink_orthoquartzite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GREY_ORTHOQUARTZITE = register("rockblock/sedimentary/orthoquartzite/grey_orthoquartzite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    // rock - igneous
    // granite
    public static final Block GRANITE = register("rockblock/igneous/granite/granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));
    public static final Block PINK_GRANITE = register("rockblock/igneous/granite/pink_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));
    public static final Block WHITE_GRANITE = register("rockblock/igneous/granite/white_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));
    public static final Block PORPHYRITIC_GRANITE = register("rockblock/igneous/granite/porphyritic_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));
    public static final Block GRAPHIC_GRANITE = register("rockblock/igneous/granite/graphic_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));
    public static final Block HORNBLENDE_GRANITE = register("rockblock/igneous/granite/hornblende_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));
    public static final Block WHITE_MICROGRANITE = register("rockblock/igneous/granite/white_microgranite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PINK_MICROGRANITE = register("rockblock/igneous/granite/pink_microgranite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PORPHYRITIC_MICROGRANITE = register("rockblock/igneous/granite/porphyritic_microgranite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // diorite / granodiorite
    public static final Block DIORITE = register("rockblock/igneous/diorite/diorite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PINK_GRANODIORITE = register("rockblock/igneous/diorite/pink_granodiorite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block WHITE_GRANODIORITE = register("rockblock/igneous/diorite/white_granodiorite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block TONALITE = register("rockblock/igneous/tonalite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // gabbro
    public static final Block GABBRO = register("rockblock/igneous/gabbro/gabbro",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LAYERED_GABBRO = register("rockblock/igneous/gabbro/layered_gabbro",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block OLIVINE_GABBRO = register("rockblock/igneous/gabbro/olivine_gabbro",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LEUCOGABBRO = register("rockblock/igneous/gabbro/leucogabbro",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block BOJITE = register("rockblock/igneous/gabbro/bojite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // pegmatite
    public static final Block PEGMATITE = register("rockblock/igneous/pegmatite/pegmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));
    public static final Block FELDSPAR_PEGMATITE = register("rockblock/igneous/pegmatite/feldspar_pegmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));
    public static final Block MICA_PEGMATITE = register("rockblock/igneous/pegmatite/mica_pegmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));
    public static final Block TOURMALINE_PEGMATITE = register("rockblock/igneous/pegmatite/tourmaline_pegmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));
    // peridotite
    public static final Block DUNITE = register("rockblock/igneous/peridotite/dunite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GARNET_PERIDOTITE = register("rockblock/igneous/peridotite/garnet_peridotite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block HARZBURGITE = register("rockblock/igneous/peridotite/harzburgite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LHERZOLITE = register("rockblock/igneous/peridotite/lherzolite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // basalt
    public static final Block BASALT = register("rockblock/igneous/basalt/basalt",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));
    public static final Block PORPHYRITIC_BASALT = register("rockblock/igneous/basalt/porphyritic_basalt",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));
    public static final Block VESICULAR_BASALT = register("rockblock/igneous/basalt/vesicular_basalt",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));
    // andesite
    public static final Block ANDESITE = register("rockblock/igneous/andesite/andesite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PORPHYRITIC_ANDESITE = register("rockblock/igneous/andesite/porphyritic_andesite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // rhyolite / dacite
    public static final Block RHYOLITE = register("rockblock/igneous/rhyolite/rhyolite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block BANDED_RHYOLITE = register("rockblock/igneous/rhyolite/banded_rhyolite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block DACITE = register("rockblock/igneous/dacite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // trachyte
    public static final Block TRACHYTE = register("rockblock/igneous/trachyte/trachyte",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PORPHYRITIC_TRACHYTE = register("rockblock/igneous/trachyte/porphyritic_trachyte",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // latite
    public static final Block LATITE = register("rockblock/igneous/latite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // syenite
    public static final Block SYENITE = register("rockblock/igneous/syenite/syenite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block NEPHELINE_SYENITE = register("rockblock/igneous/syenite/nepheline_syenite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LARVIKITE = register("rockblock/igneous/syenite/larvikite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // monzonite
    public static final Block MONZONITE = register("rockblock/igneous/monzonite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block ADAMELLITE = register("rockblock/igneous/adamellite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // phonolite
    public static final Block PHONOLITE = register("rockblock/igneous/phonolite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // nephelinite
    public static final Block NEPHELINITE = register("rockblock/igneous/nephelinite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // basanite
    public static final Block BASANITE = register("rockblock/igneous/basanite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // porphyry
    public static final Block QUARTZ_PORPHYRY = register("rockblock/igneous/porphyry/quartz_porphyry",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GRANOPHYRE = register("rockblock/igneous/porphyry/granophyre",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block RHOMB_PORPHYRY = register("rockblock/igneous/porphyry/rhomb_porphyry",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // obsidian
    public static final Block OBSIDIAN = register("rockblock/igneous/obsidian/obsidian",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block SNOWFLAKE_OBSIDIAN = register("rockblock/igneous/obsidian/snowflake_obsidian",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // pitchstone
    public static final Block PITCHSTONE = register("rockblock/igneous/pitchstone/pitchstone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PORPHYRITIC_PITCHSTONE = register("rockblock/igneous/pitchstone/porphyritic_pitchstone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // tuff
    public static final Block LITHIC_TUFF = register("rockblock/igneous/tuff/lithic_tuff",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block CRYSTAL_TUFF = register("rockblock/igneous/tuff/crystal_tuff",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block IGNIMBRITE = register("rockblock/igneous/tuff/ignimbrite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block AGGLOMERATE = register("rockblock/igneous/agglomerate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block ANORTHOSITE = register("rockblock/igneous/anorthosite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block CARBONATITE = register("rockblock/igneous/carbonatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block CHARNOCKITE = register("rockblock/igneous/charnockite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block DOLERITE = register("rockblock/igneous/dolerite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block HORNBLENDITE = register("rockblock/igneous/hornblendite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block KIMBERLITE = register("rockblock/igneous/kimberlite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block KOMATIITE = register("rockblock/igneous/komatiite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LAMPROPHYRE = register("rockblock/igneous/lamprophyre",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block NORITE = register("rockblock/igneous/norite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PAHOEHOE_LAVA = register("rockblock/igneous/pahoehoe_lava",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PICRITE = register("rockblock/igneous/picrite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PUMICE = register("rockblock/igneous/pumice",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PYROXENITE = register("rockblock/igneous/pyroxenite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block SPILITE = register("rockblock/igneous/spilite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block TROCTOLITE = register("rockblock/igneous/troctolite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block XENOLITH = register("rockblock/igneous/xenolith",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    // rock - metamorphic
    // schist
    public static final Block SCHIST = register("rockblock/metamorphic/schist/schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GARNET_SCHIST = register("rockblock/metamorphic/schist/garnet_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block FOLDED_SCHIST = register("rockblock/metamorphic/schist/folded_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block MUSCOVITE_SCHIST = register("rockblock/metamorphic/schist/muscovite_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block BIOTITE_SCHIST = register("rockblock/metamorphic/schist/biotite_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block KYANITE_SCHIST = register("rockblock/metamorphic/schist/kyanite_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block BLUESCHIST = register("rockblock/metamorphic/schist/blueschist", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GREENSCHIST = register("rockblock/metamorphic/schist/greenschist", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block TALC_SCHIST = register("rockblock/metamorphic/schist/talc_schist", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GRAPHITE_SCHIST = register("rockblock/metamorphic/schist/graphite_schist", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block STAUROLITE_SCHIST = register("rockblock/metamorphic/schist/staurolite_schist", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // gneiss
    public static final Block GNEISS = register("rockblock/metamorphic/gneiss/gneiss",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block FOLDED_GNEISS = register("rockblock/metamorphic/gneiss/folded_gneiss",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block AUGEN_GNEISS = register("rockblock/metamorphic/gneiss/augen_gneiss",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GRANULAR_GNEISS = register("rockblock/metamorphic/gneiss/granular_gneiss",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // hornfels
    public static final Block HORNFELS = register("rockblock/metamorphic/hornfels/hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block CORDIERITE_HORNFELS = register("rockblock/metamorphic/hornfels/cordierite_hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PYROXENE_HORNFELS = register("rockblock/metamorphic/hornfels/pyroxene_hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GARNET_HORNFELS = register("rockblock/metamorphic/hornfels/garnet_hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block CHIASTOLITE_HORNFELS = register("rockblock/metamorphic/hornfels/chiastolite_hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block HALLEFLINTA = register("rockblock/metamorphic/hornfels/halleflinta",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // slate
    public static final Block GREEN_SLATE = register("rockblock/metamorphic/slate/green_slate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block BLACK_SLATE = register("rockblock/metamorphic/slate/black_slate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PYRITIC_SLATE = register("rockblock/metamorphic/slate/pyritic_slate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block SPOTTED_SLATE = register("rockblock/metamorphic/slate/spotted_slate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    // marble
    public static final Block GREEN_MARBLE = register("rockblock/metamorphic/marble/green_marble",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block BLUE_MARBLE = register("rockblock/metamorphic/marble/blue_marble",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GREY_MARBLE = register("rockblock/metamorphic/marble/grey_marble",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block OLIVINE_MARBLE = register("rockblock/metamorphic/olivine_marble",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block AMPHIBOLITE = register("rockblock/metamorphic/amphibolite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block CATACLASITE = register("rockblock/metamorphic/cataclasite", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block ECLOGITE = register("rockblock/metamorphic/eclogite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GRANULITE = register("rockblock/metamorphic/granulite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block GREISEN = register("rockblock/metamorphic/greisen", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block METAQUARTZITE = register("rockblock/metamorphic/metaquartzite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block MIGMATITE = register("rockblock/metamorphic/migmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block MYLONITE = register("rockblock/metamorphic/mylonite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PHYLLITE = register("rockblock/metamorphic/phyllite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block PSEUDOTACHYLYTE = register("rockblock/metamorphic/pseudotachylyte", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block SERPENTINITE = register("rockblock/metamorphic/serpentinite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block SKARN = register("rockblock/metamorphic/skarn",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block SOAPSTONE = register("rockblock/metamorphic/soapstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    // ore
    public static final Block CHALCOPYRITE_ORE = register("ore/rockore/chalcopyrite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_CHALCOPYRITE_ORE = register("ore/deepslateore/deepslate_chalcopyrite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block CHALCOCITE_ORE = register("ore/rockore/chalcocite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_CHALCOCITE_ORE = register("ore/deepslateore/deepslate_chalcocite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block BORNITE_ORE = register("ore/rockore/bornite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_BORNITE_ORE = register("ore/deepslateore/deepslate_bornite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block MALACHITE_ORE = register("ore/rockore/malachite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_MALACHITE_ORE = register("ore/deepslateore/deepslate_malachite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block CHESSYLITE_ORE = register("ore/rockore/chessylite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_CHESSYLITE_ORE = register("ore/deepslateore/deepslate_chessylite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block CUPRITE_ORE = register("ore/rockore/cuprite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_CUPRITE_ORE = register("ore/deepslateore/deepslate_cuprite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block PYRITE_ORE = register("ore/rockore/pyrite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_PYRITE_ORE = register("ore/deepslateore/deepslate_pyrite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block MAGNETITE_ORE = register("ore/rockore/magnetite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_MAGNETITE_ORE = register("ore/deepslateore/deepslate_magnetite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block HEMATITE_ORE = register("ore/rockore/hematite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_HEMATITE_ORE = register("ore/deepslateore/deepslate_hematite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block ILMENITE_ORE = register("ore/rockore/ilmenite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_ILMENITE_ORE = register("ore/deepslateore/deepslate_ilmenite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block LIMONITE_ORE = register("ore/rockore/limonite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_LIMONITE_ORE = register("ore/deepslateore/deepslate_limonite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block SIDERITE_ORE = register("ore/rockore/siderite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_SIDERITE_ORE = register("ore/deepslateore/deepslate_siderite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block GALENA_ORE = register("ore/rockore/galena_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_GALENA_ORE = register("ore/deepslateore/deepslate_galena_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block SPHALERITE_ORE = register("ore/rockore/sphalerite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_SPHALERITE_ORE = register("ore/deepslateore/deepslate_sphalerite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block SMITHSONITE_ORE = register("ore/rockore/smithsonite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_SMITHSONITE_ORE = register("ore/deepslateore/deepslate_smithsonite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block ZINCITE_ORE = register("ore/rockore/zincite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_ZINCITE_ORE = register("ore/deepslateore/deepslate_zincite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block CASSITERITE_ORE = register("ore/rockore/cassiterite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_CASSITERITE_ORE = register("ore/deepslateore/deepslate_cassiterite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block STANNITE_ORE = register("ore/rockore/stannite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_STANNITE_ORE = register("ore/deepslateore/deepslate_stannite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block NICKELINE_ORE = register("ore/rockore/nickeline_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));
    public static final Block DEEPSLATE_NICKELINE_ORE = register("ore/deepslateore/deepslate_nickeline_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.DEEPSLATE_GRAY)
            .requiresTool()
            .strength(4.5F, 3.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block ANNABERGITE_ORE = register("ore/rockore/annabergite_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));

    public static Block register(String id, Block block) {
        registerBlockItems(id, block);
        return Registry.register(Registries.BLOCK, new Identifier(EternalGalaxyMod.MOD_ID, id), block);
    }

    public static void registerBlockItems(String id, Block block) {
            Registry.register(Registries.ITEM, new Identifier(EternalGalaxyMod.MOD_ID, id),
                    new BlockItem(block,new Item.Settings()));
    }

    public static void registerModBlocks() {

    }
}