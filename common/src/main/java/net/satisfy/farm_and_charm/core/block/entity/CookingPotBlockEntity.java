package net.satisfy.farm_and_charm.core.block.entity;

import net.satisfy.farm_and_charm.core.extension.CookingPotExtension;
import net.satisfy.farm_and_charm.core.extension.ExtensionRegistry;
import net.satisfy.farm_and_charm.core.util.StoredExperience;
import net.satisfy.foundation.menu.ExperienceSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.satisfy.farm_and_charm.client.gui.handler.CookingPotGuiHandler;
import net.satisfy.farm_and_charm.core.block.CookingPotBlock;
import net.satisfy.foundation.food.IngredientEffectCarrier;
import net.satisfy.foundation.food.IngredientEffects;
import net.satisfy.farm_and_charm.core.recipe.CookingPotRecipe;
import net.satisfy.foundation.recipe.RecipeUnlockManager;
import net.satisfy.farm_and_charm.core.registry.EntityTypeRegistry;
import net.satisfy.farm_and_charm.core.registry.RecipeTypeRegistry;
import net.satisfy.farm_and_charm.core.util.GeneralUtil;
import net.satisfy.foundation.util.ImplementedInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class CookingPotBlockEntity extends BlockEntity implements BlockEntityTicker<CookingPotBlockEntity>, ImplementedInventory, MenuProvider, ExperienceSource, Container {
    public static final ExtensionRegistry<CookingPotBlockEntity, CookingPotExtension> EXTENSIONS = new ExtensionRegistry<>();
    private static final int FIRST_INGREDIENT_SLOT = 0;
    private static final int LAST_INGREDIENT_SLOT = 5;
    private static final int CONTAINER_SLOT = 6;
    private static final int OUTPUT_SLOT = 7;
    private static final int MAX_CAPACITY = 8;
    private final NonNullList<ItemStack> inventory = NonNullList.withSize(MAX_CAPACITY, ItemStack.EMPTY);
    private int cookingTime;
    private int cookingTimeTotal = CookingPotRecipe.DEFAULT_COOKING_TIME;
    private final StoredExperience experience = new StoredExperience();
    private boolean isBeingBurned;
    private UUID ownerUuid;
    private final List<CookingPotExtension> extensions = EXTENSIONS.create(this);
    private final ContainerData delegate = new ContainerData() {
        public int get(int index) {
            return switch (index) {
                case 0 -> cookingTime;
                case 1 -> isBeingBurned ? 1 : 0;
                case 2 -> cookingTimeTotal;
                default -> 0;
            };
        }

        public void set(int index, int value) {
            switch (index) {
                case 0 -> cookingTime = value;
                case 1 -> isBeingBurned = value != 0;
                case 2 -> cookingTimeTotal = value;
            }
        }

        public int getCount() {
            return 3;
        }
    };

    public CookingPotBlockEntity(BlockPos pos, BlockState state) {
        this(EntityTypeRegistry.COOKING_POT_BLOCK_ENTITY.get(), pos, state);
    }

    protected CookingPotBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Nullable
    public <T extends CookingPotExtension> T getExtension(Class<T> type) {
        for (CookingPotExtension extension : extensions) {
            if (type.isInstance(extension)) {
                return type.cast(extension);
            }
        }
        return null;
    }

    protected BooleanProperty getLitProperty() {
        return CookingPotBlock.LIT;
    }

    protected BooleanProperty getCookingProperty() {
        return CookingPotBlock.COOKING;
    }

    public static int getMaxCookingTime() {
        return CookingPotRecipe.DEFAULT_COOKING_TIME;
    }

    @Override
    public int @NotNull [] getSlotsForFace(Direction side) {
        return switch (side) {
            case UP -> new int[]{0, 1, 2, 3, 4, 5};
            case DOWN -> new int[]{OUTPUT_SLOT};
            default -> new int[]{CONTAINER_SLOT};
        };
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, ItemStack stack, @Nullable Direction side) {
        return slot != OUTPUT_SLOT;
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) {
        return slot == OUTPUT_SLOT;
    }

    @Override
    public void dropExperience(ServerLevel level, Vec3 pos) {
        experience.award(level, pos);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        NonNullList<ItemStack> loaded = NonNullList.withSize(MAX_CAPACITY, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, loaded, provider);
        for (int i = 0; i < MAX_CAPACITY; i++) {
            this.inventory.set(i, loaded.get(i));
        }
        cookingTime = tag.getInt("CookingTime");
        cookingTimeTotal = tag.contains("CookingTimeTotal") ? tag.getInt("CookingTimeTotal") : CookingPotRecipe.DEFAULT_COOKING_TIME;
        experience.load(tag);
        if (tag.hasUUID("OwnerUUID")) {
            ownerUuid = tag.getUUID("OwnerUUID");
        }
        extensions.forEach(extension -> extension.load(tag, provider));
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        ContainerHelper.saveAllItems(tag, inventory, provider);
        tag.putInt("CookingTime", cookingTime);
        tag.putInt("CookingTimeTotal", cookingTimeTotal);
        experience.save(tag);
        if (ownerUuid != null) {
            tag.putUUID("OwnerUUID", ownerUuid);
        }
        extensions.forEach(extension -> extension.save(tag, provider));
    }

    public void syncExtensions() {
        setChanged();
        if (level != null) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return extensions.isEmpty() ? super.getUpdatePacket() : ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.Provider provider) {
        CompoundTag tag = super.getUpdateTag(provider);
        extensions.forEach(extension -> extension.save(tag, provider));
        return tag;
    }

    public boolean isBeingBurned() {
        if (level == null) throw new IllegalStateException("Null world not allowed");
        return GeneralUtil.isHeatSource(level.getBlockState(worldPosition.below()));
    }

    private boolean canCraft(Recipe<?> recipe, RegistryAccess access) {
        if (recipe == null || recipe.getResultItem(access).isEmpty()) return false;
        if (recipe instanceof CookingPotRecipe cookingRecipe) {
            if (cookingRecipe.isContainerRequired()) {
                ItemStack containerSlotStack = getItem(CONTAINER_SLOT);
                if (!containerSlotStack.is(cookingRecipe.getContainerItem().getItem())) return false;
            }
            ItemStack outputSlotStack = getItem(OUTPUT_SLOT);
            ItemStack expected = generateOutputItem(recipe, access);
            return outputSlotStack.isEmpty() || ItemStack.isSameItemSameComponents(outputSlotStack, expected) && outputSlotStack.getCount() < outputSlotStack.getMaxStackSize();
        }
        return false;
    }

    protected int getExtraOutputCount(ItemStack output) {
        return 0;
    }

    @Nullable
    protected Player getOwner() {
        if (ownerUuid == null || level == null || level.getServer() == null) return null;
        return level.getServer().getPlayerList().getPlayer(ownerUuid);
    }

    private void craft(Recipe<?> recipe, RegistryAccess access) {
        if (!canCraft(recipe, access)) return;

        ItemStack recipeOutput = generateOutputItem(recipe, access);
        ItemStack outputSlotStack = getItem(OUTPUT_SLOT);
        int room = recipeOutput.getMaxStackSize() - outputSlotStack.getCount() - recipeOutput.getCount();
        recipeOutput.grow(Math.max(0, Math.min(getExtraOutputCount(recipeOutput), room)));
        int cooked = recipeOutput.getCount();

        if (outputSlotStack.isEmpty()) {
            setItem(OUTPUT_SLOT, recipeOutput);
        } else {
            outputSlotStack.grow(recipeOutput.getCount());
        }

        if (recipe instanceof CookingPotRecipe cookingPotRecipe) {
            experience.add(cookingPotRecipe.getExperience());
        }

        recipe.getIngredients().forEach(ingredient -> {
            for (int slot = FIRST_INGREDIENT_SLOT; slot <= LAST_INGREDIENT_SLOT; slot++) {
                ItemStack stack = getItem(slot);
                if (stack.isEmpty()) continue;
                if (!ingredient.test(stack)) continue;

                ItemStack remainderStack = stack.getItem().hasCraftingRemainingItem() ? new ItemStack(Objects.requireNonNull(stack.getItem().getCraftingRemainingItem())) : ItemStack.EMPTY;
                stack.shrink(1);

                if (!remainderStack.isEmpty()) {
                    if (stack.isEmpty()) {
                        setItem(slot, remainderStack);
                    } else {
                        boolean inserted = tryInsertRemainder(remainderStack);
                        if (!inserted) {
                            if (level != null) {
                                Block.popResource(level, worldPosition, remainderStack);
                            }
                        }
                    }
                }
                break;
            }
        });

        if (recipe instanceof CookingPotRecipe cookingRecipe && cookingRecipe.isContainerRequired()) {
            ItemStack containerSlotStack = getItem(CONTAINER_SLOT);
            if (!containerSlotStack.isEmpty()) {
                ItemStack containerRemainder = containerSlotStack.getItem().hasCraftingRemainingItem()
                        ? new ItemStack(Objects.requireNonNull(containerSlotStack.getItem().getCraftingRemainingItem()))
                        : ItemStack.EMPTY;

                containerSlotStack.shrink(1);

                if (!containerRemainder.isEmpty()) {
                    if (containerSlotStack.isEmpty()) {
                        setItem(CONTAINER_SLOT, containerRemainder);
                    } else {
                        boolean inserted = tryInsertRemainder(containerRemainder);
                        if (!inserted) {
                            if (level != null) {
                                Block.popResource(level, worldPosition, containerRemainder);
                            }
                        }
                    }
                }
            }
        }

        extensions.forEach(extension -> extension.onCooked(getItem(OUTPUT_SLOT), cooked));
        setChanged();
    }

    private boolean tryInsertRemainder(ItemStack remainderStack) {
        if (remainderStack.isEmpty()) return true;

        for (int slot = FIRST_INGREDIENT_SLOT; slot <= LAST_INGREDIENT_SLOT; slot++) {
            ItemStack existingStack = getItem(slot);
            if (existingStack.isEmpty()) {
                setItem(slot, remainderStack);
                return true;
            }
            if (ItemStack.isSameItemSameComponents(existingStack, remainderStack) && existingStack.getCount() < existingStack.getMaxStackSize()) {
                int transferableAmount = Math.min(remainderStack.getCount(), existingStack.getMaxStackSize() - existingStack.getCount());
                if (transferableAmount > 0) {
                    existingStack.grow(transferableAmount);
                    remainderStack.shrink(transferableAmount);
                    if (remainderStack.isEmpty()) {
                        setChanged();
                        return true;
                    }
                }
            }
        }

        ItemStack containerSlotStack = getItem(CONTAINER_SLOT);
        if (containerSlotStack.isEmpty()) {
            setItem(CONTAINER_SLOT, remainderStack);
            return true;
        }
        if (ItemStack.isSameItemSameComponents(containerSlotStack, remainderStack) && containerSlotStack.getCount() < containerSlotStack.getMaxStackSize()) {
            int transferableAmount = Math.min(remainderStack.getCount(), containerSlotStack.getMaxStackSize() - containerSlotStack.getCount());
            if (transferableAmount > 0) {
                containerSlotStack.grow(transferableAmount);
                remainderStack.shrink(transferableAmount);
                setChanged();
                return remainderStack.isEmpty();
            }
        }

        return remainderStack.isEmpty();
    }

    private ItemStack generateOutputItem(Recipe<?> recipe, RegistryAccess access) {
        ItemStack outputStack = recipe.getResultItem(access).copy();
        if (outputStack.getItem() instanceof IngredientEffectCarrier) {
            for (MobEffectInstance inst : IngredientEffects.collectMergedSortedEffects(this, FIRST_INGREDIENT_SLOT, LAST_INGREDIENT_SLOT)) {
                IngredientEffects.addEffect(outputStack, new Pair<>(inst, 1.0f));
            }
        }
        for (CookingPotExtension extension : extensions) {
            outputStack = extension.modifyResult(outputStack, getItem(OUTPUT_SLOT));
        }
        return outputStack;
    }

    public boolean hasOutputItem() {
        return !getItem(OUTPUT_SLOT).isEmpty();
    }

    public void tick(Level world, BlockPos pos, BlockState state, CookingPotBlockEntity blockEntity) {
        if (!(world instanceof ServerLevel serverLevel)) return;
        extensions.forEach(extension -> extension.tick(serverLevel));
        boolean wasBeingBurned = isBeingBurned;
        isBeingBurned = isBeingBurned();
        if (wasBeingBurned != isBeingBurned || state.getValue(getLitProperty()) != isBeingBurned) {
            world.setBlock(pos, state.setValue(getLitProperty(), isBeingBurned), Block.UPDATE_ALL);
        }
        if (!isBeingBurned) {
            BlockState cooled = world.getBlockState(pos);
            if (cooled.getValue(getCookingProperty())) {
                world.setBlock(pos, cooled.setValue(getCookingProperty(), false), Block.UPDATE_ALL);
            }
            return;
        }
        RecipeManager recipeManager = world.getRecipeManager();
        List<RecipeHolder<CookingPotRecipe>> recipes = recipeManager.getAllRecipesFor(RecipeTypeRegistry.COOKING_POT_RECIPE_TYPE.get());
        Optional<CookingPotRecipe> recipe = Optional.ofNullable(getRecipe(recipes, inventory));
        if (recipe.isPresent() && recipe.get() instanceof CookingPotRecipe cookingRecipe) {
            if (cookingRecipe.requiresLearning()) {
                ServerPlayer owner = Objects.requireNonNull(world.getServer()).getPlayerList().getPlayer(ownerUuid);
                if (owner == null || RecipeUnlockManager.isRecipeLocked(owner, BuiltInRegistries.RECIPE_TYPE.getKey(recipe.get().getType()))) {
                    cookingTime = 0;
                    if (state.getValue(getCookingProperty())) {
                        world.setBlock(pos, state.setValue(getCookingProperty(), false), Block.UPDATE_ALL);
                    }
                    return;
                }
            }
        }
        if (level == null) throw new IllegalStateException("Null world not allowed");
        RegistryAccess access = level.registryAccess();
        if (recipe.isPresent() && canCraft(recipe.get(), access)) {
            if (cookingTimeTotal != recipe.get().getCookingTime()) {
                cookingTimeTotal = recipe.get().getCookingTime();
                cookingTime = 0;
            }
            if (++cookingTime >= cookingTimeTotal) {
                cookingTime = 0;
                craft(recipe.get(), access);
            }
            if (!state.getValue(getCookingProperty())) {
                world.setBlock(pos, state.setValue(getCookingProperty(), true), Block.UPDATE_ALL);
            }
        } else {
            cookingTime = 0;
            if (state.getValue(getCookingProperty())) {
                world.setBlock(pos, state.setValue(getCookingProperty(), false), Block.UPDATE_ALL);
            }
        }
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        inventory.set(slot, stack);
        setChanged();
    }

    public boolean stillValid(Player player) {
        if (level == null || level.getBlockEntity(worldPosition) != this) return false;
        return player.distanceToSqr(worldPosition.getX() + 0.5D, worldPosition.getY() + 0.5D, worldPosition.getZ() + 0.5D) <= 64.0D;
    }

    public @NotNull Component getDisplayName() {
        return Component.translatable(getBlockState().getBlock().getDescriptionId());
    }

    private CookingPotRecipe getRecipe(List<RecipeHolder<CookingPotRecipe>> recipes, NonNullList<ItemStack> inventory) {
        for (RecipeHolder<CookingPotRecipe> recipeHolder : recipes) {
            CookingPotRecipe recipe = recipeHolder.value();
            if (matchesInventory(recipe, inventory)) {
                return recipe;
            }
        }
        return null;
    }

    private boolean matchesInventory(CookingPotRecipe recipe, NonNullList<ItemStack> inventory) {
        List<Ingredient> ingredients = recipe.getIngredients();
        NonNullList<ItemStack> invCopy = NonNullList.withSize(inventory.size(), ItemStack.EMPTY);
        for (int i = FIRST_INGREDIENT_SLOT; i <= LAST_INGREDIENT_SLOT; i++) {
            invCopy.set(i, inventory.get(i).copy());
        }

        for (Ingredient ingredient : ingredients) {
            boolean matched = false;
            for (int i = FIRST_INGREDIENT_SLOT; i <= LAST_INGREDIENT_SLOT; i++) {
                ItemStack stack = invCopy.get(i);
                if (!stack.isEmpty() && ingredient.test(stack)) {
                    stack.shrink(1);
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                return false;
            }
        }

        outer:
        for (int i = FIRST_INGREDIENT_SLOT; i <= LAST_INGREDIENT_SLOT; i++) {
            ItemStack remaining = invCopy.get(i);
            if (!remaining.isEmpty()) {
                for (Ingredient ingredient : ingredients) {
                    if (ingredient.test(remaining)) {
                        continue outer;
                    }
                }
                return false;
            }
        }

        return true;
    }

    @Nullable
    public AbstractContainerMenu createMenu(int syncId, Inventory inv, Player player) {
        ownerUuid = player.getUUID();
        return createCookingMenu(syncId, inv, delegate);
    }

    protected AbstractContainerMenu createCookingMenu(int syncId, Inventory inv, ContainerData data) {
        return new CookingPotGuiHandler(syncId, inv, this, data);
    }
}
