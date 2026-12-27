package net.satisfy.farm_and_charm.core.compat.jei.category;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.Ingredient;
import net.satisfy.farm_and_charm.FarmAndCharm;
import net.satisfy.farm_and_charm.core.recipe.CraftingBowlRecipe;
import net.satisfy.farm_and_charm.core.registry.ObjectRegistry;
import net.satisfy.foundation.compat.RecipeViewerLayout;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class CraftingBowlCategory implements IRecipeCategory<CraftingBowlRecipe> {
    public static final RecipeType<CraftingBowlRecipe> DOUGHING = RecipeType.create(FarmAndCharm.MOD_ID, "doughing", CraftingBowlRecipe.class);
    private static final int WIDTH = 150;
    private static final int HEIGHT = 50;
    private static final int INPUT_X = (WIDTH - 90) / 2;
    private static final int INPUT_Y = (HEIGHT - 2 * RecipeViewerLayout.SLOT) / 2;
    private static final int ARROW_X = INPUT_X + 42;
    private static final int OUTPUT_X = INPUT_X + 72;
    private static final int ROW_Y = (HEIGHT - RecipeViewerLayout.SLOT) / 2;

    private final IDrawable icon;
    private final IDrawable slot;

    public CraftingBowlCategory(IGuiHelper helper) {
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, ObjectRegistry.CRAFTING_BOWL.get().asItem().getDefaultInstance());
        this.slot = helper.getSlotDrawable();
    }

    @Override
    public @NotNull RecipeType<CraftingBowlRecipe> getRecipeType() {
        return DOUGHING;
    }

    @Override
    public @NotNull Component getTitle() {
        return Component.translatable("rei.farm_and_charm.bowl_category");
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public void draw(CraftingBowlRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        RecipeViewerLayout.drawRightArrow(guiGraphics, ARROW_X, ROW_Y + 1);
    }

    @Override
    public @NotNull IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CraftingBowlRecipe recipe, IFocusGroup focuses) {
        List<Ingredient> ingredients = recipe.getIngredients();
        for (int i = 0; i < 4; i++) {
            int x = INPUT_X + i % 2 * RecipeViewerLayout.SLOT;
            int y = INPUT_Y + i / 2 * RecipeViewerLayout.SLOT;
            IRecipeSlotBuilder input = builder.addSlot(RecipeIngredientRole.INPUT, x + 1, y + 1).setBackground(this.slot, -1, -1);
            if (i < ingredients.size()) {
                input.addIngredients(ingredients.get(i));
            }
        }
        builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X + 1, ROW_Y + 1)
                .setBackground(this.slot, -1, -1)
                .addItemStack(recipe.getResultItem(null));
    }
}
