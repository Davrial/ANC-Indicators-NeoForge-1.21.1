package net.davrial.ancindicators.datagen;

import net.davrial.ancindicators.ANCIndicators;
import net.davrial.ancindicators.block.ModBlocks;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Map;
import java.util.Set;

/**
 * Generates every block's blockstate, block model and block-item model.
 *
 * Rules:
 *  - Normal indicator blocks are cube_all using textures/block/&lt;name without "_block"&gt;.png
 *  - Blocks with a FACING property get one variant per direction, rotated like before (see NOT_ROTATED / FRONT_FACES_PLAYER)
 *    (south = 0, west = 90, north = 180, east = 270).
 *  - The six arrow blocks (up/down/left/right/towards/away) use per-face textures, see DIRECTIONAL_FACES.
 *  - Slabs, stairs, doors, trapdoors and pressure plates use the standard NeoForge helpers.
 */
public class ModBlockStateProvider extends BlockStateProvider {

    /** Texture per face for the directional arrow blocks: down, up, north, south, east, west (short names). */
    private static final Map<String, String[]> DIRECTIONAL_FACES = Map.of(
            "up",      new String[]{"opposite_face", "indicated_face", "up", "up", "up", "up"},
            "down",    new String[]{"indicated_face", "opposite_face", "down", "down", "down", "down"},
            "left",    new String[]{"right", "right", "left", "right", "indicated_face", "opposite_face"},
            "right",   new String[]{"left", "left", "right", "left", "opposite_face", "indicated_face"},
            "towards", new String[]{"down", "up", "indicated_face", "opposite_face", "right", "left"},
            "away",    new String[]{"up", "down", "opposite_face", "indicated_face", "left", "right"});

    /** Blocks whose texture file is named exactly like the block. */
    private static final Map<String, String> TEXTURE_OVERRIDES = Map.of(
            "indicated_direction_decorative_block", "indicated_direction_decorative_block",
            "opposite_direction_decorative_block", "opposite_direction_decorative_block");

    /** Rotatable blocks that still look the same from every side (no y rotation in the blockstate). */
    private static final Set<String> NOT_ROTATED = Set.of(
            "blank_redstone_indicator_block", "redstone_indicator_template_block",
            "blank_light_level_indicator_block", "light_level_indicator_template_block",
            "block_color_indicator_template_block",
            "directional_indicator_block_up", "directional_indicator_block_down");

    /** Arrow blocks whose model's north face is the "front": rotated an extra 180 so it faces the placer. */
    private static final Set<String> FRONT_FACES_PLAYER = Set.of(
            "directional_indicator_block_left", "directional_indicator_block_right",
            "directional_indicator_block_towards", "directional_indicator_block_away");

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ANCIndicators.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        for (DeferredHolder<Block, ? extends Block> holder : ModBlocks.BLOCKS.getEntries()) {
            Block block = holder.get();
            String name = holder.getId().getPath();

            if (block instanceof SlabBlock || block instanceof StairBlock || block instanceof DoorBlock
                    || block instanceof TrapDoorBlock || block instanceof PressurePlateBlock) {
                continue; // decorative blocks are handled below
            }

            ModelFile model = indicatorModel(name);
            if (block.defaultBlockState().hasProperty(HorizontalDirectionalBlock.FACING) && !NOT_ROTATED.contains(name)) {
                int offset = FRONT_FACES_PLAYER.contains(name) ? 180 : 0;
                getVariantBuilder(block).forAllStates(state -> ConfiguredModel.builder()
                        .modelFile(model)
                        .rotationY((rotationFor(state) + offset) % 360)
                        .build());
            } else {
                simpleBlock(block, model);
            }
            simpleBlockItem(block, model);
        }

        decorativeSet("indicator", "blank_indicator");
        decorativeSet("darkened_indicator", "darkened_blank_indicator");
    }

    private ModelFile indicatorModel(String name) {
        String prefix = "directional_indicator_block_";
        if (name.startsWith(prefix) && DIRECTIONAL_FACES.containsKey(name.substring(prefix.length()))) {
            String[] f = DIRECTIONAL_FACES.get(name.substring(prefix.length()));
            return models().cube(name,
                            dirTex(f[0]), dirTex(f[1]), dirTex(f[2]), dirTex(f[3]), dirTex(f[4]), dirTex(f[5]))
                    .texture("particle", dirTex(f[0]));
        }
        String texture = TEXTURE_OVERRIDES.getOrDefault(name, name.replace("_block", ""));
        return models().cubeAll(name, modLoc("block/" + texture));
    }

    private ResourceLocation dirTex(String shortName) {
        return modLoc("block/directional_indicator_" + shortName);
    }

    private static int rotationFor(BlockState state) {
        Direction facing = state.getValue(HorizontalDirectionalBlock.FACING);
        return (int) facing.toYRot(); // south 0, west 90, north 180, east 270
    }

    /** Slab, stairs, door, trapdoor and pressure plate for one color ("indicator" or "darkened_indicator"). */
    private void decorativeSet(String prefix, String baseTexture) {
        ResourceLocation base = modLoc("block/" + baseTexture);

        SlabBlock slab = (SlabBlock) DatagenHelper.block(prefix + "_slab");
        ResourceLocation slabSide = modLoc("block/" + prefix + "_slab");
        ModelFile slabBottom = models().slab(prefix + "_slab", slabSide, base, base);
        ModelFile slabTop = models().slabTop(prefix + "_slab_top", slabSide, base, base);
        ModelFile slabFull = models().cubeBottomTop(prefix + "_slab_full", slabSide, base, base);
        slabBlock(slab, slabBottom, slabTop, slabFull);
        simpleBlockItem(slab, slabBottom);

        StairBlock stairs = (StairBlock) DatagenHelper.block(prefix + "_stairs");
        stairsBlock(stairs, base);
        simpleBlockItem(stairs, new ModelFile.UncheckedModelFile(modLoc("block/" + prefix + "_stairs")));

        PressurePlateBlock plate = (PressurePlateBlock) DatagenHelper.block(prefix + "_pressure_plate");
        pressurePlateBlock(plate, base);
        simpleBlockItem(plate, new ModelFile.UncheckedModelFile(modLoc("block/" + prefix + "_pressure_plate")));

        TrapDoorBlock trapdoor = (TrapDoorBlock) DatagenHelper.block(prefix + "_trapdoor");
        trapdoorBlockWithRenderType(trapdoor, modLoc("block/" + prefix + "_trapdoor"), true, "cutout");
        simpleBlockItem(trapdoor, new ModelFile.UncheckedModelFile(modLoc("block/" + prefix + "_trapdoor_bottom")));

        DoorBlock door = (DoorBlock) DatagenHelper.block(prefix + "_door");
        doorBlockWithRenderType(door, modLoc("block/" + prefix + "_door_bottom"), modLoc("block/" + prefix + "_door_top"), "cutout");
        itemModels().basicItem(door.asItem()); // flat door icon: textures/item/<prefix>_door.png
    }
}
