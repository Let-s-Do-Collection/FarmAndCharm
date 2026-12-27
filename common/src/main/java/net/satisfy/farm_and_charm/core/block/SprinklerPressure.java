package net.satisfy.farm_and_charm.core.block;

import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum SprinklerPressure implements StringRepresentable {
    STEADY("steady", 1.0F, 1.0F),
    PULSING("pulsing", 1.0F, 1.0F),
    HIGH("high", 2.5F, 1.5F);

    private static final int MAX_RANGE = 16;
    private final String name;
    private final float speed;
    private final float reach;

    SprinklerPressure(String name, float speed, float reach) {
        this.name = name;
        this.speed = speed;
        this.reach = reach;
    }

    public float getSpeed() {
        return this.speed;
    }

    public int getRange(int baseRange) {
        return Math.min(MAX_RANGE, Math.round(baseRange * this.reach));
    }

    public String getTranslationKey() {
        return "hud.farm_and_charm.sprinkler_pressure." + this.name;
    }

    @Override
    public @NotNull String getSerializedName() {
        return this.name;
    }
}
