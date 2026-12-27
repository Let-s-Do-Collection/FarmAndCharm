package net.satisfy.farm_and_charm.core.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.satisfy.farm_and_charm.FarmAndCharm;

public class TagRegistry {
    public static final TagKey<Block> SUPPRESS_CAMPFIRE_SMOKE_PARTICLES = TagKey.create(Registries.BLOCK, FarmAndCharm.identifier("suppress_campfire_smoke_particles"));
    public static final TagKey<Block> COOKING_POTS = TagKey.create(Registries.BLOCK, FarmAndCharm.identifier("cooking_pots"));
    public static final TagKey<Block> ALLOWS_COOKING = TagKey.create(Registries.BLOCK, FarmAndCharm.identifier("allows_cooking"));
    public static final TagKey<Block> STOVES_WITH_DOOR = TagKey.create(Registries.BLOCK, FarmAndCharm.identifier("stoves_with_door"));
    public static final TagKey<Item> FEEDING_TROUGH_FOOD = TagKey.create(Registries.ITEM, FarmAndCharm.identifier("feeding_trough_food"));
    public static final TagKey<Item> NEST_EGGS = TagKey.create(Registries.ITEM, FarmAndCharm.identifier("nest_eggs"));
    public static final TagKey<Item> CAMPFIRE_MEATS = TagKey.create(Registries.ITEM, FarmAndCharm.identifier("campfire_meats"));
    public static final TagKey<Item> HANGABLE = TagKey.create(Registries.ITEM, FarmAndCharm.identifier("hangable"));
    public static final TagKey<Item> SHIELDS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "tools/shield"));
    public static final TagKey<Item> CONTAINER = TagKey.create(Registries.ITEM, FarmAndCharm.identifier("container"));
    public static final TagKey<Item> NEEDS_LOWERED_FARMLAND = TagKey.create(Registries.ITEM, FarmAndCharm.identifier("needs_lowered_farmland"));
    public static final TagKey<Item> SEEDS = TagKey.create(Registries.ITEM, FarmAndCharm.identifier("seeds"));
    public static final TagKey<Item> CAKE_CUTTERS = TagKey.create(Registries.ITEM, FarmAndCharm.identifier("cake_cutters"));
    public static final TagKey<EntityType<?>> IS_WOLF = TagKey.create(Registries.ENTITY_TYPE, FarmAndCharm.identifier("is_wolf"));
    public static final TagKey<EntityType<?>> COOP_CHICKENS = TagKey.create(Registries.ENTITY_TYPE, FarmAndCharm.identifier("coop_chickens"));
    public static final TagKey<EntityType<?>> NEST_LAYERS = TagKey.create(Registries.ENTITY_TYPE, FarmAndCharm.identifier("nest_layers"));
    public static final TagKey<EntityType<?>> CAN_WALK_OVER_CATTLEGRID = TagKey.create(Registries.ENTITY_TYPE, FarmAndCharm.identifier("can_walk_over_cattlegrid"));
}
