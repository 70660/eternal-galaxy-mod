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
    public static final Block BRASS_ORE = register("ore/rockore/brass_ore", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .requiresTool()
            .strength(3.0F, 3.0F)));

    public static final Block DEEPSLATE_BRASS_ORE = register("ore/deepslateore/deepslate_brass_ore", new Block(AbstractBlock.Settings.create()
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

    //sediment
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

    //ROCK

    public static final Block SHALE = register("rockblock/shale", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BLACK_SHALE = register("rockblock/black_shale", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BITUMINOUS_SHALE = register("rockblock/bituminous_shale", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GRANITE = register("rockblock/granite/granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));

    public static final Block PINK_GRANITE = register("rockblock/granite/pink_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));

    public static final Block WHITE_GRANITE = register("rockblock/granite/white_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));

    public static final Block PORPHYRITIC_GRANITE = register("rockblock/granite/porphyritic_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));

    public static final Block GRAPHIC_GRANITE = register("rockblock/granite/graphic_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));

    public static final Block HORNBLENDE_GRANITE = register("rockblock/granite/hornblende_granite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool().strength(4.5F, 6.0F)));

    public static final Block WHITE_MICROGRANITE = register("rockblock/granite/white_microgranite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PINK_MICROGRANITE = register("rockblock/granite/pink_microgranite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PORPHYRITIC_MICROGRANITE = register("rockblock/granite/porphyritic_microgranite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block LIMESTONE = register("rockblock/limestone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block KIMBERLITE = register("rockblock/kimberlite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block CARBONATITE = register("rockblock/carbonatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SCHIST = register("rockblock/schist/schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GARNET_SCHIST = register("rockblock/schist/garnet_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block FOLDED_SCHIST = register("rockblock/schist/folded_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block MUSCOVITE_SCHIST = register("rockblock/schist/muscovite_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BIOTITE_SCHIST = register("rockblock/schist/biotite_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block KYANITE_SCHIST = register("rockblock/schist/kyanite_schist",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GABBRO = register("rockblock/gabbro/gabbro",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block LAYERED_GABBRO = register("rockblock/gabbro/layered_gabbro",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block OLIVINE_GABBRO = register("rockblock/gabbro/olivine_gabbro",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));
    public static final Block LEUCOGABBRO = register("rockblock/gabbro/leucogabbro",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BOJITE = register("rockblock/gabbro/bojite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PEGMATITE = register("rockblock/pegmatite/pegmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));

    public static final Block FELDSPAR_PEGMATITE = register("rockblock/pegmatite/feldspar_pegmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));

    public static final Block MICA_PEGMATITE = register("rockblock/pegmatite/mica_pegmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));

    public static final Block TOURMALINE_PEGMATITE = register("rockblock/pegmatite/tourmaline_pegmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));

    public static final Block DOLOSTONE = register("rockblock/dolostone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F,6.0F)));

    public static final Block HORNFELS = register("rockblock/hornfels/hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block CORDIERITE_HORNFELS = register("rockblock/hornfels/cordierite_hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PYROXENE_HORNFELS = register("rockblock/hornfels/pyroxene_hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GARNET_HORNFELS = register("rockblock/hornfels/garnet_hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block CHIASTOLITE_HORNFELS = register("rockblock/hornfels/chiastolite_hornfels",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block HALLEFLINTA = register("rockblock/hornfels/halleflinta",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SERPENTINITE = register("rockblock/serpentinite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BASALT = register("rockblock/basalt/basalt",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));

    public static final Block PORPHYRITIC_BASALT = register("rockblock/basalt/porphyritic_basalt",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));

    public static final Block VESICULAR_BASALT = register("rockblock/basalt/vesicular_basalt",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(3.5F, 6.0F)));

    public static final Block GNEISS = register("rockblock/gneiss/gneiss",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block FOLDED_GNEISS = register("rockblock/gneiss/folded_gneiss",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block AUGEN_GNEISS = register("rockblock/gneiss/augen_gneiss",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GRANULAR_GNEISS = register("rockblock/gneiss/granular_gneiss",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block NORITE = register("rockblock/norite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SKARN = register("rockblock/skarn",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block EVAPORITE = register("rockblock/evaporite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SYENITE = register("rockblock/syenite/syenite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block NEPHELINE_SYENITE = register("rockblock/syenite/nepheline_syenite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block LARVIKITE = register("rockblock/syenite/larvikite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block ANORTHOSITE = register("rockblock/anorthosite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block DOLERITE = register("rockblock/dolerite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block TROCTOLITE = register("rockblock/troctolite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GARNET_PERIDOTITE = register("rockblock/peridotite/garnet_peridotite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block DUNITE = register("rockblock/peridotite/dunite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PYROXENITE = register("rockblock/pyroxenite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block RHYOLITE = register("rockblock/rhyolite/rhyolite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BANDED_RHYOLITE = register("rockblock/rhyolite/banded_rhyolite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block DACITE = register("rockblock/dacite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block ADAMELLITE = register("rockblock/adamellite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block XENOLITH = register("rockblock/xenolith",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block QUARTZ_PORPHYRY = register("rockblock/porphyry/quartz_porphyry",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GRANOPHYRE = register("rockblock/porphyry/granophyre",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block RHOMB_PORPHYRY = register("rockblock/porphyry/rhomb_porphyry",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block DIORITE = register("rockblock/diorite/diorite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PINK_GRANODIORITE = register("rockblock/diorite/pink_granodiorite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block WHITE_GRANODIORITE = register("rockblock/diorite/white_granodiorite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block OBSIDIAN = register("rockblock/obsidian/obsidian",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SNOWFLAKE_OBSIDIAN = register("rockblock/obsidian/snowflake_obsidian",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PITCHSTONE = register("rockblock/pitchstone/pitchstone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PORPHYRITIC_PITCHSTONE = register("rockblock/pitchstone/porphyritic_pitchstone",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block LAMPROPHYRE = register("rockblock/lamprophyre",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block ANDESITE = register("rockblock/andesite/andesite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PORPHYRITIC_ANDESITE = register("rockblock/andesite/porphyritic_andesite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block TRACHYTE = register("rockblock/trachyte/trachyte",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PORPHYRITIC_TRACHYTE = register("rockblock/trachyte/porphyritic_trachyte",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SPILITE = register("rockblock/spilite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block AGGLOMERATE = register("rockblock/agglomerate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block LITHIC_TUFF = register("rockblock/tuff/lithic_tuff",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block CRYSTAL_TUFF = register("rockblock/tuff/crystal_tuff",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block IGNIMBRITE = register("rockblock/tuff/ignimbrite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PUMICE = register("rockblock/pumice",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PAHOEHOE_LAVA = register("rockblock/pahoehoe_lava",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GREEN_SLATE = register("rockblock/slate/green_slate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BLACK_SLATE = register("rockblock/slate/black_slate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PYRITIC_SLATE = register("rockblock/slate/pyritic_slate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SPOTTED_SLATE = register("rockblock/slate/spotted_slate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PHYLLITE = register("rockblock/phyllite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block MIGMATITE = register("rockblock/migmatite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block ECLOGITE = register("rockblock/eclogite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GRANULITE = register("rockblock/granulite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block AMPHIBOLITE = register("rockblock/amphibolite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GREEN_MARBLE = register("rockblock/marble/green_marble",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BLUE_MARBLE = register("rockblock/marble/blue_marble",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GREY_MARBLE = register("rockblock/marble/grey_marble",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block OLIVINE_MARBLE = register("rockblock/olivine_marble",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block METAQUARTZITE = register("rockblock/metaquartzite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block PINK_ORTHOQUARTZITE = register("rockblock/orthoquartzite/pink_orthoquartzite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GREY_ORTHOQUARTZITE = register("rockblock/orthoquartzite/grey_orthoquartzite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block MYLONITE = register("rockblock/mylonite",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block QUARTZ_CONGLOMERATE = register("rockblock/conglomerate/quartz_conglomerate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block POLYGENETIC_CONGLOMERATE = register("rockblock/conglomerate/polygenetic_conglomerate",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block BRECCIA = register("rockblock/breccia/breccia",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block LIMESTONE_BRECCIA = register("rockblock/breccia/limestone_breccia",new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SANDSTONE = register("rockblock/sandstone/sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GLAUCONITIC_SANDSTONE = register("rockblock/sandstone/glauconitic_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block RED_SANDSTONE = register("rockblock/sandstone/red_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block MILLET_SEED_SANDSTONE = register("rockblock/sandstone/millet_seed_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block MICACEOUS_SANDSTONE = register("rockblock/sandstone/micaceous_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block LIMONITIC_SANDSTONE = register("rockblock/sandstone/limonitic_sandstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GREYWACKE = register("rockblock/sandstone/greywacke", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block ARKOSE = register("rockblock/sandstone/arkose", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block QUARTZ_GRITSTONE = register("rockblock/gritstone/quartz_gritstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block FELDSPATHIC_GRITSTONE = register("rockblock/gritstone/feldspathic_gritstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block SILTSTONE = register("rockblock/siltstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block MUDSTONE = register("rockblock/mudstone/mudstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block CALCAREOUS_MUDSTONE = register("rockblock/mudstone/calcareous_mudstone", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block RED_MARL = register("rockblock/marl/red_marl", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));

    public static final Block GREEN_MARL = register("rockblock/marl/green_marl", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.STONE_GRAY)
            .instrument(Instrument.BASEDRUM)
            .requiresTool()
            .strength(1.5F, 6.0F)));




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