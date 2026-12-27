package net.satisfy.farm_and_charm.core.item;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.satisfy.farm_and_charm.core.block.RopeBlock;
import net.satisfy.farm_and_charm.core.registry.ObjectRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import net.satisfy.foundation.block.mimic.MimicBlockEntity;

public class RopeItem extends BlockItem {
    public RopeItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext ctx) {
        Level level = ctx.getLevel();
        BlockPos pos = ctx.getClickedPos();
        BlockState clicked = level.getBlockState(pos);

        if (clicked.getBlock() instanceof FenceBlock) {
            if (!level.isClientSide) {
                BlockState knot = ObjectRegistry.ROPE_KNOT.get().defaultBlockState();
                if (level.setBlock(pos, knot, 3)) {
                    level.playSound(ctx.getPlayer(), pos, SoundEvents.LEASH_KNOT_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
                    if (level.getBlockEntity(pos) instanceof MimicBlockEntity be) {
                        be.setMimicState(clicked);
                    }
                    if (!Objects.requireNonNull(ctx.getPlayer()).getAbilities().instabuild) {
                        ctx.getItemInHand().shrink(1);
                    }
                }
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return super.useOn(ctx);
    }

    @Override
    public @NotNull InteractionResult place(BlockPlaceContext ctx) {
        InteractionResult result = super.place(ctx);
        if (result.consumesAction() && !ctx.getLevel().isClientSide && !ctx.isSecondaryUseActive() && getBlock() instanceof RopeBlock rope) {
            rope.hangDown(ctx.getLevel(), ctx.getClickedPos(), ctx.getPlayer(), ctx.getItemInHand());
        }
        return result;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext tooltipContext, List<Component> tooltip, TooltipFlag tooltipFlag) {
        int earthy = 0xFFD966;
        int gold = 0xFFD700;

        if (Screen.hasShiftDown()) {
            for (int i = 0; i < 3; i++) {
                tooltip.add(Component.translatable("tooltip.farm_and_charm.rope.info_" + i)
                        .withStyle(Style.EMPTY.withColor(TextColor.fromRgb(earthy))));
            }
        } else {
            tooltip.add(Component.translatable(
                    "tooltip.farm_and_charm.tooltip_information.hold",
                    Component.literal("[SHIFT]").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(gold)))
            ).withStyle(Style.EMPTY.withColor(TextColor.fromRgb(earthy))));
        }
    }
}
