package net.satisfy.farm_and_charm.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

final class DetailedStationRenderer {
    static final int PROGRESS_WIDTH = 14;
    private static final int PROGRESS_HEIGHT = 7;
    private static final int OUTSET = 4;
    private static final int WIDTH = 184;
    private static final int HEIGHT = 174;
    private static final int OVERLAY_U = 184;
    private static final int PROGRESS_V = 0;
    private static final int BOWL_V = 8;
    private static final int BOWL_SIZE = 18;

    private DetailedStationRenderer() {
    }

    static void renderBackground(GuiGraphics graphics, ResourceLocation texture, int left, int top) {
        graphics.blit(texture, left - OUTSET, top - OUTSET, 0, 0, WIDTH, HEIGHT);
    }

    static void renderProgress(GuiGraphics graphics, ResourceLocation texture, int x, int y, int progress) {
        int width = Math.min(progress, PROGRESS_WIDTH);
        if (width > 0) {
            graphics.blit(texture, x, y, OVERLAY_U, PROGRESS_V, width, PROGRESS_HEIGHT);
        }
    }

    static void renderBowl(GuiGraphics graphics, ResourceLocation texture, int x, int y) {
        graphics.blit(texture, x, y, OVERLAY_U, BOWL_V, BOWL_SIZE, BOWL_SIZE);
    }
}
