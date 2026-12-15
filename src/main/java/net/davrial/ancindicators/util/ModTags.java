package net.davrial.ancindicators.util;

import net.davrial.ancindicators.ANCIndicators;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static TagKey<Block> create(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(ANCIndicators.MOD_ID, name));
        }
    }

    public static class Items {
        public static TagKey<Item> create(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(ANCIndicators.MOD_ID, name));
        }
    }
}
