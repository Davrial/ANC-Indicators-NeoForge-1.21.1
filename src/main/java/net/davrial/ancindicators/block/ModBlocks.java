package net.davrial.ancindicators.block;

import net.davrial.ancindicators.ANCIndicators;
import net.davrial.ancindicators.block.custom.*;
import net.davrial.ancindicators.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ANCIndicators.MOD_ID);









    //ANC Indicator Blocks start here


    //Main Basic Blocks
    public static final DeferredBlock<Block> BLANK_INDICATOR_BLOCK  = registerBlock("blank_indicator_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> DARKENED_BLANK_INDICATOR_BLOCK  = registerBlock("darkened_blank_indicator_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.STONE)));
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_TEMPLATE_BLOCK  = registerBlock("alphabetic_indicator_template_block",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_TEMPLATE_BLOCK  = registerBlock("numeric_indicator_template_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_TEMPLATE_BLOCK  = registerBlock("block_color_indicator_template_block",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_TEMPLATE_BLOCK  = registerBlock("text_color_indicator_template_block",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_TEMPLATE_BLOCK_DARKENED  = registerBlock("text_color_indicator_template_block_darkened",
            () -> new RotatableDarkenedIndicatorBlock());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_TEMPLATE_BLOCK  = registerBlock("redstone_indicator_template_block",
            () -> new RedstoneIndicatorBlock15());
    public static final DeferredBlock<Block> BLANK_REDSTONE_INDICATOR_BLOCK  = registerBlock("blank_redstone_indicator_block",
            () -> new RedstoneIndicatorBlock15());
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_TEMPLATE_BLOCK  = registerBlock("light_level_indicator_template_block",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 15)));
    public static final DeferredBlock<Block> BLANK_LIGHT_LEVEL_INDICATOR_BLOCK  = registerBlock("blank_light_level_indicator_block",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 15)));


    //Alphabetic Letter Blocks
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_A  = registerBlock("alphabetic_indicator_block_a",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_B  = registerBlock("alphabetic_indicator_block_b",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_C  = registerBlock("alphabetic_indicator_block_c",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_D  = registerBlock("alphabetic_indicator_block_d",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_E  = registerBlock("alphabetic_indicator_block_e",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_F  = registerBlock("alphabetic_indicator_block_f",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_G  = registerBlock("alphabetic_indicator_block_g",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_H  = registerBlock("alphabetic_indicator_block_h",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_I  = registerBlock("alphabetic_indicator_block_i",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_J  = registerBlock("alphabetic_indicator_block_j",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_K  = registerBlock("alphabetic_indicator_block_k",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_L  = registerBlock("alphabetic_indicator_block_l",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_M  = registerBlock("alphabetic_indicator_block_m",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_N  = registerBlock("alphabetic_indicator_block_n",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_O  = registerBlock("alphabetic_indicator_block_o",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_P  = registerBlock("alphabetic_indicator_block_p",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_Q  = registerBlock("alphabetic_indicator_block_q",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_R  = registerBlock("alphabetic_indicator_block_r",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_S  = registerBlock("alphabetic_indicator_block_s",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_T  = registerBlock("alphabetic_indicator_block_t",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_U  = registerBlock("alphabetic_indicator_block_u",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_V  = registerBlock("alphabetic_indicator_block_v",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_W  = registerBlock("alphabetic_indicator_block_w",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_X  = registerBlock("alphabetic_indicator_block_x",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_Y  = registerBlock("alphabetic_indicator_block_y",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> ALPHABETIC_INDICATOR_BLOCK_Z  = registerBlock("alphabetic_indicator_block_z",
            () -> new RotatableIndicatorBlock());

    //Numeric Blocks
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_0  = registerBlock("numeric_indicator_block_0",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_1  = registerBlock("numeric_indicator_block_1",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_2  = registerBlock("numeric_indicator_block_2",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_3  = registerBlock("numeric_indicator_block_3",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_4  = registerBlock("numeric_indicator_block_4",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_5  = registerBlock("numeric_indicator_block_5",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_6  = registerBlock("numeric_indicator_block_6",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_7  = registerBlock("numeric_indicator_block_7",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_8  = registerBlock("numeric_indicator_block_8",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_9  = registerBlock("numeric_indicator_block_9",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_10  = registerBlock("numeric_indicator_block_10",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_11  = registerBlock("numeric_indicator_block_11",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_12  = registerBlock("numeric_indicator_block_12",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_13  = registerBlock("numeric_indicator_block_13",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_14  = registerBlock("numeric_indicator_block_14",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_15  = registerBlock("numeric_indicator_block_15",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_16  = registerBlock("numeric_indicator_block_16",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_32  = registerBlock("numeric_indicator_block_32",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_64  = registerBlock("numeric_indicator_block_64",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_1000  = registerBlock("numeric_indicator_block_1000",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_EVEN  = registerBlock("numeric_indicator_block_even",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_ODD  = registerBlock("numeric_indicator_block_odd",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_INFINITY  = registerBlock("numeric_indicator_block_infinity",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_ADD  = registerBlock("numeric_indicator_block_add",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_SUBTRACT  = registerBlock("numeric_indicator_block_subtract",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_MULTIPLY  = registerBlock("numeric_indicator_block_multiply",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_DIVIDE  = registerBlock("numeric_indicator_block_divide",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> NUMERIC_INDICATOR_BLOCK_EQUALS  = registerBlock("numeric_indicator_block_equals",
            () -> new RotatableIndicatorBlock());


    //Block Color Blocks

    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_WHITE  = registerBlock("block_color_indicator_block_white",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.WHITE)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_LIGHT_GRAY  = registerBlock("block_color_indicator_block_light_gray",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.LIGHT_GRAY)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_GRAY  = registerBlock("block_color_indicator_block_gray",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.GRAY)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_BLACK  = registerBlock("block_color_indicator_block_black",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.BLACK)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_BROWN  = registerBlock("block_color_indicator_block_brown",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.BROWN)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_RED  = registerBlock("block_color_indicator_block_red",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.RED)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_ORANGE  = registerBlock("block_color_indicator_block_orange",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.ORANGE)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_YELLOW  = registerBlock("block_color_indicator_block_yellow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.YELLOW)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_LIME  = registerBlock("block_color_indicator_block_lime",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.LIME)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_GREEN  = registerBlock("block_color_indicator_block_green",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.GREEN)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_CYAN  = registerBlock("block_color_indicator_block_cyan",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.CYAN)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_LIGHT_BLUE  = registerBlock("block_color_indicator_block_light_blue",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.LIGHT_BLUE)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_BLUE  = registerBlock("block_color_indicator_block_blue",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.BLUE)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_PURPLE  = registerBlock("block_color_indicator_block_purple",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.PURPLE)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_MAGENTA  = registerBlock("block_color_indicator_block_magenta",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.MAGENTA)));
    public static final DeferredBlock<Block> BLOCK_COLOR_INDICATOR_BLOCK_PINK  = registerBlock("block_color_indicator_block_pink",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(DyeColor.PINK)));


    //Text Color Blocks
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_BLACK  = registerBlock("text_color_indicator_block_black",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_DARK_BLUE  = registerBlock("text_color_indicator_block_dark_blue",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_BLUE)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_DARK_GREEN  = registerBlock("text_color_indicator_block_dark_green",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_GREEN)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_DARK_AQUA  = registerBlock("text_color_indicator_block_dark_aqua",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_CYAN)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_DARK_RED  = registerBlock("text_color_indicator_block_dark_red",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_RED)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_DARK_PURPLE  = registerBlock("text_color_indicator_block_dark_purple",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_PURPLE)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_GOLD  = registerBlock("text_color_indicator_block_gold",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.TERRACOTTA_YELLOW)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_GRAY  = registerBlock("text_color_indicator_block_gray",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_LIGHT_GRAY)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_DARK_GRAY  = registerBlock("text_color_indicator_block_dark_gray",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_GRAY)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_BLUE  = registerBlock("text_color_indicator_block_blue",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_BLUE)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_GREEN  = registerBlock("text_color_indicator_block_green",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_LIGHT_GREEN)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_AQUA  = registerBlock("text_color_indicator_block_aqua",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_LIGHT_BLUE)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_RED  = registerBlock("text_color_indicator_block_red",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.CRIMSON_NYLIUM)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_LIGHT_PURPLE  = registerBlock("text_color_indicator_block_light_purple",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_MAGENTA)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_YELLOW  = registerBlock("text_color_indicator_block_yellow",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_YELLOW)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_WHITE  = registerBlock("text_color_indicator_block_white",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.SNOW)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MINECOIN_GOLD  = registerBlock("text_color_indicator_block_minecoin_gold",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.GOLD)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_QUARTZ  = registerBlock("text_color_indicator_block_material_quartz",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_IRON  = registerBlock("text_color_indicator_block_material_iron",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.METAL)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_NETHERITE  = registerBlock("text_color_indicator_block_material_netherite",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_BLACK)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_REDSTONE  = registerBlock("text_color_indicator_block_material_redstone",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.FIRE)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_COPPER  = registerBlock("text_color_indicator_block_material_copper",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_ORANGE)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_GOLD  = registerBlock("text_color_indicator_block_material_gold",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.GOLD)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_EMERALD  = registerBlock("text_color_indicator_block_material_emerald",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.EMERALD)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_DIAMOND  = registerBlock("text_color_indicator_block_material_diamond",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.DIAMOND)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_LAPIS  = registerBlock("text_color_indicator_block_material_lapis",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.LAPIS)));
    public static final DeferredBlock<Block> TEXT_COLOR_INDICATOR_BLOCK_MATERIAL_AMETHYST  = registerBlock("text_color_indicator_block_material_amethyst",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.COLOR_PURPLE)));

    //Redstone Signal Blocks
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_0  = registerBlock("redstone_indicator_block_0",
            () -> new RedstoneIndicatorBlock0());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_1  = registerBlock("redstone_indicator_block_1",
            () -> new RedstoneIndicatorBlock1());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_2  = registerBlock("redstone_indicator_block_2",
            () -> new RedstoneIndicatorBlock2());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_3  = registerBlock("redstone_indicator_block_3",
            () -> new RedstoneIndicatorBlock3());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_4  = registerBlock("redstone_indicator_block_4",
            () -> new RedstoneIndicatorBlock4());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_5  = registerBlock("redstone_indicator_block_5",
            () -> new RedstoneIndicatorBlock5());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_6  = registerBlock("redstone_indicator_block_6",
            () -> new RedstoneIndicatorBlock6());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_7  = registerBlock("redstone_indicator_block_7",
            () -> new RedstoneIndicatorBlock7());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_8  = registerBlock("redstone_indicator_block_8",
            () -> new RedstoneIndicatorBlock8());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_9  = registerBlock("redstone_indicator_block_9",
            () -> new RedstoneIndicatorBlock9());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_10  = registerBlock("redstone_indicator_block_10",
            () -> new RedstoneIndicatorBlock10());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_11  = registerBlock("redstone_indicator_block_11",
            () -> new RedstoneIndicatorBlock11());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_12  = registerBlock("redstone_indicator_block_12",
            () -> new RedstoneIndicatorBlock12());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_13  = registerBlock("redstone_indicator_block_13",
            () -> new RedstoneIndicatorBlock13());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_14  = registerBlock("redstone_indicator_block_14",
            () -> new RedstoneIndicatorBlock14());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_15  = registerBlock("redstone_indicator_block_15",
            () -> new RedstoneIndicatorBlock15());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_LEVER_ON_BLANK  = registerBlock("redstone_indicator_block_lever_on_blank",
            () -> new RedstoneIndicatorBlock15());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_LEVER_OFF_BLANK  = registerBlock("redstone_indicator_block_lever_off_blank",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_LEVER_ON_REDSTONE  = registerBlock("redstone_indicator_block_lever_on_redstone",
            () -> new RedstoneIndicatorBlock15());
    public static final DeferredBlock<Block> REDSTONE_INDICATOR_BLOCK_LEVER_OFF_DARKENED  = registerBlock("redstone_indicator_block_lever_off_darkened",
            () -> new RotatableDarkenedIndicatorBlock());


    //Light Level Blocks
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_0  = registerBlock("light_level_indicator_block_0",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 0)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_1  = registerBlock("light_level_indicator_block_1",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 1)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_2  = registerBlock("light_level_indicator_block_2",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 2)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_3  = registerBlock("light_level_indicator_block_3",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 3)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_4  = registerBlock("light_level_indicator_block_4",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 4)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_5  = registerBlock("light_level_indicator_block_5",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 5)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_6  = registerBlock("light_level_indicator_block_6",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 6)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_7  = registerBlock("light_level_indicator_block_7",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 7)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_8  = registerBlock("light_level_indicator_block_8",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 8)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_9  = registerBlock("light_level_indicator_block_9",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 9)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_10  = registerBlock("light_level_indicator_block_10",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 10)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_11  = registerBlock("light_level_indicator_block_11",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 11)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_12  = registerBlock("light_level_indicator_block_12",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 12)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_13  = registerBlock("light_level_indicator_block_13",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 13)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_14  = registerBlock("light_level_indicator_block_14",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 14)));
    public static final DeferredBlock<Block> LIGHT_LEVEL_INDICATOR_BLOCK_15  = registerBlock("light_level_indicator_block_15",
            () -> new RotatableLightIndicatorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.GLASS).mapColor(MapColor.SAND).hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true).lightLevel(s -> 15)));

    //Directional Blocks
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_UP  = registerBlock("directional_indicator_block_up",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_DOWN  = registerBlock("directional_indicator_block_down",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_LEFT  = registerBlock("directional_indicator_block_left",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_RIGHT  = registerBlock("directional_indicator_block_right",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_CLOCKWISE  = registerBlock("directional_indicator_block_clockwise",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_CCW  = registerBlock("directional_indicator_block_ccw",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_IN  = registerBlock("directional_indicator_block_in",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_OUT  = registerBlock("directional_indicator_block_out",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    //public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_DIAGONAL_UL  = registerBlock("directional_indicator_block_diagonal_ul",
    //        () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    //public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_DIAGONAL_UR  = registerBlock("directional_indicator_block_diagonal_ur",
    //        () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    //public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_DIAGONAL_DL  = registerBlock("directional_indicator_block_diagonal_dl",
    //        () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    //public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_DIAGONAL_DR  = registerBlock("directional_indicator_block_diagonal_dr",
    //        () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_AWAY  = registerBlock("directional_indicator_block_away",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> DIRECTIONAL_INDICATOR_BLOCK_TOWARDS  = registerBlock("directional_indicator_block_towards",
            () -> new RotatableIndicatorBlock());

    //Time Blocks
    public static final DeferredBlock<Block> TIME_INDICATOR_BLOCK_DAWN  = registerBlock("time_indicator_block_dawn",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> TIME_INDICATOR_BLOCK_NOON  = registerBlock("time_indicator_block_noon",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> TIME_INDICATOR_BLOCK_DUSK  = registerBlock("time_indicator_block_dusk",
            () -> new RotatableIndicatorBlock());
    public static final DeferredBlock<Block> TIME_INDICATOR_BLOCK_MIDNIGHT  = registerBlock("time_indicator_block_midnight",
            () -> new RotatableIndicatorBlock());


    //Decorative Blocks
    //Blank Decorative
    public static final DeferredBlock<SlabBlock> INDICATOR_SLAB  = registerBlock("indicator_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<StairBlock> INDICATOR_STAIRS = registerBlock("indicator_stairs",
            () -> new StairBlock(ModBlocks.BLANK_INDICATOR_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<DoorBlock> INDICATOR_DOOR = registerBlock("indicator_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).noOcclusion().mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<PressurePlateBlock> INDICATOR_PRESSURE_PLATE = registerBlock("indicator_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.STONE,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<TrapDoorBlock> INDICATOR_TRAPDOOR = registerBlock("indicator_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).noOcclusion().mapColor(MapColor.QUARTZ)));

    //Darkened Decorative
    public static final DeferredBlock<SlabBlock> DARKENED_INDICATOR_SLAB  = registerBlock("darkened_indicator_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.STONE)));
    public static final DeferredBlock<StairBlock> DARKENED_INDICATOR_STAIRS = registerBlock("darkened_indicator_stairs",
            () -> new StairBlock(ModBlocks.DARKENED_BLANK_INDICATOR_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.STONE)));
    public static final DeferredBlock<DoorBlock> DARKENED_INDICATOR_DOOR = registerBlock("darkened_indicator_door",
            () -> new DoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).noOcclusion().mapColor(MapColor.STONE)));
    public static final DeferredBlock<PressurePlateBlock> DARKENED_INDICATOR_PRESSURE_PLATE = registerBlock("darkened_indicator_pressure_plate",
            () -> new PressurePlateBlock(BlockSetType.STONE,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.STONE)));
    public static final DeferredBlock<TrapDoorBlock> DARKENED_INDICATOR_TRAPDOOR = registerBlock("darkened_indicator_trapdoor",
            () -> new TrapDoorBlock(BlockSetType.STONE, BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).noOcclusion().mapColor(MapColor.STONE)));

    //Directional Decorative
    public static final DeferredBlock<Block> INDICATED_DIRECTION_DECORATIVE_BLOCK  = registerBlock("indicated_direction_decorative_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));
    public static final DeferredBlock<Block> OPPOSITE_DIRECTION_DECORATIVE_BLOCK  = registerBlock("opposite_direction_decorative_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_MUD).sound(SoundType.BONE_BLOCK).mapColor(MapColor.QUARTZ)));











    //BLOCK FUNCTIONALITY DEFINITIONS BELOW HERE, DONT TOUCH





    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
