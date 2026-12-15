package net.davrial.ancindicators.datagen;

import net.davrial.ancindicators.ANCIndicators;
import net.davrial.ancindicators.block.ModBlocks;
import net.davrial.ancindicators.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ANCIndicators.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // The ancindicators:* tags themselves are still hand-written in src/main/resources/data/ancindicators/tags.
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .addTag(ModTags.Blocks.create("all_indicator_blocks"))
                .add(ModBlocks.INDICATOR_SLAB.get(), ModBlocks.INDICATOR_STAIRS.get(), ModBlocks.INDICATOR_DOOR.get(),
                        ModBlocks.INDICATOR_PRESSURE_PLATE.get(), ModBlocks.INDICATOR_TRAPDOOR.get(),
                        ModBlocks.DARKENED_INDICATOR_SLAB.get(), ModBlocks.DARKENED_INDICATOR_STAIRS.get(),
                        ModBlocks.DARKENED_INDICATOR_DOOR.get(), ModBlocks.DARKENED_INDICATOR_PRESSURE_PLATE.get(),
                        ModBlocks.DARKENED_INDICATOR_TRAPDOOR.get());
    }
}
