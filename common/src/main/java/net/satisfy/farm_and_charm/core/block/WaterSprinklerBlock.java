package net.satisfy.farm_and_charm.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.satisfy.foundation.registry.FoundationParticles;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.satisfy.farm_and_charm.core.block.crops.ClimbingCropBlock;
import net.satisfy.farm_and_charm.core.block.entity.WaterSprinklerBlockEntity;
import net.satisfy.farm_and_charm.core.registry.EntityTypeRegistry;
import net.satisfy.farm_and_charm.core.registry.SoundEventRegistry;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import net.satisfy.farm_and_charm.platform.PlatformHelper;

public class WaterSprinklerBlock extends BaseEntityBlock {
    public static final MapCodec<WaterSprinklerBlock> CODEC = simpleCodec(WaterSprinklerBlock::new);
    private static final int GROWTH_ATTEMPTS = 3;
    private static final VoxelShape SHAPE = Block.box(1.0, 0.0, 1.0, 15.0, 12.0, 15.0);

    public static final EnumProperty<SprinklerPressure> PRESSURE = EnumProperty.create("pressure", SprinklerPressure.class);

    public WaterSprinklerBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(PRESSURE, SprinklerPressure.STEADY));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PRESSURE);
    }

    @Override
    protected @NotNull InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) {
            level.setBlock(pos, state.cycle(PRESSURE), Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.LEVER_CLICK, SoundSource.BLOCKS, 0.4F, 1.2F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected @NotNull MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter world, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return SHAPE;
    }

    @Override
    public void onPlace(@NotNull BlockState state, Level world, @NotNull BlockPos pos, @NotNull BlockState oldState, boolean isMoving) {
        if (!world.isClientSide) world.scheduleTick(pos, this, 1);
    }

    @Override
    public void animateTick(@NotNull BlockState state, Level world, @NotNull BlockPos pos, @NotNull RandomSource random) {
        if (!world.isRaining() && !world.isThundering() && !world.hasNeighborSignal(pos)) {
            if (world.isClientSide) {
                BlockEntity be = world.getBlockEntity(pos);
                if (be instanceof WaterSprinklerBlockEntity sprinkler) {
                    float angle = sprinkler.getRotationAngle();
                    boolean high = state.getValue(PRESSURE) == SprinklerPressure.HIGH;
                    double x = pos.getX() + 0.5;
                    double y = pos.getY() + 1.0;
                    double z = pos.getZ() + 0.5;
                    double velocity = high ? 0.3 : 0.2;
                    double reach = high ? 4.5 : 3;
                    double startOffset = 0.5;
                    for (int i = 0; i < 4; ++i) {
                        double a = Math.toRadians(angle + 90 * i);
                        double cos = Math.cos(a);
                        double sin = Math.sin(a);
                        double dx = cos * velocity;
                        double dz = sin * velocity;
                        double startX = x + cos * startOffset;
                        double startZ = z + sin * startOffset;
                        for (double len = 0; len < reach; len += 0.5) {
                            double cx = startX + dx * len;
                            double cz = startZ + dz * len;
                            world.addParticle(FoundationParticles.WATER_SPLASH.get(), cx, y, cz, dx, 0.0D, dz);
                        }
                    }
                }
            }
        }
    }

    @Override
    public void tick(@NotNull BlockState state, ServerLevel world, BlockPos pos, @NotNull RandomSource random) {
        if (world.hasNeighborSignal(pos)) {
            world.scheduleTick(pos, this, 20);
            return;
        }
        SprinklerPressure pressure = state.getValue(PRESSURE);
        int range = pressure.getRange(PlatformHelper.getWaterSprinklerRange());
        BlockPos.betweenClosed(pos.offset(-range, -1, -range), pos.offset(range, 1, range)).forEach(p -> {
            BlockState blockState = world.getBlockState(p);
            if (blockState.getBlock() instanceof FarmBlock && blockState.hasProperty(BlockStateProperties.MOISTURE)) {
                world.setBlock(p, blockState.setValue(BlockStateProperties.MOISTURE, 7), 2);
            }
            if (blockState.is(Blocks.FIRE)) {
                world.removeBlock(p, false);
                world.playSound(null, p, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 2.6F + (random.nextFloat() - random.nextFloat()) * 0.8F);
            }
            if ((blockState.is(Blocks.CAMPFIRE) || blockState.is(Blocks.SOUL_CAMPFIRE)) && blockState.getValue(CampfireBlock.LIT)) {
                world.setBlock(p, blockState.setValue(CampfireBlock.LIT, false), 3);
                world.playSound(null, p, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 1.0F);
            }
            if (blockState.getBlock() instanceof CandleBlock && blockState.getValue(CandleBlock.LIT)) {
                world.setBlock(p, blockState.setValue(CandleBlock.LIT, false), 3);
                world.playSound(null, p, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 1.0F);
            }
        });
        if (pressure == SprinklerPressure.PULSING) {
            growRandomCrops(world, pos, range, random);
        }
        world.playSound(null, pos, SoundEventRegistry.WATER_SPRINKLER.get(), SoundSource.BLOCKS, 0.25F, 0.75F);
        world.scheduleTick(pos, this, 20);
    }

    private static void growRandomCrops(ServerLevel world, BlockPos pos, int range, RandomSource random) {
        for (int i = 0; i < GROWTH_ATTEMPTS; i++) {
            int x = random.nextInt(range * 2 + 1) - range;
            int z = random.nextInt(range * 2 + 1) - range;
            for (int y = -1; y <= 1; y++) {
                BlockPos cropPos = pos.offset(x, y, z);
                BlockState crop = world.getBlockState(cropPos);
                if (crop.getBlock() instanceof CropBlock || crop.getBlock() instanceof ClimbingCropBlock) {
                    crop.randomTick(world, cropPos, random);
                    break;
                }
            }
        }
    }

    public static boolean isRunning(LevelReader level, BlockPos pos) {
        return level.getBlockState(pos).getBlock() instanceof WaterSprinklerBlock && !level.hasNeighborSignal(pos);
    }

    public static boolean isWatered(LevelReader level, BlockPos pos) {
        int baseRange = PlatformHelper.getWaterSprinklerRange();
        int maxRange = SprinklerPressure.HIGH.getRange(baseRange);
        for (BlockPos sprinklerPos : BlockPos.betweenClosed(pos.offset(-maxRange, -1, -maxRange), pos.offset(maxRange, 1, maxRange))) {
            BlockState state = level.getBlockState(sprinklerPos);
            if (!(state.getBlock() instanceof WaterSprinklerBlock)) continue;
            int distance = Math.max(Math.abs(sprinklerPos.getX() - pos.getX()), Math.abs(sprinklerPos.getZ() - pos.getZ()));
            if (distance <= state.getValue(PRESSURE).getRange(baseRange) && !level.hasNeighborSignal(sprinklerPos)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new WaterSprinklerBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
        return level.isClientSide ? createTickerHelper(type, EntityTypeRegistry.SPRINKLER_BLOCK_ENTITY.get(), WaterSprinklerBlockEntity::clientTick) : null;
    }

    @Override
    public @NotNull RenderShape getRenderShape(@NotNull BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext tooltipContext, List<Component> tooltip, TooltipFlag tooltipFlag) {
        int earthy = 0xFFD966;
        int gold = 0xFFD700;

        if (Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.farm_and_charm.water_sprinkler.info_0")
                    .withStyle(Style.EMPTY.withColor(TextColor.fromRgb(earthy))));
        } else {
            tooltip.add(Component.translatable(
                    "tooltip.farm_and_charm.tooltip_information.hold",
                    Component.literal("[SHIFT]").withStyle(Style.EMPTY.withColor(TextColor.fromRgb(gold)))
            ).withStyle(Style.EMPTY.withColor(TextColor.fromRgb(earthy))));
        }
    }
}
