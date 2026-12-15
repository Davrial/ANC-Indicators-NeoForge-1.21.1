package net.davrial.ancindicators.datagen;

import net.davrial.ancindicators.ANCIndicators;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;

/**
 * Shared lookups and name lists for the data generators.
 * Most indicators come in big families (a-z, 0-16, colors...), so the providers
 * look blocks/items up by name instead of listing hundreds of fields by hand.
 */
public final class DatagenHelper {
    private DatagenHelper() {}

    public static final String MOD_ID = ANCIndicators.MOD_ID;

    public static final List<String> LETTERS = List.of(
            "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m",
            "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z");

    /** Every number that has its own numeric indicator block/item, in order. */
    public static final List<Integer> NUMBERS = List.of(
            0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 32, 64, 1000);

    /** The 16 vanilla dye colors, in creative-menu order. */
    public static final List<String> DYE_COLORS = List.of(
            "white", "light_gray", "gray", "black", "brown", "red", "orange", "yellow",
            "lime", "green", "cyan", "light_blue", "blue", "purple", "magenta", "pink");

    public static ResourceLocation modLoc(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    /** Looks up one of this mod's items (block items included) and fails loudly on a typo. */
    public static Item item(String name) {
        ResourceLocation id = modLoc(name);
        if (!BuiltInRegistries.ITEM.containsKey(id)) {
            throw new IllegalArgumentException("Datagen: no item registered as " + id);
        }
        return BuiltInRegistries.ITEM.get(id);
    }

    public static boolean hasItem(String name) {
        return BuiltInRegistries.ITEM.containsKey(modLoc(name));
    }

    public static Block block(String name) {
        ResourceLocation id = modLoc(name);
        if (!BuiltInRegistries.BLOCK.containsKey(id)) {
            throw new IllegalArgumentException("Datagen: no block registered as " + id);
        }
        return BuiltInRegistries.BLOCK.get(id);
    }

    /** A vanilla item by path, e.g. {@code vanilla("red_dye")}. */
    public static Item vanilla(String name) {
        Item item = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(name));
        if (item == Items.AIR) {
            throw new IllegalArgumentException("Datagen: no vanilla item minecraft:" + name);
        }
        return item;
    }

    public static Block vanillaBlock(String name) {
        Block block = BuiltInRegistries.BLOCK.get(ResourceLocation.withDefaultNamespace(name));
        if (block == Blocks.AIR) {
            throw new IllegalArgumentException("Datagen: no vanilla block minecraft:" + name);
        }
        return block;
    }

    public static TagKey<Item> itemTag(String name) {
        return ItemTags.create(modLoc(name));
    }

    public static TagKey<Block> blockTag(String name) {
        return BlockTags.create(modLoc(name));
    }

    public static String numericBlock(int n) {
        return "numeric_indicator_block_" + n;
    }

    public static String numericItem(int n) {
        return "numeric_indicator_item_" + n;
    }

    /** Helper for building ordered name lists: {@code names("alphabetic_indicator_block_", LETTERS)}. */
    public static List<String> names(String prefix, List<?> suffixes) {
        List<String> out = new ArrayList<>();
        for (Object s : suffixes) out.add(prefix + s);
        return out;
    }

    public static List<Integer> range(int fromInclusive, int toInclusive) {
        List<Integer> out = new ArrayList<>();
        for (int i = fromInclusive; i <= toInclusive; i++) out.add(i);
        return out;
    }
}
