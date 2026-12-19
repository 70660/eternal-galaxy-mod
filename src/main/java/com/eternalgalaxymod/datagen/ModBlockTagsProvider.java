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
                //sediment
                .add(ModBlocks.BOULDER_CLAY)
                .add(ModBlocks.LOESS);
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                //rock
                .add(ModBlocks.SHALE)
                .add(ModBlocks.BLACK_SHALE)
                .add(ModBlocks.BITUMINOUS_SHALE)
                .add(ModBlocks.GRANITE)
                .add(ModBlocks.PINK_GRANITE)
                .add(ModBlocks.WHITE_GRANITE)
                .add(ModBlocks.PORPHYRITIC_GRANITE)
                .add(ModBlocks.GRAPHIC_GRANITE)
                .add(ModBlocks.HORNBLENDE_GRANITE)
                .add(ModBlocks.WHITE_MICROGRANITE)
                .add(ModBlocks.PINK_MICROGRANITE)
                .add(ModBlocks.PORPHYRITIC_MICROGRANITE)
                .add(ModBlocks.LIMESTONE)
                .add(ModBlocks.KIMBERLITE)
                .add(ModBlocks.CARBONATITE)
                .add(ModBlocks.SCHIST)
                .add(ModBlocks.GARNET_SCHIST)
                .add(ModBlocks.FOLDED_SCHIST)
                .add(ModBlocks.MUSCOVITE_SCHIST)
                .add(ModBlocks.BIOTITE_SCHIST)
                .add(ModBlocks.KYANITE_SCHIST)
                .add(ModBlocks.GABBRO)
                .add(ModBlocks.LAYERED_GABBRO)
                .add(ModBlocks.OLIVINE_GABBRO)
                .add(ModBlocks.LEUCOGABBRO)
                .add(ModBlocks.BOJITE)
                .add(ModBlocks.PEGMATITE)
                .add(ModBlocks.FELDSPAR_PEGMATITE)
                .add(ModBlocks.MICA_PEGMATITE)
                .add(ModBlocks.TOURMALINE_PEGMATITE)
                .add(ModBlocks.DOLOSTONE)
                .add(ModBlocks.HORNFELS)
                .add(ModBlocks.CORDIERITE_HORNFELS)
                .add(ModBlocks.PYROXENE_HORNFELS)
                .add(ModBlocks.GARNET_HORNFELS)
                .add(ModBlocks.CHIASTOLITE_HORNFELS)
                .add(ModBlocks.HALLEFLINTA)
                .add(ModBlocks.SERPENTINITE)
                .add(ModBlocks.BASALT)
                .add(ModBlocks.PORPHYRITIC_BASALT)
                .add(ModBlocks.VESICULAR_BASALT)
                .add(ModBlocks.GNEISS)
                .add(ModBlocks.FOLDED_GNEISS)
                .add(ModBlocks.AUGEN_GNEISS)
                .add(ModBlocks.GRANULAR_GNEISS)
                .add(ModBlocks.NORITE)
                .add(ModBlocks.SKARN)
                .add(ModBlocks.EVAPORITE)
                .add(ModBlocks.SYENITE)
                .add(ModBlocks.NEPHELINE_SYENITE)
                .add(ModBlocks.LARVIKITE)
                .add(ModBlocks.ANORTHOSITE)
                .add(ModBlocks.DOLERITE)
                .add(ModBlocks.TROCTOLITE)
                .add(ModBlocks.GARNET_PERIDOTITE)
                .add(ModBlocks.DUNITE)
                .add(ModBlocks.PYROXENITE)
                .add(ModBlocks.RHYOLITE)
                .add(ModBlocks.BANDED_RHYOLITE)
                .add(ModBlocks.DACITE)
                .add(ModBlocks.ADAMELLITE)
                .add(ModBlocks.XENOLITH)
                .add(ModBlocks.QUARTZ_PORPHYRY)
                .add(ModBlocks.GRANOPHYRE)
                .add(ModBlocks.RHOMB_PORPHYRY)
                .add(ModBlocks.DIORITE)
                .add(ModBlocks.PINK_GRANODIORITE)
                .add(ModBlocks.WHITE_GRANODIORITE)
                .add(ModBlocks.OBSIDIAN)
                .add(ModBlocks.SNOWFLAKE_OBSIDIAN)
                .add(ModBlocks.PITCHSTONE)
                .add(ModBlocks.PORPHYRITIC_PITCHSTONE)
                .add(ModBlocks.LAMPROPHYRE)
                .add(ModBlocks.ANDESITE)
                .add(ModBlocks.PORPHYRITIC_ANDESITE)
                .add(ModBlocks.TRACHYTE)
                .add(ModBlocks.PORPHYRITIC_TRACHYTE)
                .add(ModBlocks.SPILITE)
                .add(ModBlocks.AGGLOMERATE)
                .add(ModBlocks.LITHIC_TUFF)
                .add(ModBlocks.CRYSTAL_TUFF)
                .add(ModBlocks.PUMICE)
                .add(ModBlocks.IGNIMBRITE)
                .add(ModBlocks.PAHOEHOE_LAVA)
                .add(ModBlocks.GREEN_SLATE)
                .add(ModBlocks.BLACK_SLATE)
                .add(ModBlocks.PYRITIC_SLATE)
                .add(ModBlocks.SPOTTED_SLATE)
                .add(ModBlocks.PHYLLITE)
                .add(ModBlocks.MIGMATITE)
                .add(ModBlocks.ECLOGITE)
                .add(ModBlocks.GRANULITE)
                .add(ModBlocks.AMPHIBOLITE)
                .add(ModBlocks.GREEN_MARBLE)
                .add(ModBlocks.BLUE_MARBLE)
                .add(ModBlocks.GREY_MARBLE)
                .add(ModBlocks.OLIVINE_MARBLE)
                .add(ModBlocks.METAQUARTZITE)
                .add(ModBlocks.MYLONITE)
                .add(ModBlocks.QUARTZ_CONGLOMERATE)
                .add(ModBlocks.POLYGENETIC_CONGLOMERATE)
                .add(ModBlocks.BRECCIA)
                .add(ModBlocks.LIMESTONE_BRECCIA)
                .add(ModBlocks.SANDSTONE)
                .add(ModBlocks.GLAUCONITIC_SANDSTONE)
                .add(ModBlocks.RED_SANDSTONE)

                //ore
                .add(ModBlocks.PYRITE_ORE)
                .add(ModBlocks.DEEPSLATE_PYRITE_ORE)
                .add(ModBlocks.BRASS_ORE)
                .add(ModBlocks.DEEPSLATE_BRASS_ORE)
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
                .add(ModBlocks.PYRITE_ORE)
                .add(ModBlocks.DEEPSLATE_PYRITE_ORE)
                .add(ModBlocks.BRASS_ORE)
                .add(ModBlocks.DEEPSLATE_BRASS_ORE)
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
                .add(ModBlocks.ANNABERGITE_ORE);

        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                //rock
                .add(ModBlocks.GRANITE)
                .add(ModBlocks.KIMBERLITE)
                //ore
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
                .add(ModBlocks.DEEPSLATE_NICKELINE_ORE);
    }
}
