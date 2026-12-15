package net.davrial.ancindicators.datagen;

import net.davrial.ancindicators.ANCIndicators;
import net.davrial.ancindicators.item.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * Models for the plain (non-block) items. Block items get their models from ModBlockStateProvider.
 *
 * Rules:
 *  - Indicator items ("..._item_...") are flat item/generated models. Their texture is the
 *    name with "_item" removed, e.g. alphabetic_indicator_item_a -> textures/item/alphabetic_indicator_a.png
 *    (the time indicators are the exception: their textures keep "_item" in the name).
 *  - Everything else (erasers, palettes, hammers, vials...) is held like a tool: item/handheld.
 */
public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ANCIndicators.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (DeferredHolder<Item, ? extends Item> holder : ModItems.ITEMS.getEntries()) {
            Item item = holder.get();
            if (item instanceof BlockItem) continue;

            String name = holder.getId().getPath();
            boolean indicator = name.contains("_item");
            String texture = indicator && !name.startsWith("time_indicator_item")
                    ? name.replace("_item", "")
                    : name;

            ResourceLocation textureLoc = modLoc("item/" + texture);
            if (!existingFileHelper.exists(textureLoc, PackType.CLIENT_RESOURCES, ".png", "textures")) {
                // e.g. flask_of_eternal_darkness / vessel_of_infinite_light have no texture yet.
                // Add textures/item/<name>.png and rerun runData to get their models.
                ANCIndicators.LOGGER.warn("Datagen: skipping item model for {} (missing texture {})", name, textureLoc);
                continue;
            }

            withExistingParent(name, mcLoc(indicator ? "item/generated" : "item/handheld"))
                    .texture("layer0", textureLoc);
        }
    }
}
