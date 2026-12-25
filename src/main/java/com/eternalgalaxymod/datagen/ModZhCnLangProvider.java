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

public class ModZhCnLangProvider extends FabricLanguageProvider {
    public ModZhCnLangProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "zh_cn");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.COPPER_POWDER, "铜粉");
        translationBuilder.add(ModItems.PYRITE, "黄铁矿石");

        //sediment
        translationBuilder.add(ModBlocks.BOULDER_CLAY,"冰碛泥砾");
        translationBuilder.add(ModBlocks.LOESS,"黄土");

        //rock
        translationBuilder.add(ModBlocks.SHALE,"页岩");
        translationBuilder.add(ModBlocks.BLACK_SHALE,"黑色页岩");
        translationBuilder.add(ModBlocks.BITUMINOUS_SHALE,"沥青质页岩");
        translationBuilder.add(ModBlocks.GRANITE,"花岗岩");
        translationBuilder.add(ModBlocks.PINK_GRANITE,"粉色花岗岩");
        translationBuilder.add(ModBlocks.WHITE_GRANITE,"白色花岗岩");
        translationBuilder.add(ModBlocks.PORPHYRITIC_GRANITE,"斑状花岗岩");
        translationBuilder.add(ModBlocks.GRAPHIC_GRANITE,"文象花岗岩");
        translationBuilder.add(ModBlocks.HORNBLENDE_GRANITE,"角闪花岗岩");
        translationBuilder.add(ModBlocks.WHITE_MICROGRANITE,"白色微花岗岩");
        translationBuilder.add(ModBlocks.PINK_MICROGRANITE,"粉色微花岗岩");
        translationBuilder.add(ModBlocks.PORPHYRITIC_MICROGRANITE,"斑状微花岗岩");
        translationBuilder.add(ModBlocks.LIMESTONE,"石灰岩");
        translationBuilder.add(ModBlocks.KIMBERLITE,"金伯利岩");
        translationBuilder.add(ModBlocks.CARBONATITE,"碳酸岩");
        translationBuilder.add(ModBlocks.SCHIST,"片岩");
        translationBuilder.add(ModBlocks.GARNET_SCHIST,"石榴子石片岩");
        translationBuilder.add(ModBlocks.FOLDED_SCHIST,"褶皱片岩");
        translationBuilder.add(ModBlocks.MUSCOVITE_SCHIST,"白云母片岩");
        translationBuilder.add(ModBlocks.BIOTITE_SCHIST,"黑云母片岩");
        translationBuilder.add(ModBlocks.KYANITE_SCHIST,"蓝晶石片岩");
        translationBuilder.add(ModBlocks.GABBRO,"辉长岩");
        translationBuilder.add(ModBlocks.LAYERED_GABBRO,"层状辉长岩");
        translationBuilder.add(ModBlocks.OLIVINE_GABBRO,"橄榄辉长岩");
        translationBuilder.add(ModBlocks.LEUCOGABBRO,"淡色辉长岩");
        translationBuilder.add(ModBlocks.BOJITE,"角闪辉长岩");
        translationBuilder.add(ModBlocks.PEGMATITE,"伟晶岩");
        translationBuilder.add(ModBlocks.FELDSPAR_PEGMATITE,"长石伟晶岩");
        translationBuilder.add(ModBlocks.MICA_PEGMATITE,"云母伟晶岩");
        translationBuilder.add(ModBlocks.TOURMALINE_PEGMATITE,"电气石伟晶岩");
        translationBuilder.add(ModBlocks.DOLOSTONE,"白云岩");
        translationBuilder.add(ModBlocks.HORNFELS,"角岩");
        translationBuilder.add(ModBlocks.CORDIERITE_HORNFELS,"堇青石角岩");
        translationBuilder.add(ModBlocks.PYROXENE_HORNFELS,"辉石角岩");
        translationBuilder.add(ModBlocks.GARNET_HORNFELS,"石榴子石角岩");
        translationBuilder.add(ModBlocks.CHIASTOLITE_HORNFELS,"空晶石角岩");
        translationBuilder.add(ModBlocks.HALLEFLINTA,"长英角岩");
        translationBuilder.add(ModBlocks.SERPENTINITE,"蛇纹岩");
        translationBuilder.add(ModBlocks.BASALT,"玄武岩");
        translationBuilder.add(ModBlocks.PORPHYRITIC_BASALT,"斑状玄武岩");
        translationBuilder.add(ModBlocks.VESICULAR_BASALT,"气孔状玄武岩");
        translationBuilder.add(ModBlocks.GNEISS,"片麻岩");
        translationBuilder.add(ModBlocks.FOLDED_GNEISS,"褶皱片麻岩");
        translationBuilder.add(ModBlocks.AUGEN_GNEISS,"眼球状片麻岩");
        translationBuilder.add(ModBlocks.GRANULAR_GNEISS,"粒状片麻岩");
        translationBuilder.add(ModBlocks.NORITE,"苏长岩");
        translationBuilder.add(ModBlocks.SKARN,"矽卡岩");
        translationBuilder.add(ModBlocks.EVAPORITE,"蒸发岩");
        translationBuilder.add(ModBlocks.SYENITE,"正长岩");
        translationBuilder.add(ModBlocks.NEPHELINE_SYENITE,"霞石正长岩");
        translationBuilder.add(ModBlocks.LARVIKITE,"歪碱正长岩");
        translationBuilder.add(ModBlocks.ANORTHOSITE,"斜长岩");
        translationBuilder.add(ModBlocks.DOLERITE,"粗玄岩");
        translationBuilder.add(ModBlocks.TROCTOLITE,"橄长岩");
        translationBuilder.add(ModBlocks.GARNET_PERIDOTITE,"石榴子石橄榄岩");
        translationBuilder.add(ModBlocks.DUNITE,"纯橄榄岩");
        translationBuilder.add(ModBlocks.PYROXENITE,"辉石岩");
        translationBuilder.add(ModBlocks.RHYOLITE,"流纹岩");
        translationBuilder.add(ModBlocks.BANDED_RHYOLITE,"带状流纹岩");
        translationBuilder.add(ModBlocks.DACITE,"英安岩");
        translationBuilder.add(ModBlocks.ADAMELLITE,"石英二长岩");
        translationBuilder.add(ModBlocks.XENOLITH,"捕虏岩");
        translationBuilder.add(ModBlocks.QUARTZ_PORPHYRY,"石英斑岩");
        translationBuilder.add(ModBlocks.GRANOPHYRE,"花斑岩");
        translationBuilder.add(ModBlocks.RHOMB_PORPHYRY,"菱斑岩");
        translationBuilder.add(ModBlocks.DIORITE,"闪长岩");
        translationBuilder.add(ModBlocks.PINK_GRANODIORITE,"粉色花岗闪长岩");
        translationBuilder.add(ModBlocks.WHITE_GRANODIORITE,"白色花岗闪长岩");
        translationBuilder.add(ModBlocks.OBSIDIAN,"黑曜岩");
        translationBuilder.add(ModBlocks.SNOWFLAKE_OBSIDIAN,"雪花黑曜岩");
        translationBuilder.add(ModBlocks.PITCHSTONE,"松脂岩");
        translationBuilder.add(ModBlocks.PORPHYRITIC_PITCHSTONE,"斑状松脂岩");
        translationBuilder.add(ModBlocks.LAMPROPHYRE,"煌斑岩");
        translationBuilder.add(ModBlocks.ANDESITE,"安山岩");
        translationBuilder.add(ModBlocks.PORPHYRITIC_ANDESITE,"斑状安山岩");
        translationBuilder.add(ModBlocks.TRACHYTE,"粗面岩");
        translationBuilder.add(ModBlocks.PORPHYRITIC_TRACHYTE,"斑状粗面岩");
        translationBuilder.add(ModBlocks.SPILITE,"细碧岩");
        translationBuilder.add(ModBlocks.AGGLOMERATE,"集块岩");
        translationBuilder.add(ModBlocks.LITHIC_TUFF,"岩屑凝灰岩");
        translationBuilder.add(ModBlocks.CRYSTAL_TUFF,"晶屑凝灰岩");
        translationBuilder.add(ModBlocks.PUMICE,"浮石");
        translationBuilder.add(ModBlocks.IGNIMBRITE,"熔结凝灰岩");
        translationBuilder.add(ModBlocks.PAHOEHOE_LAVA,"绳状熔岩");
        translationBuilder.add(ModBlocks.GREEN_SLATE,"绿色板岩");
        translationBuilder.add(ModBlocks.BLACK_SLATE,"黑色板岩");
        translationBuilder.add(ModBlocks.PYRITIC_SLATE,"黄铁矿板岩");
        translationBuilder.add(ModBlocks.SPOTTED_SLATE,"斑点板岩");
        translationBuilder.add(ModBlocks.PHYLLITE,"千枚岩");
        translationBuilder.add(ModBlocks.MIGMATITE,"混合岩");
        translationBuilder.add(ModBlocks.ECLOGITE,"榴辉岩");
        translationBuilder.add(ModBlocks.GRANULITE,"麻粒岩");
        translationBuilder.add(ModBlocks.AMPHIBOLITE,"角闪岩");
        translationBuilder.add(ModBlocks.GREEN_MARBLE,"绿色大理岩");
        translationBuilder.add(ModBlocks.BLUE_MARBLE,"蓝色大理岩");
        translationBuilder.add(ModBlocks.GREY_MARBLE,"灰色大理岩");
        translationBuilder.add(ModBlocks.OLIVINE_MARBLE,"橄榄石大理岩");
        translationBuilder.add(ModBlocks.METAQUARTZITE,"变质石英岩");
        translationBuilder.add(ModBlocks.PINK_ORTHOQUARTZITE,"粉红正石英岩");
        translationBuilder.add(ModBlocks.GREY_ORTHOQUARTZITE,"灰色正石英岩");
        translationBuilder.add(ModBlocks.MYLONITE,"糜棱岩");
        translationBuilder.add(ModBlocks.QUARTZ_CONGLOMERATE,"石英砾岩");
        translationBuilder.add(ModBlocks.POLYGENETIC_CONGLOMERATE,"复成砾岩");
        translationBuilder.add(ModBlocks.BRECCIA,"角砾岩");
        translationBuilder.add(ModBlocks.LIMESTONE_BRECCIA,"石灰角砾岩");
        translationBuilder.add(ModBlocks.SANDSTONE,"砂岩");
        translationBuilder.add(ModBlocks.GLAUCONITIC_SANDSTONE,"绿砂岩");
        translationBuilder.add(ModBlocks.RED_SANDSTONE,"红砂岩");
        translationBuilder.add(ModBlocks.MILLET_SEED_SANDSTONE,"粟粒状砂岩");
        translationBuilder.add(ModBlocks.MICACEOUS_SANDSTONE,"云母砂岩");
        translationBuilder.add(ModBlocks.LIMONITIC_SANDSTONE,"褐铁矿砂岩");
        translationBuilder.add(ModBlocks.GREYWACKE,"杂砂岩");
        translationBuilder.add(ModBlocks.ARKOSE,"长石砂岩");
        translationBuilder.add(ModBlocks.QUARTZ_GRITSTONE,"石英粗砂岩");
        translationBuilder.add(ModBlocks.FELDSPATHIC_GRITSTONE,"长石粗砂岩");
        translationBuilder.add(ModBlocks.SILTSTONE,"粉砂岩");
        translationBuilder.add(ModBlocks.MUDSTONE,"泥岩");
        translationBuilder.add(ModBlocks.CALCAREOUS_MUDSTONE,"钙质泥岩");
        translationBuilder.add(ModBlocks.RED_MARL,"红色泥质岩");
        translationBuilder.add(ModBlocks.GREEN_MARL,"绿色泥质岩");

        //ore
        translationBuilder.add(ModBlocks.BRASS_ORE, "黄铜矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_BRASS_ORE, "深层黄铜矿");
        translationBuilder.add(ModBlocks.CHALCOCITE_ORE, "辉铜矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_CHALCOCITE_ORE, "深层辉铜矿");
        translationBuilder.add(ModBlocks.BORNITE_ORE, "斑铜矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_BORNITE_ORE, "深层斑铜矿");
        translationBuilder.add(ModBlocks.MALACHITE_ORE, "孔雀石");
        translationBuilder.add(ModBlocks.DEEPSLATE_MALACHITE_ORE, "深层孔雀石");
        translationBuilder.add(ModBlocks.CHESSYLITE_ORE, "蓝铜矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_CHESSYLITE_ORE, "深层蓝铜矿");
        translationBuilder.add(ModBlocks.CUPRITE_ORE, "赤铜矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_CUPRITE_ORE, "深层赤铜矿");
        translationBuilder.add(ModBlocks.PYRITE_ORE, "黄铁矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_PYRITE_ORE, "深层黄铁矿");
        translationBuilder.add(ModBlocks.MAGNETITE_ORE, "磁铁矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_MAGNETITE_ORE, "深层磁铁矿");
        translationBuilder.add(ModBlocks.ILMENITE_ORE, "钛铁矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_ILMENITE_ORE, "深层钛铁矿");
        translationBuilder.add(ModBlocks.LIMONITE_ORE, "褐铁矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_LIMONITE_ORE, "深层褐铁矿");
        translationBuilder.add(ModBlocks.HEMATITE_ORE, "赤铁矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_HEMATITE_ORE, "深层赤铁矿");
        translationBuilder.add(ModBlocks.SIDERITE_ORE, "菱铁矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_SIDERITE_ORE, "深层菱铁矿");
        translationBuilder.add(ModBlocks.GALENA_ORE, "方铅矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_GALENA_ORE, "深层方铅矿");
        translationBuilder.add(ModBlocks.SPHALERITE_ORE, "闪锌矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_SPHALERITE_ORE, "深层闪锌矿");
        translationBuilder.add(ModBlocks.SMITHSONITE_ORE, "菱锌矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_SMITHSONITE_ORE, "深层菱锌矿");
        translationBuilder.add(ModBlocks.ZINCITE_ORE, "红锌矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_ZINCITE_ORE, "深层红锌矿");
        translationBuilder.add(ModBlocks.CASSITERITE_ORE, "锡石");
        translationBuilder.add(ModBlocks.DEEPSLATE_CASSITERITE_ORE, "深层锡石");
        translationBuilder.add(ModBlocks.STANNITE_ORE, "黄锡矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_STANNITE_ORE, "深层黄锡矿");
        translationBuilder.add(ModBlocks.NICKELINE_ORE, "红镍矿");
        translationBuilder.add(ModBlocks.DEEPSLATE_NICKELINE_ORE, "深层红镍矿");
        translationBuilder.add(ModBlocks.ANNABERGITE_ORE,"镍华");

        translationBuilder.add("itemGroup.eternal_galaxy_natural_items_group","星河长存自然物品");
        translationBuilder.add("itemGroup.eternal_galaxy_natural_blocks_group","星河长存自然方块");
    }
}
