package net.satisfy.farm_and_charm.core.compat.rei.cooking;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.basic.BasicDisplay;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import net.minecraft.client.Minecraft;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.satisfy.farm_and_charm.FarmAndCharm;
import net.satisfy.farm_and_charm.core.recipe.CookingPotRecipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CookingPotDisplay extends BasicDisplay {

    public static final CategoryIdentifier<CookingPotDisplay> COOKING_POT_DISPLAY =
            CategoryIdentifier.of(FarmAndCharm.MOD_ID, "cooking_pot_display");

    private final int cookingTime;

    public CookingPotDisplay(CookingPotRecipe recipe) {
        super(createInputs(recipe), createOutputs(recipe), Optional.of(CookingPotRecipe.getIdStatic()));
        this.cookingTime = recipe.getCookingTime();
    }

    public int getCookingTime() {
        return this.cookingTime;
    }

    private static List<EntryIngredient> createInputs(CookingPotRecipe recipe) {
        List<EntryIngredient> inputs = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            if (i < recipe.getIngredients().size()) {
                Ingredient ingredient = recipe.getIngredients().get(i);
                inputs.add(EntryIngredients.ofIngredient(ingredient));
            } else {
                inputs.add(EntryIngredients.of(ItemStack.EMPTY));
            }
        }
        if (recipe.isContainerRequired() && !recipe.getContainerItem().isEmpty()) {
            inputs.add(EntryIngredients.of(recipe.getContainerItem()));
        } else {
            inputs.add(EntryIngredients.of(ItemStack.EMPTY));
        }
        return inputs;
    }

    private static List<EntryIngredient> createOutputs(CookingPotRecipe recipe) {
        RegistryAccess access = Minecraft.getInstance().level != null
                ? Minecraft.getInstance().level.registryAccess()
                : RegistryAccess.EMPTY;
        return List.of(EntryIngredients.of(recipe.getResultItem(access)));
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return COOKING_POT_DISPLAY;
    }
}
