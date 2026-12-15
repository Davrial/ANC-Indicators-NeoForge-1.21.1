package net.davrial.ancindicators.procedures;

import net.davrial.ancindicators.block.ModBlocks;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.BlockTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.davrial.ancindicators.configuration.AdditionalColorsConfigConfiguration;
import net.davrial.ancindicators.ANCIndicators;

public class AutomaticUniversalRecoloringProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
        if (entity == null)
            return;
        BlockState NewBlock = Blocks.AIR.defaultBlockState();
        boolean OriginalColorPrefixBool = false;
        boolean OriginalColorMidfixBool = false;
        boolean OriginalColorAffixBool = false;
        String GetText = "";
        String OriginalBlockName = "";
        String OriginalBlockColorString = "";
        String NewBlockWithNewColorString = "";
        String GetItemName = "";
        String GetItemColor = "";
        String OriginalColorPrefixString = "";
        String OriginalColorMidfixString = "";
        String OriginalColorAffixString = "";
        String AdditionalColorsAffixes = "";
        String ColorMidfixWorkerString = "";
        String ColorAffixWorkerString = "";
        String ColorPrefixWorkerString = "";
        String AdditionalColorsConfigTextString = "";
        String BlockNameMinusSource = "";
        String AdditionalColorsPrefixes = "";
        String AdditionalColorsMidfixes = "";
        String ItemColorAffixWorker = "";
        if ((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(ResourceLocation.parse("ancindicators:non_paintables"))) == false) {
            OriginalBlockName = BuiltInRegistries.BLOCK.getKey((world.getBlockState(BlockPos.containing(x, y, z))).getBlock()).toString();
            ANCIndicators.LOGGER.info(("Original block name: " + OriginalBlockName));
            GetItemName = BuiltInRegistries.ITEM.getKey(itemstack.getItem()).toString();
            ANCIndicators.LOGGER.debug(("Item name: " + GetItemName));
            AdditionalColorsConfigTextString = AdditionalColorsConfigConfiguration.ADDITIONALMODDEDCOLORSVARIABLE.get();
            ANCIndicators.LOGGER.info(("Additional Colors from Config, including examples: " + AdditionalColorsConfigTextString));
            if ((AdditionalColorsConfigTextString).equals("examplecolor1|examplecolor2|examplecolor3")) {
                AdditionalColorsConfigTextString = "";
            }
            ANCIndicators.LOGGER.info(("Additional Colors from Config, without examples: " + AdditionalColorsConfigTextString));
            if ((AdditionalColorsConfigTextString).isEmpty() == false) {
                AdditionalColorsPrefixes = AdditionalColorsConfigTextString.replaceAll("|", "_|:");
                AdditionalColorsPrefixes = ":" + AdditionalColorsPrefixes;
                AdditionalColorsPrefixes = AdditionalColorsPrefixes + "_";
            }
            if ((AdditionalColorsConfigTextString).isEmpty() == false) {
                AdditionalColorsMidfixes = AdditionalColorsConfigTextString.replaceAll("|", "_|_");
                AdditionalColorsMidfixes = "_" + AdditionalColorsMidfixes;
                AdditionalColorsMidfixes = AdditionalColorsMidfixes + "_";
            }
            if ((AdditionalColorsConfigTextString).isEmpty() == false) {
                AdditionalColorsAffixes = AdditionalColorsConfigTextString.replaceAll("|", "|_");
                AdditionalColorsAffixes = "_" + AdditionalColorsAffixes;
            }
            if (!GetItemName.replaceAll(":white_|:light_gray_|:gray_|:black_|:brown_|:red_|:orange_|:yellow_|:lime_|:green_|:cyan_|:light_blue_|:blue_|:purple_|:magenta_|:pink_|:dark_blue_|:dark_green_|:dark_aqua_|:dark_red_|:dark_purple_|:golden_color_|:dark_gray_|:aqua_|:light_purple_", "∅").equals(GetItemName)
                    || (AdditionalColorsConfigTextString).isEmpty() == false && !GetItemName.replaceAll(AdditionalColorsPrefixes, "∅").equals(GetItemName)) {
                GetItemColor = GetItemName.substring((int) (GetItemName.indexOf(":", 0) + 1), GetItemName.indexOf("_", GetItemName.indexOf(":", 0)));
            }
            if (!GetItemName.replaceAll("_white|_light_gray|_gray|_black|_brown|_red|_orange|_yellow|_lime|_green|_cyan|_light_blue|_blue|_purple|_magenta|_pink|_dark_blue|_dark_green|_dark_aqua|_dark_red|_dark_purple|_golden_color|_dark_gray|_aqua|_light_purple", "∅").equals(GetItemName) == true
                    && !GetItemName.replaceAll("_white_|_light_gray_|_gray_|_black_|_brown_|_red_|_orange_|_yellow_|_lime_|_green_|_cyan_|_light_blue_|_blue_|_purple_|_magenta_|_pink_|_dark_blue_|_dark_green_|_dark_aqua_|_dark_red_|_dark_purple_|_golden_color_|_dark_gray_|_aqua_|_light_purple_", "∅").equals(GetItemName) == false
                    || (AdditionalColorsConfigTextString).isEmpty() == false && !GetItemName.replaceAll(AdditionalColorsAffixes, "∅").equals(GetItemName) == true
                    && !GetItemName.replaceAll(AdditionalColorsMidfixes, "∅").equals(GetItemName) == false) {
                ANCIndicators.LOGGER.debug("Item Affix Detected 1");
                ItemColorAffixWorker = GetItemName.substring((int) (GetItemName.indexOf(":", 0) + 1));
                while (ItemColorAffixWorker.matches("white|light_gray|gray|black|brown|red|orange|yellow|lime|green|cyan|light_blue|blue|purple|magenta|pink|dark_blue|dark_green|dark_aqua|dark_red|dark_purple|golden_color|dark_gray|aqua|light_purple") == false
                        || (AdditionalColorsConfigTextString).isEmpty() == false && ItemColorAffixWorker.matches(AdditionalColorsConfigTextString) == false) {
                    ANCIndicators.LOGGER.debug("Item Affix Working...");
                    ItemColorAffixWorker = ItemColorAffixWorker.substring(1, (ItemColorAffixWorker).length());
                    ANCIndicators.LOGGER.info(("Item Color Affix Worker: " + ItemColorAffixWorker));
                }
                ANCIndicators.LOGGER.debug("Item Affix Detected 2");
                GetItemColor = ItemColorAffixWorker;
                ANCIndicators.LOGGER.info(("Final detected item affix color: " + GetItemColor));
            }
            ANCIndicators.LOGGER.debug(("Item color: " + GetItemColor));
            BlockNameMinusSource = OriginalBlockName.substring((int) (OriginalBlockName.indexOf(":") + 1));
            ANCIndicators.LOGGER.debug(("Block name without the mod/source: " + BlockNameMinusSource));
            if (!OriginalBlockName.replaceAll(":white_|:light_gray_|:gray_|:black_|:brown_|:red_|:orange_|:yellow_|:lime_|:green_|:cyan_|:light_blue_|:blue_|:purple_|:magenta_|:pink_|:dark_blue_|:dark_green_|:dark_aqua_|:dark_red_|:dark_purple_|:golden_color_|:dark_gray_|:aqua_|:light_purple_", "∅").equals(OriginalBlockName)
                    || (AdditionalColorsConfigTextString).isEmpty() == false && !OriginalBlockName.replaceAll(AdditionalColorsPrefixes, "∅").equals(OriginalBlockName)) {
                ANCIndicators.LOGGER.debug("Prefix Detected 1");
                ANCIndicators.LOGGER.debug("Prefix Detected 2");
                OriginalColorPrefixBool = true;
                OriginalColorPrefixString = BlockNameMinusSource.substring(0, (int) BlockNameMinusSource.indexOf("_"));
                ANCIndicators.LOGGER.info(("Original block prefix color: " + OriginalColorPrefixString));
                ColorPrefixWorkerString = BlockNameMinusSource.replaceAll((AdditionalColorsConfigTextString).isEmpty() == false
                        ? "white|light_gray|gray|black|brown|red|orange|yellow|lime|green|cyan|light_blue|blue|purple|magenta|pink|dark_blue|dark_green|dark_aqua|dark_red|dark_purple|golden_color|dark_gray|aqua|light_purple" + "|" + AdditionalColorsPrefixes
                        : "white|light_gray|gray|black|brown|red|orange|yellow|lime|green|cyan|light_blue|blue|purple|magenta|pink|dark_blue|dark_green|dark_aqua|dark_red|dark_purple|golden_color|dark_gray|aqua|light_purple", GetItemColor);
                ANCIndicators.LOGGER.info(("Prefix Color Replacement: " + ColorPrefixWorkerString));
                NewBlockWithNewColorString = OriginalBlockName.replace(OriginalColorPrefixString, GetItemColor);
                ANCIndicators.LOGGER.info(("Color Midfix New Block Name: " + NewBlockWithNewColorString));
            } else if (!BlockNameMinusSource.replaceAll("_white_|_light_gray_|_gray_|_black_|_brown_|_red_|_orange_|_yellow_|_lime_|_green_|_cyan_|_light_blue_|_blue_|_purple_|_magenta_|_pink_|_dark_blue_|_dark_green_|_dark_aqua_|_dark_red_|_dark_purple_|_golden_color_|_dark_gray_|_aqua_|_light_purple_", "∅").equals(BlockNameMinusSource)
                    || (AdditionalColorsConfigTextString).isEmpty() == false && !BlockNameMinusSource.replaceAll(AdditionalColorsMidfixes, "∅").equals(BlockNameMinusSource)) {
                ANCIndicators.LOGGER.debug("Midfix Detected 1");
                ANCIndicators.LOGGER.debug("Midfix Detected 2");
                OriginalColorMidfixBool = true;
                if (!OriginalBlockName.replaceAll("_light_gray_|_gray_|_light_blue_|_blue_", "∅").equals(OriginalBlockName) == true) {
                    if (!OriginalBlockName.replaceAll("_light_gray_|_light_blue_", "∅").equals(OriginalBlockName) == true) {
                        ColorMidfixWorkerString = BlockNameMinusSource.replaceAll("_light_gray_|_light_blue_", "_" + GetItemColor + "_");
                    } else {
                        ColorMidfixWorkerString = BlockNameMinusSource.replaceAll("_gray_|_blue_", "_" + GetItemColor + "_");
                    }
                } else {
                    ColorMidfixWorkerString = BlockNameMinusSource.replaceAll("_white_|_light_gray_|_gray_|_black_|_brown_|_red_|_orange_|_yellow_|_lime_|_green_|_cyan_|_light_blue_|_blue_|_purple_|_magenta_|_pink_|_dark_blue_|_dark_green_|_dark_aqua_|_dark_red_|_dark_purple_|_golden_color_|_dark_gray_|_aqua_|_light_purple_", "_" + GetItemColor + "_");
                }
                ANCIndicators.LOGGER.info(("Midfix find and replaced with item color:" + ColorMidfixWorkerString));
                NewBlockWithNewColorString = OriginalBlockName.substring(0, (int) (OriginalBlockName.indexOf(":") + 1)) + "" + ColorMidfixWorkerString;
                ANCIndicators.LOGGER.info(("Color Midfix New Block Name: " + NewBlockWithNewColorString));
            } else if (!BlockNameMinusSource.replaceAll("_white|_light_gray|_gray|_black|_brown|_red|_orange|_yellow|_lime|_green|_cyan|_light_blue|_blue|_purple|_magenta|_pink|_dark_blue|_dark_green|_dark_aqua|_dark_red|_dark_purple|_golden_color|_dark_gray|_aqua|_light_purple", "∅").equals(BlockNameMinusSource) == true
                    && !BlockNameMinusSource.replaceAll("_white_|_light_gray_|_gray_|_black_|_brown_|_red_|_orange_|_yellow_|_lime_|_green_|_cyan_|_light_blue_|_blue_|_purple_|_magenta_|_pink_|_dark_blue_|_dark_green_|_dark_aqua_|_dark_red_|_dark_purple_|_golden_color_|_dark_gray_|_aqua_|_light_purple_", "∅").equals(BlockNameMinusSource) == false
                    || (AdditionalColorsConfigTextString).isEmpty() == false && !BlockNameMinusSource.replaceAll(AdditionalColorsAffixes, "∅").equals(BlockNameMinusSource) == true
                    && !BlockNameMinusSource.replaceAll(AdditionalColorsMidfixes, "∅").equals(BlockNameMinusSource) == false) {
                ANCIndicators.LOGGER.debug("Affix Detected ");
                ANCIndicators.LOGGER.debug("Affix Detected 2");
                OriginalColorAffixBool = true;
                ColorAffixWorkerString = BlockNameMinusSource.substring((int) (BlockNameMinusSource.indexOf("_", 0) + 1));
                while (ColorAffixWorkerString.matches("white|light_gray|gray|black|brown|red|orange|yellow|lime|green|cyan|light_blue|blue|purple|magenta|pink|dark_blue|dark_green|dark_aqua|dark_red|dark_purple|golden_color|dark_gray|aqua|light_purple") == false
                        || (AdditionalColorsConfigTextString).isEmpty() == false && ColorAffixWorkerString.matches(AdditionalColorsConfigTextString) == false) {
                    ANCIndicators.LOGGER.debug("Affix Working...");
                    ColorAffixWorkerString = ColorAffixWorkerString.substring(1, (ColorAffixWorkerString).length());
                    ANCIndicators.LOGGER.info(("Color Affix Worker: " + ColorAffixWorkerString));
                }
                ANCIndicators.LOGGER.debug("Affix Detected 3");
                OriginalColorAffixString = ColorAffixWorkerString;
                ANCIndicators.LOGGER.info(("Final detected original affix color: " + OriginalColorAffixString));
                NewBlockWithNewColorString = OriginalBlockName.replace(OriginalColorAffixString, GetItemColor);
                ANCIndicators.LOGGER.info(("Color Affix New Block Name: " + NewBlockWithNewColorString));
            }
            ANCIndicators.LOGGER.info(
                    (world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("facing") instanceof EnumProperty _getep67 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep67).toString() : "");
            if (((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("facing") instanceof EnumProperty _getep69 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep69).toString() : "")
                    .isEmpty() == false
                    && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep71 ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep71).toString() : "")
                    .isEmpty() == false) {
                ANCIndicators.LOGGER.info((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("facing") instanceof EnumProperty _getep73
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep73).toString()
                        : "");
                ANCIndicators.LOGGER.info((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep75
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep75).toString()
                        : "");
                NewBlock = BuiltInRegistries.BLOCK.get(ResourceLocation.parse((NewBlockWithNewColorString).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
                if ((new Object() {
                    public Direction getDirection(BlockState _bs) {
                        Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
                        if (_prop instanceof DirectionProperty _dp)
                            return _bs.getValue(_dp);
                        _prop = _bs.getBlock().getStateDefinition().getProperty("axis");
                        return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis
                                ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE)
                                : Direction.NORTH;
                    }
                }.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.EAST && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep81
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep81).toString()
                        : "").equals("foot") || (new Object() {
                    public Direction getDirection(BlockState _bs) {
                        Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
                        if (_prop instanceof DirectionProperty _dp)
                            return _bs.getValue(_dp);
                        _prop = _bs.getBlock().getStateDefinition().getProperty("axis");
                        return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis
                                ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE)
                                : Direction.NORTH;
                    }
                }.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.WEST
                        && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep86
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep86).toString()
                        : "").equals("head")) {
                    {
                        BlockPos _bp = BlockPos.containing(x + 1, y, z);
                        BlockState _bs = NewBlock;
                        BlockState _bso = world.getBlockState(_bp);
                        for (Property<?> _propertyOld : _bso.getProperties()) {
                            Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                            if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                                try {
                                    _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                                } catch (Exception e) {
                                }
                        }
                        BlockEntity _be = world.getBlockEntity(_bp);
                        CompoundTag _bnbt = null;
                        if (_be != null) {
                            _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                            _be.setRemoved();
                        }
                        world.setBlock(_bp, _bs, 3);
                        if (_bnbt != null) {
                            _be = world.getBlockEntity(_bp);
                            if (_be != null) {
                                try {
                                    _be.loadWithComponents(_bnbt, world.registryAccess());
                                } catch (Exception ignored) {
                                }
                            }
                        }
                    }
                }
                if ((new Object() {
                    public Direction getDirection(BlockState _bs) {
                        Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
                        if (_prop instanceof DirectionProperty _dp)
                            return _bs.getValue(_dp);
                        _prop = _bs.getBlock().getStateDefinition().getProperty("axis");
                        return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis
                                ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE)
                                : Direction.NORTH;
                    }
                }.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.WEST && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep92
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep92).toString()
                        : "").equals("foot") || (new Object() {
                    public Direction getDirection(BlockState _bs) {
                        Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
                        if (_prop instanceof DirectionProperty _dp)
                            return _bs.getValue(_dp);
                        _prop = _bs.getBlock().getStateDefinition().getProperty("axis");
                        return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis
                                ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE)
                                : Direction.NORTH;
                    }
                }.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.EAST
                        && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep97
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep97).toString()
                        : "").equals("head")) {
                    {
                        BlockPos _bp = BlockPos.containing(x - 1, y, z);
                        BlockState _bs = NewBlock;
                        BlockState _bso = world.getBlockState(_bp);
                        for (Property<?> _propertyOld : _bso.getProperties()) {
                            Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                            if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                                try {
                                    _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                                } catch (Exception e) {
                                }
                        }
                        BlockEntity _be = world.getBlockEntity(_bp);
                        CompoundTag _bnbt = null;
                        if (_be != null) {
                            _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                            _be.setRemoved();
                        }
                        world.setBlock(_bp, _bs, 3);
                        if (_bnbt != null) {
                            _be = world.getBlockEntity(_bp);
                            if (_be != null) {
                                try {
                                    _be.loadWithComponents(_bnbt, world.registryAccess());
                                } catch (Exception ignored) {
                                }
                            }
                        }
                    }
                }
                if ((new Object() {
                    public Direction getDirection(BlockState _bs) {
                        Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
                        if (_prop instanceof DirectionProperty _dp)
                            return _bs.getValue(_dp);
                        _prop = _bs.getBlock().getStateDefinition().getProperty("axis");
                        return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis
                                ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE)
                                : Direction.NORTH;
                    }
                }.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.SOUTH && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep103
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep103).toString()
                        : "").equals("foot") || (new Object() {
                    public Direction getDirection(BlockState _bs) {
                        Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
                        if (_prop instanceof DirectionProperty _dp)
                            return _bs.getValue(_dp);
                        _prop = _bs.getBlock().getStateDefinition().getProperty("axis");
                        return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis
                                ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE)
                                : Direction.NORTH;
                    }
                }.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.NORTH
                        && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep108
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep108).toString()
                        : "").equals("head")) {
                    {
                        BlockPos _bp = BlockPos.containing(x, y, z + 1);
                        BlockState _bs = NewBlock;
                        BlockState _bso = world.getBlockState(_bp);
                        for (Property<?> _propertyOld : _bso.getProperties()) {
                            Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                            if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                                try {
                                    _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                                } catch (Exception e) {
                                }
                        }
                        BlockEntity _be = world.getBlockEntity(_bp);
                        CompoundTag _bnbt = null;
                        if (_be != null) {
                            _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                            _be.setRemoved();
                        }
                        world.setBlock(_bp, _bs, 3);
                        if (_bnbt != null) {
                            _be = world.getBlockEntity(_bp);
                            if (_be != null) {
                                try {
                                    _be.loadWithComponents(_bnbt, world.registryAccess());
                                } catch (Exception ignored) {
                                }
                            }
                        }
                    }
                }
                if ((new Object() {
                    public Direction getDirection(BlockState _bs) {
                        Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
                        if (_prop instanceof DirectionProperty _dp)
                            return _bs.getValue(_dp);
                        _prop = _bs.getBlock().getStateDefinition().getProperty("axis");
                        return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis
                                ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE)
                                : Direction.NORTH;
                    }
                }.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.NORTH && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep114
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep114).toString()
                        : "").equals("foot") || (new Object() {
                    public Direction getDirection(BlockState _bs) {
                        Property<?> _prop = _bs.getBlock().getStateDefinition().getProperty("facing");
                        if (_prop instanceof DirectionProperty _dp)
                            return _bs.getValue(_dp);
                        _prop = _bs.getBlock().getStateDefinition().getProperty("axis");
                        return _prop instanceof EnumProperty _ep && _ep.getPossibleValues().toArray()[0] instanceof Direction.Axis
                                ? Direction.fromAxisAndDirection((Direction.Axis) _bs.getValue(_ep), Direction.AxisDirection.POSITIVE)
                                : Direction.NORTH;
                    }
                }.getDirection((world.getBlockState(BlockPos.containing(x, y, z))))) == Direction.SOUTH
                        && ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock().getStateDefinition().getProperty("part") instanceof EnumProperty _getep119
                        ? (world.getBlockState(BlockPos.containing(x, y, z))).getValue(_getep119).toString()
                        : "").equals("head")) {
                    {
                        BlockPos _bp = BlockPos.containing(x, y, z - 1);
                        BlockState _bs = NewBlock;
                        BlockState _bso = world.getBlockState(_bp);
                        for (Property<?> _propertyOld : _bso.getProperties()) {
                            Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                            if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                                try {
                                    _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                                } catch (Exception e) {
                                }
                        }
                        BlockEntity _be = world.getBlockEntity(_bp);
                        CompoundTag _bnbt = null;
                        if (_be != null) {
                            _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                            _be.setRemoved();
                        }
                        world.setBlock(_bp, _bs, 3);
                        if (_bnbt != null) {
                            _be = world.getBlockEntity(_bp);
                            if (_be != null) {
                                try {
                                    _be.loadWithComponents(_bnbt, world.registryAccess());
                                } catch (Exception ignored) {
                                }
                            }
                        }
                    }
                }
                if (world instanceof Level _level) {
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88);
                    } else {
                        _level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88, false);
                    }
                }
                world.levelEvent(2001, BlockPos.containing(x, y, z), Block.getId(BuiltInRegistries.BLOCK.get(ResourceLocation.parse((("minecraft:" + GetItemColor + "_wool")).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState()));
                {
                    BlockPos _bp = BlockPos.containing(x, y, z);
                    BlockState _bs = NewBlock;
                    BlockState _bso = world.getBlockState(_bp);
                    for (Property<?> _propertyOld : _bso.getProperties()) {
                        Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                        if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                            try {
                                _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                            } catch (Exception e) {
                            }
                    }
                    BlockEntity _be = world.getBlockEntity(_bp);
                    CompoundTag _bnbt = null;
                    if (_be != null) {
                        _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                        _be.setRemoved();
                    }
                    world.setBlock(_bp, _bs, 3);
                    if (_bnbt != null) {
                        _be = world.getBlockEntity(_bp);
                        if (_be != null) {
                            try {
                                _be.loadWithComponents(_bnbt, world.registryAccess());
                            } catch (Exception ignored) {
                            }
                        }
                    }
                }
                if ((entity instanceof Player _plr ? _plr.getAbilities().instabuild : false) == false) {
                    if (itemstack.isDamageableItem() == true) {
                        if (world instanceof ServerLevel _level) {
                            itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
                            });
                        }
                    } else {
                        itemstack.shrink(1);
                    }
                }
            } else if ((world.getBlockState(BlockPos.containing(x, y, z))).is(BlockTags.create(ResourceLocation.parse("ancindicators:blank_paintable_blocks")))) {
                NewBlockWithNewColorString = OriginalBlockName.replace(":", ":" + GetItemColor + "_");
                ANCIndicators.LOGGER.info(NewBlockWithNewColorString);
                NewBlock = BuiltInRegistries.BLOCK.get(ResourceLocation.parse((NewBlockWithNewColorString).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
                if ((NewBlock.getBlock() == Blocks.AIR) == false) {
                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88);
                        } else {
                            _level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88, false);
                        }
                    }
                    world.levelEvent(2001, BlockPos.containing(x, y, z), Block.getId(NewBlock));
                    {
                        BlockPos _bp = BlockPos.containing(x, y, z);
                        BlockState _bs = NewBlock;
                        BlockState _bso = world.getBlockState(_bp);
                        for (Property<?> _propertyOld : _bso.getProperties()) {
                            Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                            if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                                try {
                                    _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                                } catch (Exception e) {
                                }
                        }
                        BlockEntity _be = world.getBlockEntity(_bp);
                        CompoundTag _bnbt = null;
                        if (_be != null) {
                            _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                            _be.setRemoved();
                        }
                        world.setBlock(_bp, _bs, 3);
                        if (_bnbt != null) {
                            _be = world.getBlockEntity(_bp);
                            if (_be != null) {
                                try {
                                    _be.loadWithComponents(_bnbt, world.registryAccess());
                                } catch (Exception ignored) {
                                }
                            }
                        }
                    }
                    if ((entity instanceof Player _plr ? _plr.getAbilities().instabuild : false) == false) {
                        if (itemstack.isDamageableItem() == true) {
                            if (world instanceof ServerLevel _level) {
                                itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
                                });
                            }
                        } else {
                            itemstack.shrink(1);
                        }
                    }
                } else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModBlocks.BLANK_INDICATOR_BLOCK.get()
                        || (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModBlocks.BLOCK_COLOR_INDICATOR_TEMPLATE_BLOCK.get()) {
                    NewBlockWithNewColorString = "ancindicators:block_color_indicator_block_" + GetItemColor;
                    ANCIndicators.LOGGER.info(NewBlockWithNewColorString);
                    NewBlock = BuiltInRegistries.BLOCK.get(ResourceLocation.parse((NewBlockWithNewColorString).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
                    if ((NewBlock.getBlock() == Blocks.AIR) == false) {
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88);
                            } else {
                                _level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88, false);
                            }
                        }
                        world.levelEvent(2001, BlockPos.containing(x, y, z), Block.getId(NewBlock));
                        {
                            BlockPos _bp = BlockPos.containing(x, y, z);
                            BlockState _bs = NewBlock;
                            BlockState _bso = world.getBlockState(_bp);
                            for (Property<?> _propertyOld : _bso.getProperties()) {
                                Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                                if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                                    try {
                                        _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                                    } catch (Exception e) {
                                    }
                            }
                            BlockEntity _be = world.getBlockEntity(_bp);
                            CompoundTag _bnbt = null;
                            if (_be != null) {
                                _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                                _be.setRemoved();
                            }
                            world.setBlock(_bp, _bs, 3);
                            if (_bnbt != null) {
                                _be = world.getBlockEntity(_bp);
                                if (_be != null) {
                                    try {
                                        _be.loadWithComponents(_bnbt, world.registryAccess());
                                    } catch (Exception ignored) {
                                    }
                                }
                            }
                        }
                        if ((entity instanceof Player _plr ? _plr.getAbilities().instabuild : false) == false) {
                            if (itemstack.isDamageableItem() == true) {
                                if (world instanceof ServerLevel _level) {
                                    itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
                                    });
                                }
                            } else {
                                itemstack.shrink(1);
                            }
                        }
                    }
                } else if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModBlocks.DARKENED_BLANK_INDICATOR_BLOCK.get()
                        || (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModBlocks.ALPHABETIC_INDICATOR_TEMPLATE_BLOCK.get()
                        || (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModBlocks.TEXT_COLOR_INDICATOR_TEMPLATE_BLOCK.get()
                        || (world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModBlocks.TEXT_COLOR_INDICATOR_TEMPLATE_BLOCK_DARKENED.get()) {
                    NewBlockWithNewColorString = "ancindicators:text_color_indicator_block_" + GetItemColor;
                    ANCIndicators.LOGGER.info(NewBlockWithNewColorString);
                    NewBlock = BuiltInRegistries.BLOCK.get(ResourceLocation.parse((NewBlockWithNewColorString).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
                    if ((NewBlock.getBlock() == Blocks.AIR) == false) {
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88);
                            } else {
                                _level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88, false);
                            }
                        }
                        world.levelEvent(2001, BlockPos.containing(x, y, z), Block.getId(NewBlock));
                        {
                            BlockPos _bp = BlockPos.containing(x, y, z);
                            BlockState _bs = NewBlock;
                            BlockState _bso = world.getBlockState(_bp);
                            for (Property<?> _propertyOld : _bso.getProperties()) {
                                Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                                if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                                    try {
                                        _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                                    } catch (Exception e) {
                                    }
                            }
                            BlockEntity _be = world.getBlockEntity(_bp);
                            CompoundTag _bnbt = null;
                            if (_be != null) {
                                _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                                _be.setRemoved();
                            }
                            world.setBlock(_bp, _bs, 3);
                            if (_bnbt != null) {
                                _be = world.getBlockEntity(_bp);
                                if (_be != null) {
                                    try {
                                        _be.loadWithComponents(_bnbt, world.registryAccess());
                                    } catch (Exception ignored) {
                                    }
                                }
                            }
                        }
                        if ((entity instanceof Player _plr ? _plr.getAbilities().instabuild : false) == false) {
                            if (itemstack.isDamageableItem() == true) {
                                if (world instanceof ServerLevel _level) {
                                    itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
                                    });
                                }
                            } else {
                                itemstack.shrink(1);
                            }
                        }
                    }
                }
            } else {
                ANCIndicators.LOGGER.info(OriginalBlockName);
                if ((OriginalBlockName.substring((int) (OriginalBlockName.indexOf(":", 0) + 1))).contains("_") == true) {
                    ANCIndicators.LOGGER.info(NewBlockWithNewColorString);
                    NewBlock = BuiltInRegistries.BLOCK.get(ResourceLocation.parse((NewBlockWithNewColorString).toLowerCase(java.util.Locale.ENGLISH))).defaultBlockState();
                    if ((NewBlock.getBlock() == Blocks.AIR) == false) {
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88);
                            } else {
                                _level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.ink_sac.use")), SoundSource.BLOCKS, 1, (float) 0.88, false);
                            }
                        }
                        world.levelEvent(2001, BlockPos.containing(x, y, z), Block.getId(NewBlock));
                        {
                            BlockPos _bp = BlockPos.containing(x, y, z);
                            BlockState _bs = NewBlock;
                            BlockState _bso = world.getBlockState(_bp);
                            for (Property<?> _propertyOld : _bso.getProperties()) {
                                Property _propertyNew = _bs.getBlock().getStateDefinition().getProperty(_propertyOld.getName());
                                if (_propertyNew != null && _bs.getValue(_propertyNew) != null)
                                    try {
                                        _bs = _bs.setValue(_propertyNew, _bso.getValue(_propertyOld));
                                    } catch (Exception e) {
                                    }
                            }
                            BlockEntity _be = world.getBlockEntity(_bp);
                            CompoundTag _bnbt = null;
                            if (_be != null) {
                                _bnbt = _be.saveWithFullMetadata(world.registryAccess());
                                _be.setRemoved();
                            }
                            world.setBlock(_bp, _bs, 3);
                            if (_bnbt != null) {
                                _be = world.getBlockEntity(_bp);
                                if (_be != null) {
                                    try {
                                        _be.loadWithComponents(_bnbt, world.registryAccess());
                                    } catch (Exception ignored) {
                                    }
                                }
                            }
                        }
                        if ((entity instanceof Player _plr ? _plr.getAbilities().instabuild : false) == false) {
                            if (itemstack.isDamageableItem() == true) {
                                if (world instanceof ServerLevel _level) {
                                    itemstack.hurtAndBreak(1, _level, null, _stkprov -> {
                                    });
                                }
                            } else {
                                itemstack.shrink(1);
                            }
                        }
                    }
                }
            }
        }
    }
}
