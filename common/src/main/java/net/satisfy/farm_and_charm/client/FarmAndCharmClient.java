package net.satisfy.farm_and_charm.client;

import net.satisfy.farm_and_charm.core.block.entity.CookingPotBlockEntity;
import net.satisfy.farm_and_charm.core.block.entity.RoasterBlockEntity;
import net.satisfy.farm_and_charm.client.gui.overlay.CookingInfoProvider;
import net.satisfy.farm_and_charm.client.gui.overlay.StoveInfoProvider;
import net.satisfy.foundation.client.armor.ArmorModels;
import net.satisfy.farm_and_charm.platform.PlatformHelper;
import net.satisfy.foundation.storage.StorageBlockEntityRenderer;
import dev.architectury.registry.client.level.entity.EntityModelLayerRegistry;
import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import dev.architectury.registry.item.ItemPropertiesRegistry;
import dev.architectury.registry.menu.MenuRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.satisfy.farm_and_charm.FarmAndCharm;
import net.satisfy.farm_and_charm.core.block.ScarecrowBlock;
import net.satisfy.farm_and_charm.client.event.ClientEventHandler;
import net.satisfy.foundation.ambient.FireflyAmbience;
import net.satisfy.foundation.overlay.BlockInfoOverlay;
import net.satisfy.farm_and_charm.client.gui.overlay.CraftingBowlInfoProvider;
import net.satisfy.farm_and_charm.client.gui.overlay.CuttingBoardInfoProvider;
import net.satisfy.farm_and_charm.client.gui.overlay.MincerInfoProvider;
import net.satisfy.farm_and_charm.client.gui.overlay.ScarecrowInfoProvider;
import net.satisfy.farm_and_charm.client.gui.overlay.SiloInfoProvider;
import net.satisfy.farm_and_charm.client.gui.overlay.WaterSprinklerInfoProvider;
import net.satisfy.foundation.tooltip.InfoTooltip;
import net.satisfy.farm_and_charm.client.gui.CookingPotGui;
import net.satisfy.farm_and_charm.client.gui.PetBowlEditGui;
import net.satisfy.farm_and_charm.client.gui.RoasterGui;
import net.satisfy.farm_and_charm.client.gui.StoveGui;
import net.satisfy.farm_and_charm.client.model.*;
import net.satisfy.farm_and_charm.client.renderer.block.*;
import net.satisfy.farm_and_charm.client.renderer.entity.PlowCartRenderer;
import net.satisfy.farm_and_charm.client.renderer.entity.SeederCartRenderer;
import net.satisfy.farm_and_charm.client.renderer.entity.SupplyCartRenderer;
import net.satisfy.farm_and_charm.core.block.entity.PetBowlBlockEntity;
import net.satisfy.farm_and_charm.core.registry.EntityTypeRegistry;
import net.satisfy.farm_and_charm.core.registry.ScreenhandlerTypeRegistry;
import net.satisfy.farm_and_charm.core.registry.StorageTypeRegistry;

import static net.satisfy.farm_and_charm.core.registry.ObjectRegistry.*;
import net.satisfy.foundation.client.mimic.MimicModels;
import net.satisfy.foundation.client.creative.CreativeSideTabs;
import net.satisfy.foundation.client.creative.CreativeTabTooltips;
import net.satisfy.foundation.rarity.FoundationRarity;
import net.satisfy.farm_and_charm.core.registry.TabRegistry;
import net.minecraft.network.chat.Component;
import net.satisfy.farm_and_charm.core.registry.ObjectRegistry;

public class FarmAndCharmClient {
    private static boolean mimicModelsRegistered;


    public static void onInitializeClient() {
        RenderTypeRegistry.register(RenderType.cutout(), CRAFTING_BOWL.get(), CUTTING_BOARD.get(), WATER_SPRINKLER.get(),
                SCARECROW.get(), STOVE.get(), MINCER.get(), WILD_RIBWORT.get(), WILD_BARLEY.get(), WILD_CARROTS.get(),
                RIBWORT_TEA.get(), NETTLE_TEA.get(), STRAWBERRY_TEA.get(), WILD_BEETROOTS.get(), WILD_CORN.get(),
                WILD_EMMER.get(), WILD_LETTUCE.get(), WILD_NETTLE.get(), WILD_OAT.get(), WILD_ONIONS.get(), WILD_POTATOES.get(),
                WILD_TOMATOES.get(), WILD_STRAWBERRIES.get(), STUFFED_RABBIT.get(), STUFFED_CHICKEN.get(), FARMERS_BREAKFAST.get(),
                ROASTED_CORN_BLOCK.get(), OAT_PANCAKE_BLOCK.get(), CORN_CROP.get(), OAT_CROP.get(), BARLEY_CROP.get(), LETTUCE_CROP.get(),
                ONION_CROP.get(), TOMATO_CROP.get(), STRAWBERRY_CROP.get(), COOKING_POT.get(), ROASTER.get(), TOMATO_CROP_BODY.get(),
                CHICKEN_NEST.get(), STURDY_LADDER.get(), IRON_DIVIDER.get(), CHICKEN_FENCE.get(), CATTLEGRID.get(), FEATHER_PILE.get(),
                WHEAT_PILE.get()
        );


        ColorHandlerRegistry.registerBlockColors((state, world, pos, tintIndex) -> {
            if (tintIndex != 1 || world == null || pos == null) {
                return -1;
            }
            return BiomeColors.getAverageWaterColor(world, pos);
        }, WATER_TROUGH.get(), TIMBER_WELL.get());

        CreativeSideTabs.register(TabRegistry.FARM_AND_CHARM_TAB.getKey(),
                CreativeSideTabs.SideTab.of(Component.translatable("creativetab.farm_and_charm.side.farm"), SCARECROW.get(), TabRegistry::acceptFarm),
                CreativeSideTabs.SideTab.of(Component.translatable("creativetab.farm_and_charm.side.food"), COOKING_POT.get(), TabRegistry::acceptFood));
        CreativeTabTooltips.register(TabRegistry.FARM_AND_CHARM_TAB.getKey(), FoundationRarity.solid("farm_and_charm:straw", 0xE0B050));

        ItemPropertiesRegistry.register(SCARECROW.get(), FarmAndCharm.identifier("dungarees"), (stack, level, entity, seed) ->
                Boolean.TRUE.equals(stack.getOrDefault(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY).get(ScarecrowBlock.HAS_DUNGAREES)) ? 1.0F : 0.0F);

        ClientStorageTypes.init();
        ClientEventHandler.init();
        FireflyAmbience.init(PlatformHelper::isFirefliesEnabled);
        BlockInfoOverlay.init();
        BlockInfoOverlay.registerProvider(new CuttingBoardInfoProvider());
        BlockInfoOverlay.registerProvider(new SiloInfoProvider());
        BlockInfoOverlay.registerProvider(new MincerInfoProvider());
        BlockInfoOverlay.registerProvider(new StoveInfoProvider());
        BlockInfoOverlay.registerProvider(new CookingInfoProvider(CookingPotBlockEntity.class, PlatformHelper::showCookingPotInfo, "hud.farm_and_charm.in_pot", "hud.farm_and_charm.cooking"));
        BlockInfoOverlay.registerProvider(new CookingInfoProvider(RoasterBlockEntity.class, PlatformHelper::showRoasterInfo, "hud.farm_and_charm.in_roaster", "hud.farm_and_charm.roasting"));
        BlockInfoOverlay.registerProvider(new CraftingBowlInfoProvider());
        BlockInfoOverlay.registerProvider(new WaterSprinklerInfoProvider());
        BlockInfoOverlay.registerProvider(new ScarecrowInfoProvider());
        InfoTooltip.init();
        InfoTooltip.of(CUTTING_BOARD.get()).placeable().details(3).register();
        registerStorageTypeRenderers();
        registerBlockEntityRenderer();
        registerArmorModels();
        MenuRegistry.registerScreenFactory(ScreenhandlerTypeRegistry.COOKING_POT_SCREEN_HANDLER.get(), CookingPotGui::new);
        MenuRegistry.registerScreenFactory(ScreenhandlerTypeRegistry.STOVE_SCREEN_HANDLER.get(), StoveGui::new);
        MenuRegistry.registerScreenFactory(ScreenhandlerTypeRegistry.ROASTER_SCREEN_HANDLER.get(), RoasterGui::new);
    }

    public static void registerEntityRenderers() {
        EntityRendererRegistry.register(EntityTypeRegistry.ROTTEN_TOMATO, ThrownItemRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.SUPPLY_CART, SupplyCartRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.PLOW, PlowCartRenderer::new);
        EntityRendererRegistry.register(EntityTypeRegistry.SEEDER, SeederCartRenderer::new);
    }


    private static void registerMimicModels() {
        if (mimicModelsRegistered) {
            return;
        }
        mimicModelsRegistered = true;
        MimicModels.held(ObjectRegistry.ROPE_KNOT);
    }

    public static void preInitClient() {
        registerMimicModels();
        registerEntityRenderers();
        registerEntityModelLayer();
    }

    public static void registerEntityModelLayer() {
        EntityModelLayerRegistry.register(WaterSprinklerModel.LAYER_LOCATION, WaterSprinklerModel::getTexturedModelData);
        EntityModelLayerRegistry.register(CraftingBowlModel.LAYER_LOCATION, CraftingBowlModel::getTexturedModelData);
        EntityModelLayerRegistry.register(MincerModel.LAYER_LOCATION, MincerModel::getTexturedModelData);
        EntityModelLayerRegistry.register(ScarecrowModel.LAYER_LOCATION, ScarecrowModel::getTexturedModelData);
        EntityModelLayerRegistry.register(WellPumpModel.LAYER_LOCATION, WellPumpModel::getTexturedModelData);
        EntityModelLayerRegistry.register(SupplyCartModel.LAYER_LOCATION, SupplyCartModel::createBodyLayer);
        EntityModelLayerRegistry.register(PlowCartModel.LAYER_LOCATION, PlowCartModel::createBodyLayer);
        EntityModelLayerRegistry.register(SeederCartModel.LAYER_LOCATION, SeederCartModel::createBodyLayer);
        EntityModelLayerRegistry.register(DungareesLeggingsModel.LAYER_LOCATION, DungareesLeggingsModel::createBodyLayer);
    }

    public static void registerStorageTypeRenderers() {
        StorageBlockEntityRenderer.registerStorageType(StorageTypeRegistry.TOOL_RACK, new ToolRackRenderer());
        StorageBlockEntityRenderer.registerStorageType(StorageTypeRegistry.WINDOW_SILL, new WindowSillRenderer());
        StorageBlockEntityRenderer.registerStorageType(StorageTypeRegistry.CHICKEN_NEST, new ChickenNestRenderer());
    }

    public static void registerArmorModels() {
        ArmorModels.register(DungareesLeggingsModel.LAYER_LOCATION, DungareesLeggingsModel::new, DUNGAREES.get());
    }

    public static void registerBlockEntityRenderer() {
        BlockEntityRendererRegistry.register(EntityTypeRegistry.STOVE_BLOCK_ENTITY.get(), StoveBlockRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.SCARECROW_BLOCK_ENTITY.get(), ScarecrowRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.TIMBER_WELL_BLOCK_ENTITY.get(), TimberWellRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.MINCER_BLOCK_ENTITY.get(), MincerRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.CRAFTING_BOWL_BLOCK_ENTITY.get(), CraftingBowlRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.CUTTING_BOARD_BLOCK_ENTITY.get(), CuttingBoardRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.SPRINKLER_BLOCK_ENTITY.get(), WaterSprinklerRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.STURDY_LADDER_BLOCK_ENTITY.get(), SturdyLadderRenderer::new);
        BlockEntityRendererRegistry.register(EntityTypeRegistry.PET_BOWL_BLOCK_ENTITY.get(), context -> new PetBowlBlockRenderer());
        BlockEntityRendererRegistry.register(EntityTypeRegistry.STORAGE_ENTITY.get(), context -> new StorageBlockEntityRenderer());
    }

    public static void openPetBowlScreen(PetBowlBlockEntity entity) {
        Minecraft.getInstance().setScreen(new PetBowlEditGui(entity));
    }

}