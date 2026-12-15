package net.davrial.ancindicators.datagen;

import net.davrial.ancindicators.block.ModBlocks;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.davrial.ancindicators.datagen.DatagenHelper.*;

/**
 * All ANC Indicators recipes.
 *
 * Ingredients and results are written as strings to keep the tables readable:
 *   "blank_indicator_block"   -> an ancindicators item
 *   "minecraft:compass"       -> a vanilla item
 *   "#erasers"                -> an ancindicators item tag
 *   "#minecraft:coals"        -> a vanilla item tag
 *   any(a, b, ...)            -> "any one of these" (a JSON ingredient list)
 *
 * Recipe IDs keep the old folder layout (alphabetic/..., hammering/..., math/...).
 */
public class ModRecipeProvider extends RecipeProvider {
    private RecipeOutput output;

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        this.output = recipeOutput;

        tools();
        blanks();
        cleaning();
        templates();
        alphabetic();
        numeric();
        math();
        blockColors();
        textColors();
        paints();
        redstoneAndLight();
        directional();
        time();
        decorative();
        hammeringAndItemsBackToBlocks();
    }

    // ------------------------------------------------------------------------------------------------
    // Tools, erasers, palettes
    // ------------------------------------------------------------------------------------------------

    private void tools() {
        String[] hammerPattern = {"121", " 1 ", " 3 "};
        shaped("indicator_hammer_crafting_1", "indicator_hammer", 1, hammerPattern,
                '1', "minecraft:iron_ingot", '2', "blank_indicator_block", '3', "minecraft:stick");
        shaped("indicator_hammer_crafting_2", "indicator_hammer_darkened", 1, hammerPattern,
                '1', "minecraft:iron_ingot", '2', "darkened_blank_indicator_block", '3', "minecraft:stick");
        shaped("indicator_hammer_crafting_3", "indicator_hammer_alpha", 1, hammerPattern,
                '1', "minecraft:iron_ingot", '2', "alphabetic_indicator_template_block", '3', "minecraft:stick");

        shapeless("eraser_crafting_no_sponge", "eraser", 4,
                "minecraft:water_bucket", "minecraft:white_wool", "minecraft:sand", "blank_indicator_block");
        shapeless("eraser_crafting_with_sponge_wool", "eraser", 4,
                "minecraft:sponge", "minecraft:white_wool", "blank_indicator_block");
        shapeless("eraser_crafting_with_sponge_dye", "eraser", 2,
                "minecraft:sponge", any("minecraft:bone_meal", "minecraft:white_dye"), "blank_indicator_block");
        shapeless("eraser_crafting_magic_eraser", "magic_eraser", 1,
                "eraser", "minecraft:lapis_lazuli", "minecraft:bone_meal", "minecraft:enchanted_book");

        Object[] paletteDyes = {"#minecraft:planks", "minecraft:black_dye", "minecraft:white_dye", "minecraft:yellow_dye",
                "minecraft:green_dye", "minecraft:blue_dye", "minecraft:red_dye"};
        shapeless("palette_crafting", "palette", 6, paletteDyes);
        shapeless("palette_blocks_crafting", "palette_blocks", 8, append(paletteDyes, "#minecraft:wool"));
        shapeless("palette_text_crafting", "palette_text", 8, append(paletteDyes, "#writing_items"));
        shapeless("palette_text_to_regular", "palette", 1, "palette_text");
    }

    // ------------------------------------------------------------------------------------------------
    // Blank blocks (crafting + "erasing" by smelting)
    // ------------------------------------------------------------------------------------------------

    private void blanks() {
        shaped("blanks/blank_indicator_block_crafting", "blank_indicator_block", 5, new String[]{"212", "131", "212"},
                '1', "#minecraft:coals", '2', "#indicator_crafting_materials", '3', "#base_indicator_crafting_blocks");
        shaped("blanks/blank_indicator_block_crafting_better", "blank_indicator_block", 4, new String[]{" 1 ", "131", " 1 "},
                '1', "#minecraft:coals", '3', "#better_indicator_crafting_blocks");

        shapeless("blanks/darkened_block_from_blank_crafting", "darkened_blank_indicator_block", 1,
                "blank_indicator_block", "#indicator_darkening_items");
        smoking("blanks/darkened_block_from_blank_smoking", "blank_indicator_block", "darkened_blank_indicator_block", 50);

        smelting("blanks/blank_block_from_smelting_taglist", "#erasable_to_blank_block_items", "blank_indicator_block", 100);
        smelting("blanks/darkened_block_from_smelting_taglist", "#erasable_to_darkened_block_items", "darkened_blank_indicator_block", 50);
        smelting("blanks/lightlevel_block_from_smelting_taglist", "#erasable_to_light_level_block_items", "blank_light_level_indicator_block", 100);
        smelting("blanks/lightlevel_block_from_smelting_taglist_2", "#erasable_to_plain_glowstone_block_items", "minecraft:glowstone", 100);
        smelting("blanks/redstone_block_from_smelting_taglist", "#erasable_to_redstone_level_block_items", "blank_redstone_indicator_block", 100);
        smelting("blanks/redstone_block_from_smelting_taglist_2", "#erasable_to_plain_redstone_block_items", "minecraft:redstone_block", 100);
    }

    /** Eraser + anything in an "erasable_to_..." tag gives back the blank version. */
    private void cleaning() {
        String[][] cleaning = {
                {"cleaning_regular_blocks", "erasable_to_blank_block_items", "blank_indicator_block"},
                {"cleaning_regular_items", "erasable_to_blank_items", "blank_indicator_item"},
                {"cleaning_darkened_blocks", "erasable_to_darkened_block_items", "darkened_blank_indicator_block"},
                {"cleaning_darkened_items", "erasable_to_darkened_items", "darkened_blank_indicator_item"},
                {"cleaning_light_level_blocks", "erasable_to_light_level_block_items", "blank_light_level_indicator_block"},
                {"cleaning_light_level_items", "erasable_to_light_level_items", "blank_light_level_indicator_item"},
                {"cleaning_redstone_level_blocks", "erasable_to_redstone_level_block_items", "blank_redstone_indicator_block"},
                {"cleaning_redstone_level_items", "erasable_to_redstone_level_items", "blank_redstone_indicator_item"},
                {"cleaning_plain_glowstone_block_only", "erasable_to_plain_glowstone_block_items", "minecraft:glowstone"},
                {"cleaning_plain_redstone_block_only", "erasable_to_plain_redstone_block_items", "minecraft:redstone_block"},
        };
        for (String[] c : cleaning) {
            shapeless("cleaning/" + c[0], c[2], 1, "#erasers", "#" + c[1]);
        }
    }

    // ------------------------------------------------------------------------------------------------
    // Template blocks and items
    // ------------------------------------------------------------------------------------------------

    private void templates() {
        String dir = "templates/blockcrafting/";
        Object whiteBase = any("minecraft:white_wool", "minecraft:terracotta", "minecraft:white_concrete_powder",
                "minecraft:white_concrete", "minecraft:glass");
        Object blankOrNumericTemplate = any("blank_indicator_block", "blank_indicator_item",
                "numeric_indicator_template_block", "numeric_indicator_template_item");

        shaped(dir + "alphablock_crafting1", "alphabetic_indicator_template_block", 1, new String[]{"1 1", " 2 ", "1 1"},
                '1', "#minecraft:coals", '2', "blank_indicator_block");
        shapeless(dir + "alphablock_crafting2", "alphabetic_indicator_template_block", 1, "blank_indicator_block", "#writing_items");
        shaped(dir + "numberblock_crafting_1", "numeric_indicator_template_block", 1, new String[]{" 1 ", "121", " 1 "},
                '1', "#minecraft:coals", '2', "blank_indicator_block");

        shapeless(dir + "blockcolorblock_from_blank_crafting", "block_color_indicator_template_block", 6,
                "blank_indicator_block", whiteBase, "minecraft:red_dye", "minecraft:green_dye", "minecraft:blue_dye");
        shapeless(dir + "blockcolorblock_from_text_color_crafting", "block_color_indicator_template_block", 2,
                "text_color_indicator_template_block", whiteBase, any("minecraft:white_dye", "minecraft:bone_meal"));

        shapeless(dir + "lightlevelblock_crafting", "light_level_indicator_template_block", 1, blankOrNumericTemplate, "minecraft:glowstone");
        shapeless(dir + "lightlevelblock_dupe", "light_level_indicator_template_block", 2, "minecraft:glowstone", "light_level_indicator_template_block");
        shapeless(dir + "redstoneblock_crafting", "redstone_indicator_template_block", 1, blankOrNumericTemplate, "minecraft:redstone_block");
        shapeless(dir + "redstoneblock_dupe", "redstone_indicator_template_block", 2, "minecraft:redstone_block", "redstone_indicator_template_block");

        Object[] rgby = {"minecraft:red_dye", "minecraft:green_dye", "minecraft:blue_dye", "minecraft:yellow_dye"};
        shapeless(dir + "textcolorblankblock_from_alphabetic_crafting", "text_color_indicator_template_block", 4,
                prepend("alphabetic_indicator_template_block", rgby));
        shapeless(dir + "textcolorblankblock_from_blank_crafting", "text_color_indicator_template_block", 6,
                prepend("blank_indicator_block", prepend("#writing_items", rgby)));
        shapeless(dir + "textcolorblankblock_from_block_color_crafting", "text_color_indicator_template_block", 2,
                "block_color_indicator_template_block", "#writing_items", "minecraft:yellow_dye");
        shapeless(dir + "textcolordarkblock_from_alphabetic_crafting", "text_color_indicator_template_block_darkened", 4,
                append(prepend("alphabetic_indicator_template_block", rgby), "#indicator_darkening_items"));
        shapeless(dir + "textcolordarkblock_from_blank_crafting", "text_color_indicator_template_block_darkened", 6,
                append(prepend("blank_indicator_block", prepend("#writing_items", rgby)), "#indicator_darkening_items_with_dyes"));
        shapeless(dir + "textcolordarkblock_from_block_color_crafting", "text_color_indicator_template_block_darkened", 2,
                "block_color_indicator_template_block", "#writing_items", "minecraft:yellow_dye", "#indicator_darkening_items");
        shapeless(dir + "textcolordarkblock_from_darkened_crafting", "text_color_indicator_template_block_darkened", 6,
                prepend("darkened_blank_indicator_block", prepend("#writing_items", rgby)));
        smoking(dir + "textcolorblankblock_smoked_to_darkened", "text_color_indicator_template_block", "text_color_indicator_template_block_darkened", 100);

        // blank block + template item -> template block, and blank + template -> 2 templates
        String[][] blockFromItem = {
                {"alphablock", "blank_indicator_block", "alphabetic_indicator_template"},
                {"numberblock", "blank_indicator_block", "numeric_indicator_template"},
                {"textcolorblankblock", "blank_indicator_block", "text_color_indicator_template"},
        };
        for (String[] t : blockFromItem) {
            shapeless(dir + t[0] + "_crafting_blankplusitem", t[2] + "_block", 1, t[1], t[2] + "_item");
        }
        shapeless(dir + "textcolorblankblock_blankplusitem2", "text_color_indicator_template_block", 1,
                "blank_indicator_block", "text_color_indicator_template_item_darkened");
        shapeless(dir + "textcolordarkblock_blankplusitem1", "text_color_indicator_template_block_darkened", 1,
                "darkened_blank_indicator_block", "text_color_indicator_template_item");
        shapeless(dir + "textcolordarkblock_blankplusitem2", "text_color_indicator_template_block_darkened", 1,
                "darkened_blank_indicator_block", "text_color_indicator_template_item_darkened");

        String[][] dupes = {
                {"alphablock_dupe", "blank_indicator_block", "alphabetic_indicator_template_block"},
                {"blockcolorblock_dupe", "blank_indicator_block", "block_color_indicator_template_block"},
                {"numberblock_dupe", "blank_indicator_block", "numeric_indicator_template_block"},
                {"textcolorblankblock_dupe", "blank_indicator_block", "text_color_indicator_template_block"},
                {"textcolordarkblock_dupe", "darkened_blank_indicator_block", "text_color_indicator_template_block_darkened"},
        };
        for (String[] d : dupes) {
            shapeless(dir + d[0], d[2], 2, d[1], d[2]);
        }

        String idir = "templates/itemcrafting/";
        String[][] itemDupes = {
                {"alphaitem_dupe", "blank_indicator_item", "alphabetic_indicator_template_item"},
                {"blockcoloritem_dupe", "blank_indicator_item", "block_color_indicator_template_item"},
                {"numberitem_dupe", "blank_indicator_item", "numeric_indicator_template_item"},
                {"textcolorblankitem_dupe", "darkened_blank_indicator_item", "text_color_indicator_template_item"},
                {"textcolordarkitem_dupe", "darkened_blank_indicator_item", "text_color_indicator_template_item_darkened"},
        };
        for (String[] d : itemDupes) {
            shapeless(idir + d[0], d[2], 2, d[1], d[2]);
        }
        smoking(idir + "textcoloritem_smoked_to_darkened", "text_color_indicator_template_item", "text_color_indicator_template_item_darkened", 50);
    }

    // ------------------------------------------------------------------------------------------------
    // Letters: template -> a -> b -> ... -> z -> template (and backwards)
    // ------------------------------------------------------------------------------------------------

    private void alphabetic() {
        List<String> cycle = new ArrayList<>();
        cycle.add("alphabetic_indicator_template_block");
        cycle.addAll(names("alphabetic_indicator_block_", LETTERS));

        cycling("alphabetic", cycle);

        // Two of the same letter -> two of the next letter
        for (int i = 0; i < cycle.size(); i++) {
            String current = cycle.get(i);
            String next = cycle.get((i + 1) % cycle.size());
            shapeless("alphabetic/letter_plusplus/letter_plusplus_to_" + shortName(next), next, 2, current, current);
        }
    }

    // ------------------------------------------------------------------------------------------------
    // Numbers: template -> 0 -> 1 -> ... -> 16 -> 32 -> 64 -> 1000 -> infinity -> template
    // ------------------------------------------------------------------------------------------------

    private void numeric() {
        List<String> cycle = new ArrayList<>();
        cycle.add("numeric_indicator_template_block");
        for (int n : NUMBERS) cycle.add(numericBlock(n));
        cycle.add("numeric_indicator_block_infinity");

        cycling("numeric", cycle);

        String dir = "numeric/";
        String template = "numeric_indicator_template_block";
        shaped(dir + "number_block_up_1000_squence", numericBlock(1000), 3, new String[]{"ABB"},
                'A', numericBlock(10), 'B', numericBlock(0));
        shaped(dir + "numeric_math_block_crafting_add1", "numeric_indicator_block_add", 5, new String[]{" 1 ", "111", " 1 "}, '1', template);
        shaped(dir + "numeric_math_block_crafting_subtract1", "numeric_indicator_block_subtract", 3, new String[]{"111"}, '1', template);
        shaped(dir + "numeric_math_block_crafting_multiply1", "numeric_indicator_block_multiply", 5, new String[]{"1 1", " 1 ", "1 1"}, '1', template);
        shaped(dir + "numeric_math_block_crafting_divide1", "numeric_indicator_block_divide", 5, new String[]{" 2 ", "111", " 2 "},
                '1', template, '2', any("numeric_indicator_block_multiply", "numeric_indicator_block_subtract"));
        shaped(dir + "numeric_math_block_crafting_equals1", "numeric_indicator_block_equals", 4, new String[]{"11", "  ", "11"}, '1', template);
        shaped(dir + "numeric_math_block_crafting_equals2", "numeric_indicator_block_equals", 6, new String[]{"111", "   ", "111"}, '1', template);

        shapeless(dir + "value_block_even", "numeric_indicator_block_even", 2, "#even_numeric_indicator_block_items", "numeric_indicator_block_equals");
        shapeless(dir + "value_block_odd", "numeric_indicator_block_odd", 2, "#odd_numeric_indicator_block_items", "numeric_indicator_block_equals");
        shapeless(dir + "value_block_infinity1", "numeric_indicator_block_infinity", 2, numericBlock(0), "numeric_indicator_block_divide");
        shapeless(dir + "value_block_infinity2", "numeric_indicator_block_infinity", 9, repeat(numericBlock(1000), 9));
    }

    /**
     * Shared by letters and numbers. For each step current -> next in the (looping) sequence:
     *   current + a "forward" block -> 2x next      (cycling_forward)
     *   current + a "forward" item  -> 1x next      (cycling_bpi_f)
     *   next + a "back" block       -> 2x current   (cycling_back)
     *   next + a "back" item        -> 1x current   (cycling_bpi_b)
     */
    private void cycling(String family, List<String> cycle) {
        for (int i = 0; i < cycle.size(); i++) {
            String current = cycle.get(i);
            String next = cycle.get((i + 1) % cycle.size());
            shapeless(family + "/cycling_forward/to_" + shortName(next), next, 2, current, "#recipe_cycling_forward_block_items");
            shapeless(family + "/cycling_bpi_f/to_" + shortName(next), next, 1, current, "#recipe_cycling_forward_items");
            shapeless(family + "/cycling_back/to_" + shortName(current), current, 2, next, "#recipe_cycling_back_block_items");
            shapeless(family + "/cycling_bpi_b/to_" + shortName(current), current, 1, next, "#recipe_cycling_back_items");
        }
    }

    // ------------------------------------------------------------------------------------------------
    // Math with numeric blocks. Generated from the actual arithmetic, so every valid combination
    // exists and the answer is always right. Results always give 3 blocks back.
    //   add / multiply : shapeless  [a] [+] [b]
    //   subtract       : shaped, in a row      a - b
    //   divide         : shaped, in a column   a / b  (top to bottom)
    //   "plusplus"     : k copies of n -> k copies of n*k (blocks and items)
    // ------------------------------------------------------------------------------------------------

    private void math() {
        String dir = "math/blocksmath/simplemath/";
        List<Integer> positive = NUMBERS.stream().filter(n -> n > 0).toList();

        for (int a : positive) {
            for (int b : positive) {
                if (a <= b && NUMBERS.contains(a + b)) {
                    shapeless(dir + "add/" + a + "add" + b, numericBlock(a + b), 3,
                            numericBlock(a), "numeric_indicator_block_add", numericBlock(b));
                }
                if (a <= b && NUMBERS.contains(a * b)) {
                    shapeless(dir + "multiply/" + a + "x" + b, numericBlock(a * b), 3,
                            numericBlock(a), "numeric_indicator_block_multiply", numericBlock(b));
                }
                if (b <= a && NUMBERS.contains(a - b)) {
                    shaped(dir + "subtract/" + a + "minus" + b, numericBlock(a - b), 3, new String[]{"A-B"},
                            'A', numericBlock(a), '-', "numeric_indicator_block_subtract", 'B', numericBlock(b));
                }
                if (a % b == 0 && NUMBERS.contains(a / b)) {
                    shaped(dir + "divide/" + a + "over" + b, numericBlock(a / b), 3, new String[]{"A", "/", "B"},
                            'A', numericBlock(a), '/', "numeric_indicator_block_divide", 'B', numericBlock(b));
                }
            }
        }

        shapeless(dir + "multiply/10x10x10", numericBlock(1000), 5,
                numericBlock(10), "numeric_indicator_block_multiply", numericBlock(10),
                "numeric_indicator_block_multiply", numericBlock(10));

        for (int n : positive) {
            for (int k = 2; k <= 9; k++) {
                if (!NUMBERS.contains(n * k)) continue;
                shapeless(dir + "plusplus/" + n + "plusplus_" + k + "items", numericBlock(n * k), k, repeat(numericBlock(n), k));
                // 6 identical indicator items already means "turn back into a block", so skip k = 6 for items
                if (k != 6) {
                    shapeless("math/itemmath/simplemath/plusplus/" + n + "plusplus_" + k + "items", numericItem(n * k), k, repeat(numericItem(n), k));
                }
            }
        }
    }

    // ------------------------------------------------------------------------------------------------
    // Colors
    // ------------------------------------------------------------------------------------------------

    private void blockColors() {
        Object base = any("block_color_indicator_template_block", "blank_indicator_block");
        for (String color : DYE_COLORS) {
            shapeless("block_colors/block_color_" + color + "1", "block_color_indicator_block_" + color, 1,
                    base, "minecraft:" + color + "_dye");
        }
    }

    private void textColors() {
        Object base = any("text_color_indicator_template_block_darkened", "darkened_blank_indicator_block");
        String darker = "#indicator_darkening_items_with_dyes";

        // id suffix, result color, count, extra ingredients (added after the base block)
        Object[][] colors = {
                {"black", "black", 1, "minecraft:black_dye"},
                {"blue", "blue", 1, "minecraft:blue_dye"},
                {"red", "red", 1, "minecraft:red_dye"},
                {"yellow", "yellow", 1, "minecraft:yellow_dye"},
                {"gray", "gray", 1, "minecraft:gray_dye"},
                {"aqua", "aqua", 1, any("minecraft:cyan_dye", "minecraft:light_blue_dye")},
                {"green", "green", 1, any("minecraft:green_dye", "minecraft:lime_dye")},
                {"white", "white", 1, any("minecraft:white_dye", "minecraft:bone_meal")},
                {"light_purple1", "light_purple", 1, "minecraft:purple_dye", "minecraft:white_dye"},
                {"light_purple2", "light_purple", 1, any("minecraft:pink_dye", "minecraft:magenta_dye"), "minecraft:blue_dye"},
                {"light_purple3", "light_purple", 1, "minecraft:red_dye", "minecraft:light_blue_dye"},
                {"dark_blue", "dark_blue", 1, "minecraft:blue_dye", darker},
                {"dark_gray", "dark_gray", 1, "minecraft:gray_dye", darker},
                {"dark_green", "dark_green", 1, "minecraft:green_dye", darker},
                {"dark_purple", "dark_purple", 1, "minecraft:purple_dye", darker},
                {"dark_red", "dark_red", 1, "minecraft:red_dye", darker},
                {"dark_aqua", "dark_aqua", 1, any("minecraft:cyan_dye", "minecraft:light_blue_dye"), darker},
                {"gold_dyes", "gold", 1, any("minecraft:yellow_dye", "minecraft:orange_dye"), darker},
                {"minecoin_gold", "minecoin_gold", 1, "minecraft:gold_nugget"},
                {"material_amethyst", "material_amethyst", 4, "minecraft:amethyst_shard"},
                {"material_copper", "material_copper", 2, "minecraft:copper_ingot"},
                {"material_diamond", "material_diamond", 8, "minecraft:diamond"},
                {"material_emerald", "material_emerald", 8, "minecraft:emerald"},
                {"material_gold", "material_gold", 4, "minecraft:gold_ingot"},
                {"material_iron", "material_iron", 4, "minecraft:iron_ingot"},
                {"material_lapis", "material_lapis", 2, "minecraft:lapis_lazuli"},
                {"material_netherite", "material_netherite", 16, "minecraft:netherite_ingot"},
                {"material_quartz", "material_quartz", 2, "minecraft:quartz"},
                {"material_redstone", "material_redstone", 2, "minecraft:redstone"},
        };
        for (Object[] c : colors) {
            Object[] ingredients = new Object[c.length - 2];
            ingredients[0] = base;
            System.arraycopy(c, 3, ingredients, 1, c.length - 3);
            shapeless("text_colors/darkened_to_text_" + c[0], "text_color_indicator_block_" + c[1], (int) c[2], ingredients);
        }
    }

    private void paints() {
        String dir = "paints/";
        String[] ring = {"DDD", "DBD", "DDD"};
        shaped(dir + "bottle_paint_base1", "bottle_of_paint_base", 3, new String[]{"123", "454", "341"},
                '1', "minecraft:white_dye", '2', "minecraft:glowstone_dust", '3', "minecraft:black_dye",
                '4', "minecraft:glass", '5', "minecraft:water_bucket");
        shapeless(dir + "bottle_paint_base2", "bottle_of_paint_base", 1, "minecraft:white_dye", "minecraft:black_dye", "minecraft:potion");
        shapeless(dir + "bottle_paint_base3", "bottle_of_paint_base", 3, "minecraft:white_dye", "minecraft:black_dye",
                "minecraft:white_dye", "minecraft:black_dye", "minecraft:potion", "minecraft:potion", "minecraft:potion");

        shaped(dir + "bottle_cleaning_solution", "vial_of_cleaning_solution_white", 8, ring,
                'B', "bottle_of_paint_base", 'D', "minecraft:bone_meal");
        shaped(dir + "bottle_darkening_solution", "vial_of_darkening_solution_black", 8, ring,
                'B', "bottle_of_paint_base", 'D', "#indicator_darkening_items");
        for (String color : DYE_COLORS) {
            if (!hasItem("vial_of_paint_strong_" + color)) continue; // white/black/grays use the solutions above
            shaped(dir + "bottle_paint_strong_" + color, "vial_of_paint_strong_" + color, 8, ring,
                    'B', "bottle_of_paint_base", 'D', "minecraft:" + color + "_dye");
        }
    }

    // ------------------------------------------------------------------------------------------------
    // Redstone and light level blocks
    // ------------------------------------------------------------------------------------------------

    private void redstoneAndLight() {
        Object redstoneBase = any("redstone_indicator_template_block", "blank_redstone_indicator_block");
        Object lightBase = any("light_level_indicator_template_block", "blank_light_level_indicator_block");
        for (int n = 0; n <= 15; n++) {
            Object number = any(numericBlock(n), numericItem(n));
            shapeless("redstone/redstonewithnumber/redstone_crafting_with_number_" + n, "redstone_indicator_block_" + n, 1, redstoneBase, number);
            shapeless("light_level/lightlevelwithnumber/light_levelcrafting_with_number_" + n, "light_level_indicator_block_" + n, 1, lightBase, number);
        }

        String dir = "redstone/levers/";
        shapeless(dir + "redstone_crafting_lever_off_blank", "redstone_indicator_block_lever_off_blank", 1,
                "blank_indicator_block", "minecraft:lever");
        shapeless(dir + "redstone_crafting_lever_off_darkened", "redstone_indicator_block_lever_off_darkened", 1,
                "darkened_blank_indicator_block", "minecraft:lever");
        shapeless(dir + "redstone_crafting_lever_on_blank", "redstone_indicator_block_lever_on_blank", 1,
                "blank_indicator_block", "minecraft:lever", "minecraft:redstone_torch");
        shapeless(dir + "redstone_crafting_lever_on_redstone", "redstone_indicator_block_lever_on_redstone", 1,
                redstoneBase, "minecraft:lever");
    }

    // ------------------------------------------------------------------------------------------------
    // Directional and time blocks
    // ------------------------------------------------------------------------------------------------

    private void directional() {
        String dir = "directional/";
        String d = "directional_indicator_block_";

        // Compass (1) + blank block (2); where the compass sits shows the direction.
        Object[][] compassRecipes = {
                {"up", new String[]{"1", "2"}},
                {"down", new String[]{"2", "1"}},
                {"left", new String[]{"122"}},
                {"right", new String[]{"21"}},
                {"towards", new String[]{"2", " ", "1"}},
                {"away", new String[]{"1", " ", "2"}},
                {"clockwise", new String[]{" 1", "2 "}},
                {"ccw", new String[]{" 2", "1 "}},
                {"in", new String[]{"212"}},
                {"out", new String[]{"2", "1", "2"}},
        };
        for (Object[] r : compassRecipes) {
            String name = (String) r[0];
            shaped(dir + name + "_indicator_crafting_block", d + name, 4, (String[]) r[1],
                    '1', "minecraft:compass", '2', "blank_indicator_block");
            shapeless(dir + name + "_duplicating", d + name, 2, "blank_indicator_block", d + name);
        }

        // Four arrows arranged in a ring
        String[] ring = {" 1 ", "2 3", " 4 "};
        shaped(dir + "clockwise_indicator_crafting_block2", d + "clockwise", 4, ring,
                '1', d + "right", '2', d + "up", '3', d + "down", '4', d + "left");
        shaped(dir + "ccw_indicator_crafting_block2", d + "ccw", 4, ring,
                '1', d + "left", '2', d + "down", '3', d + "up", '4', d + "right");
        shaped(dir + "in_indicator_crafting_block2", d + "in", 4, ring,
                '1', d + "down", '2', d + "right", '3', d + "left", '4', d + "up");
        shaped(dir + "out_indicator_crafting_block2", d + "out", 4, ring,
                '1', d + "up", '2', d + "left", '3', d + "right", '4', d + "down");

        // Rotating arrows with a clockwise block
        shapeless(dir + "direction_rotate_u2r", d + "right", 2, d + "up", d + "clockwise");
        shapeless(dir + "direction_rotate_r2d", d + "down", 2, d + "right", d + "clockwise");
        shapeless(dir + "direction_rotate_d2l", d + "left", 2, d + "down", d + "clockwise");
        shapeless(dir + "direction_rotate_l2u", d + "up", 2, d + "left", d + "clockwise");
        shapeless(dir + "direction_rotate_u2a", d + "away", 3, d + "up", d + "clockwise", d + "clockwise");
        shapeless(dir + "direction_rotate_d2t", d + "towards", 3, d + "down", d + "clockwise", d + "clockwise");
        shapeless(dir + "direction_rotate_ur2cw", d + "clockwise", 2, d + "up", d + "right");
        shapeless(dir + "direction_rotate_dl2ccw", d + "ccw", 2, d + "down", d + "left");

        shaped(dir + "indicated_decor_crafting", "indicated_direction_decorative_block", 2, new String[]{"1", " ", "1"},
                '1', "#directional_indicator_block_items");
        shaped(dir + "opposite_decor_crafting", "opposite_direction_decorative_block", 2, new String[]{"1 1"},
                '1', "#directional_indicator_block_items");
        shapeless(dir + "indicated_decor_duplicating", "indicated_direction_decorative_block", 2,
                "blank_indicator_block", "indicated_direction_decorative_block");
        shapeless(dir + "opposite_decor_duplicating", "opposite_direction_decorative_block", 2,
                "blank_indicator_block", "opposite_direction_decorative_block");
    }

    private void time() {
        String dir = "time/";
        Object[][] clockRecipes = {
                {"dawn", new String[]{" 2", "1 "}},
                {"noon", new String[]{"1", "2"}},
                {"dusk", new String[]{" 1", "2 "}},
                {"midnight", new String[]{"2", "1"}},
        };
        for (Object[] r : clockRecipes) {
            String block = "time_indicator_block_" + r[0];
            shaped(dir + r[0] + "_indicator_crafting_block", block, 4, (String[]) r[1],
                    '1', "minecraft:clock", '2', "blank_indicator_block");
            shapeless(dir + r[0] + "_duplicating", block, 2, "blank_indicator_block", block);
        }
        // dawn -> noon -> dusk -> midnight -> dawn
        shapeless(dir + "time_cycle_d2n", "time_indicator_block_noon", 1, "time_indicator_block_dawn");
        shapeless(dir + "time_cycle_n2d", "time_indicator_block_dusk", 1, "time_indicator_block_noon");
        shapeless(dir + "time_cycle_d2m", "time_indicator_block_midnight", 1, "time_indicator_block_dusk");
        shapeless(dir + "time_cycle_m2d", "time_indicator_block_dawn", 1, "time_indicator_block_midnight");
    }

    // ------------------------------------------------------------------------------------------------
    // Slabs, stairs, doors, trapdoors, pressure plates (from blocks, or 1 from indicator items)
    // ------------------------------------------------------------------------------------------------

    private void decorative() {
        decorativeSet("indicator", "blank_indicator");
        decorativeSet("darkened_indicator", "darkened_blank_indicator");
    }

    private void decorativeSet(String prefix, String base) {
        String dir = "decorative/decorative_" + prefix;
        // shape name, category, pattern, count from blocks
        Object[][] shapes = {
                {"slab", RecipeCategory.BUILDING_BLOCKS, new String[]{"111"}, 6},
                {"stairs", RecipeCategory.BUILDING_BLOCKS, new String[]{"  1", " 11", "111"}, 7},
                {"door", RecipeCategory.REDSTONE, new String[]{"11", "11", "11"}, 3},
                {"trapdoor", RecipeCategory.REDSTONE, new String[]{"111", "111"}, 3},
                {"pressure_plate", RecipeCategory.REDSTONE, new String[]{"11"}, 1},
        };
        for (Object[] s : shapes) {
            String result = prefix + "_" + s[0];
            RecipeCategory category = (RecipeCategory) s[1];
            String[] pattern = (String[]) s[2];
            shaped(category, dir + "_" + s[0], result, (int) s[3], pattern, '1', base + "_block");
            shaped(category, dir + "_" + s[0] + "_from_item", result, 1, pattern, '1', base + "_item");
        }
    }

    // ------------------------------------------------------------------------------------------------
    // Hammer: block -> 6 indicator items.  6 indicator items -> block.
    // Built from every block that has a matching "..._item" (name with "block" replaced by "item").
    // ------------------------------------------------------------------------------------------------

    private void hammeringAndItemsBackToBlocks() {
        for (DeferredHolder<Block, ? extends Block> holder : ModBlocks.BLOCKS.getEntries()) {
            String blockName = holder.getId().getPath();
            // replace the last "block" only: block_color_indicator_block_red -> block_color_indicator_item_red
            int at = blockName.lastIndexOf("block");
            if (at < 0) continue; // slabs, stairs, doors...
            String itemName = blockName.substring(0, at) + "item" + blockName.substring(at + "block".length());
            if (!hasItem(itemName) || item(itemName) instanceof BlockItem) continue;

            shapeless("hammering/" + itemName, itemName, 6, "#indicator_hammer_variants", blockName);

            // towards/away items are used for the mixed recipes below instead
            if (!blockName.equals("directional_indicator_block_towards") && !blockName.equals("directional_indicator_block_away")) {
                shapeless("items_back_to_blocks/" + blockName, blockName, 1, repeat(itemName, 6));
            }
        }

        String i = "directional_indicator_item_";
        String b = "directional_indicator_block_";

        // The decorative direction blocks hammer into towards/away items
        shapeless("hammering/directional_decor_indicated", i + "towards", 6, "#indicator_hammer_variants", "indicated_direction_decorative_block");
        shapeless("hammering/directional_decor_opposite", i + "away", 6, "#indicator_hammer_variants", "opposite_direction_decorative_block");

        // Mixed directional items. "towards"/"away" items turn into the decorative blocks.
        String dir = "items_back_to_blocks/directional/";
        shapeless(dir + "ibtb_directional_decor_ind", "indicated_direction_decorative_block", 1, repeat(i + "towards", 6));
        shapeless(dir + "ibtb_directional_decor_opp", "opposite_direction_decorative_block", 1, repeat(i + "away", 6));
        for (String arrow : List.of("up", "down", "left", "right")) {
            shapeless(dir + "ibtb_directional_" + arrow + "2", b + arrow, 1,
                    append(repeat(i + arrow, 4), i + "away", i + "towards"));
        }
        shapeless(dir + "ibtb_directional_away1", b + "away", 1,
                append(repeat(i + "up", 3), i + "down", i + "away", i + "towards"));
        shapeless(dir + "ibtb_directional_towards1", b + "towards", 1,
                append(repeat(i + "down", 3), i + "up", i + "away", i + "towards"));
    }

    // ================================================================================================
    // Helpers
    // ================================================================================================

    private void shapeless(String id, String result, int count, Object... ingredients) {
        ShapelessRecipeBuilder builder = ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, resolveItem(result), count);
        for (Object ingredient : ingredients) {
            builder.requires(ingredient(ingredient));
        }
        builder.unlockedBy(criterionName(ingredients[0]), criterion(ingredients[0]))
                .save(output, modLoc(id));
    }

    private void shaped(String id, String result, int count, String[] pattern, Object... keys) {
        shaped(RecipeCategory.MISC, id, result, count, pattern, keys);
    }

    /** keys alternate: symbol, ingredient, symbol, ingredient... */
    private void shaped(RecipeCategory category, String id, String result, int count, String[] pattern, Object... keys) {
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(category, resolveItem(result), count);
        for (String row : pattern) {
            builder.pattern(row);
        }
        for (int k = 0; k < keys.length; k += 2) {
            builder.define((Character) keys[k], ingredient(keys[k + 1]));
        }
        builder.unlockedBy(criterionName(keys[1]), criterion(keys[1]))
                .save(output, modLoc(id));
    }

    private void smelting(String id, String input, String result, int cookingTime) {
        SimpleCookingRecipeBuilder.smelting(ingredient(input), RecipeCategory.MISC, resolveItem(result), 0.0F, cookingTime)
                .unlockedBy(criterionName(input), criterion(input))
                .save(output, modLoc(id));
    }

    private void smoking(String id, String input, String result, int cookingTime) {
        SimpleCookingRecipeBuilder.smoking(ingredient(input), RecipeCategory.MISC, resolveItem(result), 0.0F, cookingTime)
                .unlockedBy(criterionName(input), criterion(input))
                .save(output, modLoc(id));
    }

    /** "Any one of these" ingredient. */
    private static ItemLike[] any(String... names) {
        ItemLike[] items = new ItemLike[names.length];
        for (int n = 0; n < names.length; n++) items[n] = resolveItem(names[n]);
        return items;
    }

    private static Ingredient ingredient(Object o) {
        if (o instanceof Ingredient ing) return ing;
        if (o instanceof ItemLike[] items) return Ingredient.of(items);
        if (o instanceof ItemLike item) return Ingredient.of(item);
        if (o instanceof String s) {
            return s.startsWith("#") ? Ingredient.of(resolveTag(s)) : Ingredient.of(resolveItem(s));
        }
        throw new IllegalArgumentException("Datagen: can't turn " + o + " into an ingredient");
    }

    private static Criterion<?> criterion(Object o) {
        if (o instanceof ItemLike[] items) return has(items[0]);
        if (o instanceof ItemLike item) return has(item);
        if (o instanceof String s) return s.startsWith("#") ? has(resolveTag(s)) : has(resolveItem(s));
        throw new IllegalArgumentException("Datagen: no unlock criterion for " + o);
    }

    private static String criterionName(Object o) {
        if (o instanceof ItemLike[] items) return getHasName(items[0]);
        if (o instanceof String s && s.startsWith("#")) return "has_" + resolveTag(s).location().getPath().replace('/', '_');
        if (o instanceof String s) return getHasName(resolveItem(s));
        return "has_item";
    }

    /** "name" -> ancindicators:name, "minecraft:name" -> vanilla */
    private static Item resolveItem(String name) {
        if (name.contains(":")) {
            ResourceLocation id = ResourceLocation.parse(name);
            if (!BuiltInRegistries.ITEM.containsKey(id)) throw new IllegalArgumentException("Datagen: unknown item " + id);
            return BuiltInRegistries.ITEM.get(id);
        }
        return item(name);
    }

    /** "#name" -> #ancindicators:name, "#minecraft:name" -> vanilla tag */
    private static TagKey<Item> resolveTag(String name) {
        String path = name.substring(1);
        return path.contains(":") ? ItemTags.create(ResourceLocation.parse(path)) : itemTag(path);
    }

    /** "alphabetic_indicator_block_a" -> "a", "numeric_indicator_template_block" -> "template" */
    private static String shortName(String name) {
        if (name.contains("template")) return "template";
        return name.substring(name.lastIndexOf('_') + 1);
    }

    private static Object[] repeat(Object o, int times) {
        Object[] out = new Object[times];
        java.util.Arrays.fill(out, o);
        return out;
    }

    private static Object[] append(Object[] first, Object... more) {
        Object[] out = java.util.Arrays.copyOf(first, first.length + more.length);
        System.arraycopy(more, 0, out, first.length, more.length);
        return out;
    }

    private static Object[] prepend(Object first, Object[] rest) {
        Object[] out = new Object[rest.length + 1];
        out[0] = first;
        System.arraycopy(rest, 0, out, 1, rest.length);
        return out;
    }
}
