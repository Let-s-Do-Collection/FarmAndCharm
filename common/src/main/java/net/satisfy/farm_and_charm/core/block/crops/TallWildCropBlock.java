package net.satisfy.farm_and_charm.core.block.crops;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.satisfy.farm_and_charm.platform.PlatformHelper;
import net.satisfy.foundation.block.BonemealableTallFlowerBlock;

public class TallWildCropBlock extends BonemealableTallFlowerBlock {
    public TallWildCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER && random.nextInt(100) < PlatformHelper.getWildCropDropChance()) {
            popResource(level, pos, new ItemStack(this));
        }
    }
}
