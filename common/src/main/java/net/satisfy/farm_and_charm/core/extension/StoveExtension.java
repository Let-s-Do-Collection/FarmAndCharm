package net.satisfy.farm_and_charm.core.extension;

import net.minecraft.server.level.ServerLevel;

public interface StoveExtension extends BlockEntityExtension {
    default boolean blocksDoor() {
        return false;
    }

    default void onStoveRemoved(ServerLevel level) {
    }
}
