package net.satisfy.farm_and_charm.client.gui.overlay;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.satisfy.farm_and_charm.core.block.StoveBlock;
import net.satisfy.farm_and_charm.core.block.entity.StoveBlockEntity;
import net.satisfy.farm_and_charm.platform.PlatformHelper;
import net.satisfy.foundation.overlay.BlockInfoProvider;
import net.satisfy.foundation.overlay.InfoSection;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class StoveInfoProvider implements BlockInfoProvider {
    @Override
    public List<InfoSection> describe(Level level, BlockPos pos, BlockState state, @Nullable BlockHitResult hit) {
        if (InfoTooltips.isHidden(PlatformHelper.showStoveInfo()) || hit == null) {
            return List.of();
        }
        if (hit.getDirection() != Direction.UP) {
            return describeDoor(level, pos, state, hit);
        }
        if (!(level.getBlockEntity(pos) instanceof StoveBlockEntity stove) || !stove.isGrillFree()) {
            return List.of();
        }
        int slot = StoveBlockEntity.grillSlotAt(hit.getLocation(), pos);
        ItemStack stack = stove.getGrillItem(slot);
        if (stack.isEmpty()) {
            return List.of();
        }
        boolean done = stove.isGrillDone(slot);
        Component status;
        if (done) {
            status = Component.translatable("hud.farm_and_charm.grill_done").withStyle(ChatFormatting.GREEN);
        } else if (!stove.isLit()) {
            status = Component.translatable("hud.farm_and_charm.grill_cold").withStyle(ChatFormatting.GOLD);
        } else {
            int seconds = Mth.positiveCeilDiv(Math.max(0, stove.getGrillTotal(slot) - stove.getGrillProgress(slot)), 20);
            status = Component.translatable("hud.farm_and_charm.grill_time", seconds).withStyle(ChatFormatting.YELLOW);
        }
        return List.of(
                InfoSection.rows(Component.translatable("hud.farm_and_charm.grill"), List.of(InfoSection.Row.item(stack, stack.getHoverName().copy().append(" ").append(status)))),
                InfoSection.title(Component.translatable(done ? "hud.farm_and_charm.grill_hint_done" : "hud.farm_and_charm.grill_hint").withStyle(ChatFormatting.GRAY))
        );
    }

    private static List<InfoSection> describeDoor(Level level, BlockPos pos, BlockState state, BlockHitResult hit) {
        Player player = Minecraft.getInstance().player;
        if (player == null || !(state.getBlock() instanceof StoveBlock) || !StoveBlock.canToggleDoor(level, pos, state, player, hit)) {
            return List.of();
        }
        return List.of(InfoSection.title(Component.translatable(state.getValue(StoveBlock.OPEN) ? "hud.farm_and_charm.stove_close_hint" : "hud.farm_and_charm.stove_open_hint").withStyle(ChatFormatting.GRAY)));
    }
}
