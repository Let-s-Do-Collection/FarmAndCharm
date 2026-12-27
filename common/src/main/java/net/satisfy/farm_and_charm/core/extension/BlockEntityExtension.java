package net.satisfy.farm_and_charm.core.extension;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;

public interface BlockEntityExtension {
    default void tick(ServerLevel level) {
    }

    default void save(CompoundTag tag, HolderLookup.Provider provider) {
    }

    default void load(CompoundTag tag, HolderLookup.Provider provider) {
    }
}
