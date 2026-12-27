package net.satisfy.farm_and_charm.client.gui.handler;

import net.satisfy.foundation.menu.OutputSlot;
import net.satisfy.foundation.menu.ExtendedSlot;
import net.minecraft.world.Container;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.satisfy.farm_and_charm.core.registry.ScreenhandlerTypeRegistry;
import net.satisfy.farm_and_charm.core.registry.TagRegistry;
import net.satisfy.farm_and_charm.core.recipe.CookingPotRecipe;
import net.satisfy.farm_and_charm.core.registry.RecipeTypeRegistry;
import net.satisfy.foundation.DetailedTextures;
import net.satisfy.foundation.recipe.book.StationRecipeBookMenu;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class CookingPotGuiHandler extends AbstractContainerMenu implements StationRecipeBookMenu {
    private static final int CONTAINER_SLOT = 0;
    private static final int[] INPUT_SLOTS = {1, 2, 3, 4, 5, 6};
    private static final int OUTPUT_SLOT = 7;

    private static final int DETAILED_INPUT_Y = 16;

    private final Container inventory;
    private final ContainerData propertyDelegate;

    public CookingPotGuiHandler(int syncId, Inventory playerInventory) {
        this(syncId, playerInventory, new SimpleContainer(8), new SimpleContainerData(3));
    }

    public CookingPotGuiHandler(int syncId, Inventory playerInventory, Container inventory, ContainerData propertyDelegate) {
        this(ScreenhandlerTypeRegistry.COOKING_POT_SCREEN_HANDLER.get(), DETAILED_INPUT_Y, syncId, playerInventory, inventory, propertyDelegate);
    }

    public CookingPotGuiHandler(MenuType<CookingPotGuiHandler> type, int detailedInputY, int syncId, Inventory playerInventory, Container inventory, ContainerData propertyDelegate) {
        super(type, syncId);

        this.inventory = inventory;
        this.propertyDelegate = propertyDelegate;
        this.addDataSlots(propertyDelegate);

        this.buildBlockEntityContainer(playerInventory, detailedInputY);
        this.buildPlayerContainer(playerInventory);
    }

    private void buildBlockEntityContainer(Inventory playerInventory, int detailedInputY) {
        boolean detailed = DetailedTextures.enabled();
        int inputX = detailed ? 26 : 30;
        int inputY = detailed ? detailedInputY : 17;
        int inputSpacing = detailed ? 19 : 18;

        this.addSlot(new ExtendedSlot(inventory, 6, detailed ? 116 : 95, detailed ? 51 : 55, stack -> stack.is(TagRegistry.CONTAINER)));

        for (int row = 0; row < 2; row++) {
            for (int slot = 0; slot < 3; slot++) {
                this.addSlot(new Slot(inventory, slot + row * 3, inputX + slot * inputSpacing, inputY + row * inputSpacing));
            }
        }

        this.addSlot(new OutputSlot(playerInventory.player, inventory, 7, detailed ? 148 : 124, detailed ? 29 : 28));
    }

    private void buildPlayerContainer(Inventory playerInventory) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }

        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    public boolean isBeingBurned() {
        return this.propertyDelegate.get(1) != 0;
    }

    public int getScaledProgress(int arrowWidth) {
        final int progress = this.propertyDelegate.get(0);
        final int totalProgress = this.propertyDelegate.get(2);
        if (progress == 0 || totalProgress == 0) {
            return 0;
        }
        return progress * arrowWidth / totalProgress + 1;
    }

    @Override
    public @NotNull ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack stack = slot.getItem();
            ItemStack copy = stack.copy();

            if (index >= 0 && index <= 7) {
                if (!this.moveItemStackTo(stack, 8, 44, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (stack.is(TagRegistry.CONTAINER)) {
                    if (!this.moveItemStackTo(stack, 0, 6, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (!this.moveItemStackTo(stack, 0, 7, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            slot.onTake(player, stack);
            return copy;
        }
        return ItemStack.EMPTY;
    }

    @Override
    public RecipeType<?> recipeBookType() {
        return RecipeTypeRegistry.COOKING_POT_RECIPE_TYPE.get();
    }

    @Override
    public int[] recipeBookInputSlots() {
        return INPUT_SLOTS;
    }

    @Override
    public int recipeBookResultSlot(RecipeType<?> type) {
        return OUTPUT_SLOT;
    }

    @Override
    public Map<Integer, Ingredient> recipeBookExtraInputs(RecipeHolder<?> recipe) {
        if (recipe.value() instanceof CookingPotRecipe r && r.isContainerRequired() && !r.getContainerItem().isEmpty()) {
            return Map.of(CONTAINER_SLOT, Ingredient.of(r.getContainerItem()));
        }
        return Map.of();
    }

    @Override
    public boolean stillValid(Player player) {
        return this.inventory.stillValid(player);
    }
}