package net.satisfy.farm_and_charm.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.satisfy.farm_and_charm.FarmAndCharm;
import net.satisfy.foundation.client.gui.recipebook.RecipeBookStyle;
import net.satisfy.foundation.client.gui.recipebook.StationRecipeBookScreen;
import net.satisfy.farm_and_charm.client.gui.handler.CookingPotGuiHandler;
import net.satisfy.foundation.DetailedTextures;

@Environment(EnvType.CLIENT)
public class CookingPotGui extends StationRecipeBookScreen<CookingPotGuiHandler> {
    
    public static final ResourceLocation BACKGROUND;

    private static final ResourceLocation DETAILED_BACKGROUND = FarmAndCharm.identifier("textures/gui/pot_gui_detailed.png");
    private static final ResourceLocation DETAILED_FIRE = FarmAndCharm.identifier("cooking_pot/fire");
    protected static final ResourceLocation DETAILED_SOUP = FarmAndCharm.identifier("cooking_pot/soup");

    private static final int DETAILED_BUTTON_X = 146;
    private static final int DETAILED_BUTTON_Y = 0;

    public static final int ARROW_X = 95;
    public static final int ARROW_Y = 14;

    static {
        BACKGROUND = FarmAndCharm.identifier("textures/gui/pot_gui.png");
    }

    public CookingPotGui(CookingPotGuiHandler handler, Inventory playerInventory, Component title) {
        super(handler, playerInventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float f, int i, int j) {
        if (DetailedTextures.enabled()) {
            this.renderDetailedBg(guiGraphics);
            return;
        }
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, CookingPotGui.BACKGROUND);
        int posX = this.leftPos;
        int posY = this.topPos;
        guiGraphics.blit(CookingPotGui.BACKGROUND, posX, posY, 0, 0, this.imageWidth - 1, this.imageHeight);
        this.renderProgressArrow(guiGraphics);
        this.renderBurnIcon(guiGraphics, posX, posY);
    }

    protected void renderDetailedBg(GuiGraphics guiGraphics) {
        DetailedStationRenderer.renderBackground(guiGraphics, DETAILED_BACKGROUND, leftPos, topPos);
        if (this.menu.isBeingBurned()) {
            guiGraphics.blitSprite(DETAILED_FIRE, leftPos + 9, topPos + 15, 88, 58);
        }
        if (this.menu.getScaledProgress(1000) > 0) {
            guiGraphics.blitSprite(DETAILED_SOUP, leftPos + 12, topPos - 1, 82, 12);
        }
        this.renderDetailedProgress(guiGraphics, DETAILED_BACKGROUND);
    }

    protected void renderDetailedProgress(GuiGraphics guiGraphics, ResourceLocation texture) {
        DetailedStationRenderer.renderProgress(guiGraphics, texture, leftPos + 117, topPos + 33, this.menu.getScaledProgress(DetailedStationRenderer.PROGRESS_WIDTH));
        if (!this.menu.getSlot(0).hasItem()) {
            DetailedStationRenderer.renderBowl(guiGraphics, texture, leftPos + 115, topPos + 50);
        }
    }

    @Override
    protected int recipeBookButtonX() {
        return DetailedTextures.enabled() ? DETAILED_BUTTON_X : super.recipeBookButtonX();
    }

    @Override
    protected int recipeBookButtonY() {
        return DetailedTextures.enabled() ? DETAILED_BUTTON_Y : super.recipeBookButtonY();
    }

    @Override
    protected WidgetSprites recipeBookButtonSprites() {
        return DetailedTextures.enabled() ? BOOK_BUTTON_SPRITES : super.recipeBookButtonSprites();
    }

    @Override
    protected RecipeBookStyle recipeBookStyle() {
        return DetailedTextures.enabled() ? RecipeBookStyle.DETAILED : super.recipeBookStyle();
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        if (!DetailedTextures.enabled()) {
            super.renderLabels(guiGraphics, mouseX, mouseY);
        }
    }

    public void renderProgressArrow(GuiGraphics guiGraphics) {
        int progress = this.menu.getScaledProgress(23);
        guiGraphics.blit(BACKGROUND, this.leftPos + 95, this.topPos + 14, 178, 15, progress, 30);
    }

    public void renderBurnIcon(GuiGraphics guiGraphics, int posX, int posY) {
        if (this.menu.isBeingBurned()) {
            guiGraphics.blit(BACKGROUND, posX + 124, posY + 56, 176, 0, 17, 15);
        }
    }
}
