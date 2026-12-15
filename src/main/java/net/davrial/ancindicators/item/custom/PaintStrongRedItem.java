
package net.davrial.ancindicators.item.custom;

import net.davrial.ancindicators.procedures.AutomaticUniversalRecoloringProcedure;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.state.BlockState;

import java.util.stream.Stream;

public class PaintStrongRedItem extends Item {
    public PaintStrongRedItem() {
        super(new Properties());
    }

    @Override
    public float getDestroySpeed(ItemStack itemstack, BlockState blockstate) {
        return Stream.of(BlockTags.create(ResourceLocation.parse("tag:all_paintable_blocks"))).anyMatch(blockstate::is) ? 0f : 1;
    }


    @Override
    public int getEnchantmentValue() {
        return 1;
    }



    @Override
    public boolean hasCraftingRemainingItem(ItemStack stack) {
        return true;
    }

    @Override
    public ItemStack getCraftingRemainingItem(ItemStack itemstack) {
        ItemStack retval = new ItemStack(this);
        retval.setDamageValue(itemstack.getDamageValue() + 1);
        if (retval.getDamageValue() >= retval.getMaxDamage()) {
            return ItemStack.EMPTY;
        }
        return retval;
    }

    @Override
    public boolean isRepairable(ItemStack itemstack) {
        return false;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        super.useOn(context);
        AutomaticUniversalRecoloringProcedure.execute(context.getLevel(), context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getPlayer(), context.getItemInHand());
        return InteractionResult.SUCCESS;
    }
}
