package net.satisfy.farm_and_charm.core.extension;

import net.minecraft.world.item.ItemStack;

public interface CookingPotExtension extends BlockEntityExtension {
    default ItemStack modifyResult(ItemStack result, ItemStack finished) {
        return result;
    }

    default void onCooked(ItemStack finished, int count) {
    }
}
