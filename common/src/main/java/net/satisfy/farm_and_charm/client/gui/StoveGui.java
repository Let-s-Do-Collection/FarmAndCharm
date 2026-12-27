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
import net.satisfy.farm_and_charm.client.gui.handler.StoveGuiHandler;
import net.satisfy.foundation.DetailedTextures;

@Environment(EnvType.CLIENT)
public class StoveGui extends StationRecipeBookScreen<StoveGuiHandler> {
    public static final ResourceLocation BACKGROUND  = FarmAndCharm.identifier("textures/gui/stove_gui.png");

    private static final ResourceLocation DETAILED_BACKGROUND = FarmAndCharm.identifier("textures/gui/stove_gui_detailed.png");
    private static final ResourceLocation DETAILED_FIRE = FarmAndCharm.identifier("stove/fire");

    private static final int DETAILED_BUTTON_X = 146;
    private static final int DETAILED_BUTTON_Y = 0;

    public static final int ARROW_X = 93;
    public static final int ARROW_Y = 32;

    public StoveGui(StoveGuiHandler handler, Inventory inventory, Component title) {
        super(handler, inventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float delta, int mouseX, int mouseY) {
        if (DetailedTextures.enabled()) {
            this.renderDetailedBg(guiGraphics);
            return;
        }
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, StoveGui.BACKGROUND);
        int posX = this.leftPos;
        int posY = this.topPos;
        guiGraphics.blit(StoveGui.BACKGROUND, posX, posY, 0, 0, this.imageWidth - 1, this.imageHeight);
        this.renderProgressArrow(guiGraphics);
        this.renderBurnIcon(guiGraphics, posX, posY);
    }

    private void renderDetailedBg(GuiGraphics guiGraphics) {
        DetailedStationRenderer.renderBackground(guiGraphics, DETAILED_BACKGROUND, leftPos, topPos);
        if (this.menu.isBeingBurned()) {
            guiGraphics.blitSprite(DETAILED_FIRE, leftPos + 14, topPos - 2, 99, 75);
        }
        DetailedStationRenderer.renderProgress(guiGraphics, DETAILED_BACKGROUND, leftPos + 117, topPos + 33, this.menu.getScaledProgress(DetailedStationRenderer.PROGRESS_WIDTH));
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
        int progress = this.menu.getScaledProgress(18);
        guiGraphics.blit(BACKGROUND, leftPos + 93, topPos + 32, 178, 20, progress, 25);
    }

    public void renderBurnIcon(GuiGraphics guiGraphics, int posX, int posY) {
        if (this.menu.isBeingBurned()) {
            guiGraphics.blit(BACKGROUND, posX + 62, posY + 49, 176, 0, 17, 15);
        }
    }

    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        super.renderTooltip(guiGraphics, mouseX, mouseY);
        int iconX = this.leftPos + (DetailedTextures.enabled() ? 69 : 62);
        int iconY = this.topPos + 49;
        int iconWidth = DetailedTextures.enabled() ? 13 : 17;
        int iconHeight = 15;
        if (mouseX >= iconX && mouseX <= iconX + iconWidth && mouseY >= iconY && mouseY <= iconY + iconHeight) {
            int burnTime = this.menu.propertyDelegate.get(0);
            int totalSeconds = burnTime / 20;
            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;
            String formattedTime = String.format("%02d:%02d", minutes, seconds);
            guiGraphics.renderTooltip(this.font, Component.translatable("gui.farm_and_charm.stove_burn_time", formattedTime), mouseX, mouseY);
        }
    }
}