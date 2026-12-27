package net.satisfy.farm_and_charm.core.util;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.satisfy.foundation.overlay.BlockInfoSync;

import java.util.ArrayList;
import java.util.List;

public record CookingInfo(List<ItemStack> contents, ItemStack output, ItemStack result, ItemStack missingContainer, boolean heated, int time, int maxTime) {
    private static final String KEY = "farm_and_charm_cooking";

    public interface Source {
        CookingInfo getCookingInfo();
    }

    public static void init() {
        BlockInfoSync.registerHandler((level, pos, player, tag) -> {
            if (level.getBlockEntity(pos) instanceof Source source) {
                tag.put(KEY, source.getCookingInfo().save(level.registryAccess()));
            }
        });
    }

    public boolean isEmpty() {
        return this.contents.isEmpty() && this.output.isEmpty();
    }

    public boolean isCooking() {
        return this.heated && this.time > 0;
    }

    private CompoundTag save(HolderLookup.Provider provider) {
        CompoundTag tag = new CompoundTag();
        NonNullList<ItemStack> items = NonNullList.create();
        items.addAll(this.contents);
        tag.put("Contents", ContainerHelper.saveAllItems(new CompoundTag(), items, provider));
        tag.putInt("Size", items.size());
        tag.put("Output", this.output.saveOptional(provider));
        tag.put("Result", this.result.saveOptional(provider));
        tag.put("MissingContainer", this.missingContainer.saveOptional(provider));
        tag.putBoolean("Heated", this.heated);
        tag.putInt("Time", this.time);
        tag.putInt("MaxTime", this.maxTime);
        return tag;
    }

    public static CookingInfo load(CompoundTag data, HolderLookup.Provider provider) {
        CompoundTag tag = data.getCompound(KEY);
        NonNullList<ItemStack> items = NonNullList.withSize(tag.getInt("Size"), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag.getCompound("Contents"), items, provider);
        return new CookingInfo(new ArrayList<>(items),
                ItemStack.parseOptional(provider, tag.getCompound("Output")),
                ItemStack.parseOptional(provider, tag.getCompound("Result")),
                ItemStack.parseOptional(provider, tag.getCompound("MissingContainer")),
                tag.getBoolean("Heated"), tag.getInt("Time"), tag.getInt("MaxTime"));
    }
}
