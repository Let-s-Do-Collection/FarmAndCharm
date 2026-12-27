package net.satisfy.farm_and_charm.core.extension;

import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

public final class ExtensionRegistry<B extends BlockEntity, E extends BlockEntityExtension> {
    private final List<Function<? super B, ? extends E>> factories = new CopyOnWriteArrayList<>();

    public void register(Function<? super B, ? extends E> factory) {
        factories.add(factory);
    }

    public List<E> create(B blockEntity) {
        return factories.stream().<E>map(factory -> factory.apply(blockEntity)).toList();
    }
}
