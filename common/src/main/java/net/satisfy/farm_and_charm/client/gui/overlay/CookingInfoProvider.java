package net.satisfy.farm_and_charm.client.gui.overlay;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.satisfy.farm_and_charm.core.util.CookingInfo;
import net.satisfy.foundation.overlay.BlockInfoProvider;
import net.satisfy.foundation.overlay.BlockInfoSync;
import net.satisfy.foundation.overlay.InfoSection;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class CookingInfoProvider implements BlockInfoProvider {
    private final Class<? extends BlockEntity> type;
    private final BooleanSupplier enabled;
    private final String contentKey;
    private final String cookingKey;
    private CompoundTag lastData;
    private CookingInfo lastInfo;

    public CookingInfoProvider(Class<? extends BlockEntity> type, BooleanSupplier enabled, String contentKey, String cookingKey) {
        this.type = type;
        this.enabled = enabled;
        this.contentKey = contentKey;
        this.cookingKey = cookingKey;
    }

    @Override
    public List<InfoSection> describe(Level level, BlockPos pos, BlockState state, @Nullable BlockHitResult hit) {
        if (InfoTooltips.isHidden(this.enabled.getAsBoolean()) || !this.type.isInstance(level.getBlockEntity(pos))) {
            return List.of();
        }
        CompoundTag data = BlockInfoSync.poll(level, pos);
        if (data != this.lastData) {
            this.lastData = data;
            this.lastInfo = CookingInfo.load(data, level.registryAccess());
        }
        CookingInfo info = this.lastInfo;
        if (info.isEmpty()) {
            return List.of();
        }
        List<InfoSection> sections = new ArrayList<>();
        if (!info.contents().isEmpty()) {
            addState(sections, info);
            sections.add(InfoSection.icons(Component.translatable(this.contentKey), info.contents(), InfoSection.ROW_COLUMNS).withDecorations());
        }
        if (!info.output().isEmpty()) {
            sections.add(InfoSection.icons(Component.translatable("hud.farm_and_charm.ready").withStyle(ChatFormatting.GREEN), List.of(info.output()), InfoSection.ROW_COLUMNS).withDecorations());
        } else if (!info.result().isEmpty()) {
            sections.add(InfoSection.icons(Component.translatable("hud.farm_and_charm.result").withStyle(ChatFormatting.GREEN), List.of(info.result()), InfoSection.ROW_COLUMNS).withDecorations());
        }
        sections.add(InfoSection.title(Component.translatable("hud.farm_and_charm.open_hint").withStyle(ChatFormatting.GRAY)));
        return sections;
    }

    private void addState(List<InfoSection> sections, CookingInfo info) {
        if (!info.heated()) {
            sections.add(InfoSection.title(Component.translatable("hud.farm_and_charm.needs_heat").withStyle(ChatFormatting.GOLD)));
        } else if (!info.missingContainer().isEmpty()) {
            sections.add(InfoSection.icons(Component.translatable("hud.farm_and_charm.needs", info.missingContainer().getHoverName()).withStyle(ChatFormatting.GOLD), List.of(info.missingContainer()), InfoSection.ROW_COLUMNS));
        } else if (info.isCooking()) {
            int seconds = Mth.positiveCeilDiv(Math.max(0, info.maxTime() - info.time()), 20);
            sections.add(InfoSection.lines(Component.translatable(this.cookingKey).withStyle(ChatFormatting.YELLOW), List.of(Component.translatable("hud.farm_and_charm.grill_time", seconds).withStyle(ChatFormatting.GRAY))));
        } else if (info.result().isEmpty()) {
            sections.add(InfoSection.title(Component.translatable("hud.farm_and_charm.no_recipe").withStyle(ChatFormatting.RED)));
        }
    }
}
