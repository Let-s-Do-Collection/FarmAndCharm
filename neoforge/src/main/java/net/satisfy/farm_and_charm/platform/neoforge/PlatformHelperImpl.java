package net.satisfy.farm_and_charm.platform.neoforge;

import net.satisfy.farm_and_charm.neoforge.core.config.FarmAndCharmNeoForgeConfig;

public class PlatformHelperImpl {
    public static boolean isRainGrowthEffectEnabled() {
        return FarmAndCharmNeoForgeConfig.enableRainGrowthEffect;
    }

    public static float getRainGrowthMultiplier() {
        return (float) FarmAndCharmNeoForgeConfig.rainGrowthMultiplier;
    }

    public static int getBigCropChance() {
        return FarmAndCharmNeoForgeConfig.bigCropChance;
    }

    public static boolean isBonemealEffectEnabled() {
        return FarmAndCharmNeoForgeConfig.enableBonemealEffect;
    }

    public static boolean isFertilizerEnabled() {
        return FarmAndCharmNeoForgeConfig.enableFertilizer;
    }

    public static int getFertilizedSoilRange() {
        return FarmAndCharmNeoForgeConfig.fertilizedSoilRange;
    }

    public static int getScarecrowGrowthInterval() {
        return FarmAndCharmNeoForgeConfig.scarecrowGrowthInterval;
    }

    public static int getScarecrowRange() {
        return FarmAndCharmNeoForgeConfig.scarecrowRange;
    }

    public static int getWildCropDropChance() {
        return FarmAndCharmNeoForgeConfig.wildCropDropChance;
    }

    public static int getWaterSprinklerRange() {
        return FarmAndCharmNeoForgeConfig.waterSprinklerRange;
    }

    public static int getWellGroundwaterDepth() {
        return FarmAndCharmNeoForgeConfig.wellGroundwaterDepth;
    }

    public static int getWellRainFillChance() {
        return FarmAndCharmNeoForgeConfig.wellRainFillChance;
    }

    public static int getFeedingTroughRange() {
        return FarmAndCharmNeoForgeConfig.feedingTroughRange;
    }

    public static boolean isTamingEnabled() {
        return FarmAndCharmNeoForgeConfig.enableDogFoodTaming;
    }

    public static boolean enableCatTamingChance() {
        return FarmAndCharmNeoForgeConfig.enableCatTamingChance;
    }

    public static boolean isHorseTamingEnabled() {
        return FarmAndCharmNeoForgeConfig.enableHorseTaming;
    }

    public static boolean isHorseEffectsEnabled() {
        return FarmAndCharmNeoForgeConfig.enableHorseEffects;
    }

    public static boolean isChickenEffectsEnabled() {
        return FarmAndCharmNeoForgeConfig.enableChickenEffects;
    }

    public static int getChickenCoopMaxChickens() {
        return FarmAndCharmNeoForgeConfig.chickenCoopMaxChickens;
    }

    public static int getChickenCoopMaxEggs() {
        return FarmAndCharmNeoForgeConfig.chickenCoopMaxEggs;
    }

    public static boolean isDogBeggingEnabled() {
        return FarmAndCharmNeoForgeConfig.enableDogBegging;
    }

    public static boolean isCatBeggingEnabled() {
        return FarmAndCharmNeoForgeConfig.enableCatBegging;
    }

    public static int getPetBowlSearchRange() {
        return FarmAndCharmNeoForgeConfig.petBowlSearchRange;
    }

    public static int getFeedingTimeMiddayStart() {
        return FarmAndCharmNeoForgeConfig.feedingTimeMiddayStart;
    }

    public static int getFeedingTimeMiddayEnd() {
        return FarmAndCharmNeoForgeConfig.feedingTimeMiddayEnd;
    }

    public static int getFeedingTimeEveningStart() {
        return FarmAndCharmNeoForgeConfig.feedingTimeEveningStart;
    }

    public static int getFeedingTimeEveningEnd() {
        return FarmAndCharmNeoForgeConfig.feedingTimeEveningEnd;
    }

    public static boolean infoTooltipsNeedDungarees() {
        return FarmAndCharmNeoForgeConfig.infoTooltipsNeedDungarees;
    }

    public static boolean showCuttingBoardInfo() {
        return FarmAndCharmNeoForgeConfig.showCuttingBoardInfo;
    }

    public static boolean showMincerInfo() {
        return FarmAndCharmNeoForgeConfig.showMincerInfo;
    }

    public static boolean showCraftingBowlInfo() {
        return FarmAndCharmNeoForgeConfig.showCraftingBowlInfo;
    }

    public static boolean showSiloInfo() {
        return FarmAndCharmNeoForgeConfig.showSiloInfo;
    }

    public static boolean showWaterSprinklerInfo() {
        return FarmAndCharmNeoForgeConfig.showWaterSprinklerInfo;
    }

    public static boolean showScarecrowInfo() {
        return FarmAndCharmNeoForgeConfig.showScarecrowInfo;
    }

    public static boolean showStoveInfo() {
        return FarmAndCharmNeoForgeConfig.showStoveInfo;
    }

    public static boolean showCookingPotInfo() {
        return FarmAndCharmNeoForgeConfig.showCookingPotInfo;
    }

    public static boolean showRoasterInfo() {
        return FarmAndCharmNeoForgeConfig.showRoasterInfo;
    }

    public static int getIronCleaverChops() {
        return FarmAndCharmNeoForgeConfig.ironCleaverChops;
    }

    public static int getDiamondCleaverChops() {
        return FarmAndCharmNeoForgeConfig.diamondCleaverChops;
    }

    public static int getNetheriteCleaverChops() {
        return FarmAndCharmNeoForgeConfig.netheriteCleaverChops;
    }

    public static boolean isCleaverHeadDropsEnabled() {
        return FarmAndCharmNeoForgeConfig.cleaverHeadDrops;
    }

    public static boolean animationsEnabled() {
        return FarmAndCharmNeoForgeConfig.animations;
    }

    public static boolean isCookingExperienceEnabled() {
        return FarmAndCharmNeoForgeConfig.cookingExperience;
    }

    public static float getCookingExperienceMultiplier() {
        return FarmAndCharmNeoForgeConfig.cookingExperienceMultiplier;
    }

    public static int getChickenEffectTickInterval() {
        return FarmAndCharmNeoForgeConfig.chickenEffectTickInterval;
    }

    public static int getChickenEffectEggChance() {
        return FarmAndCharmNeoForgeConfig.chickenEffectEggChance;
    }

    public static int getChickenEffectFeatherChance() {
        return FarmAndCharmNeoForgeConfig.chickenEffectFeatherChance;
    }

    public static int getFeastEffectSatiationInterval() {
        return FarmAndCharmNeoForgeConfig.feastEffectSatiationInterval;
    }

    public static int getFeastEffectSustenanceInterval() {
        return FarmAndCharmNeoForgeConfig.feastEffectSustenanceInterval;
    }

    public static int getFeastEffectHealAmount() {
        return FarmAndCharmNeoForgeConfig.feastEffectHealAmount;
    }

    public static int getSustenanceEffectInterval() {
        return FarmAndCharmNeoForgeConfig.sustenanceEffectInterval;
    }

    public static int getSustenanceEffectHealAmount() {
        return FarmAndCharmNeoForgeConfig.sustenanceEffectHealAmount;
    }

    public static int getSustenanceEffectFoodIncrement() {
        return FarmAndCharmNeoForgeConfig.sustenanceEffectFoodIncrement;
    }

    public static int getSatiationEffectInterval() {
        return FarmAndCharmNeoForgeConfig.satiationEffectInterval;
    }

    public static int getSatiationEffectHealAmount() {
        return FarmAndCharmNeoForgeConfig.satiationEffectHealAmount;
    }

    public static int getNutrition(String itemName) {
        try {
            return switch (itemName) {
                case "oat_pancake" -> FarmAndCharmNeoForgeConfig.OAT_PANCAKE_NUTRITION.get();
                case "roasted_corn" -> FarmAndCharmNeoForgeConfig.ROASTED_CORN_NUTRITION.get();
                case "potato_with_roast_meat" -> FarmAndCharmNeoForgeConfig.POTATO_WITH_ROAST_MEAT_NUTRITION.get();
                case "baked_lamb_ham" -> FarmAndCharmNeoForgeConfig.BAKED_LAMB_HAM_NUTRITION.get();
                case "farmers_breakfast" -> FarmAndCharmNeoForgeConfig.FARMERS_BREAKFAST_NUTRITION.get();
                case "stuffed_chicken" -> FarmAndCharmNeoForgeConfig.STUFFED_CHICKEN_NUTRITION.get();
                case "stuffed_rabbit" -> FarmAndCharmNeoForgeConfig.STUFFED_RABBIT_NUTRITION.get();
                case "grandmothers_strawberry_cake" -> FarmAndCharmNeoForgeConfig.GRANDMOTHERS_STRAWBERRY_CAKE_NUTRITION.get();
                case "farmers_bread" -> FarmAndCharmNeoForgeConfig.FARMERS_BREAD_NUTRITION.get();
                case "farmer_salad" -> FarmAndCharmNeoForgeConfig.FARMER_SALAD_NUTRITION.get();
                case "goulash" -> FarmAndCharmNeoForgeConfig.GOULASH_NUTRITION.get();
                case "simple_tomato_soup" -> FarmAndCharmNeoForgeConfig.SIMPLE_TOMATO_SOUP_NUTRITION.get();
                case "barley_soup" -> FarmAndCharmNeoForgeConfig.BARLEY_SOUP_NUTRITION.get();
                case "onion_soup" -> FarmAndCharmNeoForgeConfig.ONION_SOUP_NUTRITION.get();
                case "potato_soup" -> FarmAndCharmNeoForgeConfig.POTATO_SOUP_NUTRITION.get();
                case "pasta_with_onion_sauce" -> FarmAndCharmNeoForgeConfig.PASTA_WITH_ONION_SAUCE_NUTRITION.get();
                case "corn_grits" -> FarmAndCharmNeoForgeConfig.CORN_GRITS_NUTRITION.get();
                case "mozzarella" -> FarmAndCharmNeoForgeConfig.MOZZARELLA_NUTRITION.get();
                case "oatmeal_with_strawberries" -> FarmAndCharmNeoForgeConfig.OATMEAL_WITH_STRAWBERRIES_NUTRITION.get();
                case "sausage_with_oat_patty" -> FarmAndCharmNeoForgeConfig.SAUSAGE_WITH_OAT_PATTY_NUTRITION.get();
                case "lamb_with_corn" -> FarmAndCharmNeoForgeConfig.LAMB_WITH_CORN_NUTRITION.get();
                case "beef_patty_with_vegetables" -> FarmAndCharmNeoForgeConfig.BEEF_PATTY_WITH_VEGETABLES_NUTRITION.get();
                case "barley_patties_with_potatoes" -> FarmAndCharmNeoForgeConfig.BARLEY_PATTIES_WITH_POTATOES_NUTRITION.get();
                case "bacon_with_eggs" -> FarmAndCharmNeoForgeConfig.BACON_WITH_EGGS_NUTRITION.get();
                case "chicken_wrapped_in_bacon" -> FarmAndCharmNeoForgeConfig.CHICKEN_WRAPPED_IN_BACON_NUTRITION.get();
                case "cooked_salmon" -> FarmAndCharmNeoForgeConfig.COOKED_SALMON_NUTRITION.get();
                case "cooked_cod" -> FarmAndCharmNeoForgeConfig.COOKED_COD_NUTRITION.get();
                case "roasted_chicken" -> FarmAndCharmNeoForgeConfig.ROASTED_CHICKEN_NUTRITION.get();
                default -> 0;
            };
        } catch (IllegalStateException notLoadedYet) {
            return switch (itemName) {
                case "oat_pancake" -> FarmAndCharmNeoForgeConfig.oatPancakeNutrition;
                case "roasted_corn" -> FarmAndCharmNeoForgeConfig.roastedCornNutrition;
                case "potato_with_roast_meat" -> FarmAndCharmNeoForgeConfig.potatoWithRoastMeatNutrition;
                case "baked_lamb_ham" -> FarmAndCharmNeoForgeConfig.bakedLambHamNutrition;
                case "farmers_breakfast" -> FarmAndCharmNeoForgeConfig.farmersBreakfastNutrition;
                case "stuffed_chicken" -> FarmAndCharmNeoForgeConfig.stuffedChickenNutrition;
                case "stuffed_rabbit" -> FarmAndCharmNeoForgeConfig.stuffedRabbitNutrition;
                case "grandmothers_strawberry_cake" -> FarmAndCharmNeoForgeConfig.grandmothersStrawberryCakeNutrition;
                case "farmers_bread" -> FarmAndCharmNeoForgeConfig.farmersBreadNutrition;
                case "farmer_salad" -> FarmAndCharmNeoForgeConfig.farmerSaladNutrition;
                case "goulash" -> FarmAndCharmNeoForgeConfig.goulashNutrition;
                case "simple_tomato_soup" -> FarmAndCharmNeoForgeConfig.simpleTomatoSoupNutrition;
                case "barley_soup" -> FarmAndCharmNeoForgeConfig.barleySoupNutrition;
                case "onion_soup" -> FarmAndCharmNeoForgeConfig.onionSoupNutrition;
                case "potato_soup" -> FarmAndCharmNeoForgeConfig.potatoSoupNutrition;
                case "pasta_with_onion_sauce" -> FarmAndCharmNeoForgeConfig.pastaWithOnionSauceNutrition;
                case "corn_grits" -> FarmAndCharmNeoForgeConfig.cornGritsNutrition;
                case "mozzarella" -> FarmAndCharmNeoForgeConfig.mozzarellaNutrition;
                case "oatmeal_with_strawberries" -> FarmAndCharmNeoForgeConfig.oatmealWithStrawberriesNutrition;
                case "sausage_with_oat_patty" -> FarmAndCharmNeoForgeConfig.sausageWithOatPattyNutrition;
                case "lamb_with_corn" -> FarmAndCharmNeoForgeConfig.lambWithCornNutrition;
                case "beef_patty_with_vegetables" -> FarmAndCharmNeoForgeConfig.beefPattyWithVegetablesNutrition;
                case "barley_patties_with_potatoes" -> FarmAndCharmNeoForgeConfig.barleyPattiesWithPotatoesNutrition;
                case "bacon_with_eggs" -> FarmAndCharmNeoForgeConfig.baconWithEggsNutrition;
                case "chicken_wrapped_in_bacon" -> FarmAndCharmNeoForgeConfig.chickenWrappedInBaconNutrition;
                case "cooked_salmon" -> FarmAndCharmNeoForgeConfig.cookedSalmonNutrition;
                case "cooked_cod" -> FarmAndCharmNeoForgeConfig.cookedCodNutrition;
                case "roasted_chicken" -> FarmAndCharmNeoForgeConfig.roastedChickenNutrition;
                default -> 0;
            };
        }
    }

    public static float getSaturation(String itemName) {
        try {
            return switch (itemName) {
                case "oat_pancake" -> FarmAndCharmNeoForgeConfig.OAT_PANCAKE_SATURATION.get().floatValue();
                case "roasted_corn" -> FarmAndCharmNeoForgeConfig.ROASTED_CORN_SATURATION.get().floatValue();
                case "potato_with_roast_meat" -> FarmAndCharmNeoForgeConfig.POTATO_WITH_ROAST_MEAT_SATURATION.get().floatValue();
                case "baked_lamb_ham" -> FarmAndCharmNeoForgeConfig.BAKED_LAMB_HAM_SATURATION.get().floatValue();
                case "farmers_breakfast" -> FarmAndCharmNeoForgeConfig.FARMERS_BREAKFAST_SATURATION.get().floatValue();
                case "stuffed_chicken" -> FarmAndCharmNeoForgeConfig.STUFFED_CHICKEN_SATURATION.get().floatValue();
                case "stuffed_rabbit" -> FarmAndCharmNeoForgeConfig.STUFFED_RABBIT_SATURATION.get().floatValue();
                case "grandmothers_strawberry_cake" -> FarmAndCharmNeoForgeConfig.GRANDMOTHERS_STRAWBERRY_CAKE_SATURATION.get().floatValue();
                case "farmers_bread" -> FarmAndCharmNeoForgeConfig.FARMERS_BREAD_SATURATION.get().floatValue();
                case "farmer_salad" -> FarmAndCharmNeoForgeConfig.FARMER_SALAD_SATURATION.get().floatValue();
                case "goulash" -> FarmAndCharmNeoForgeConfig.GOULASH_SATURATION.get().floatValue();
                case "simple_tomato_soup" -> FarmAndCharmNeoForgeConfig.SIMPLE_TOMATO_SOUP_SATURATION.get().floatValue();
                case "barley_soup" -> FarmAndCharmNeoForgeConfig.BARLEY_SOUP_SATURATION.get().floatValue();
                case "onion_soup" -> FarmAndCharmNeoForgeConfig.ONION_SOUP_SATURATION.get().floatValue();
                case "potato_soup" -> FarmAndCharmNeoForgeConfig.POTATO_SOUP_SATURATION.get().floatValue();
                case "pasta_with_onion_sauce" -> FarmAndCharmNeoForgeConfig.PASTA_WITH_ONION_SAUCE_SATURATION.get().floatValue();
                case "corn_grits" -> FarmAndCharmNeoForgeConfig.CORN_GRITS_SATURATION.get().floatValue();
                case "mozzarella" -> FarmAndCharmNeoForgeConfig.MOZZARELLA_SATURATION.get().floatValue();
                case "oatmeal_with_strawberries" -> FarmAndCharmNeoForgeConfig.OATMEAL_WITH_STRAWBERRIES_SATURATION.get().floatValue();
                case "sausage_with_oat_patty" -> FarmAndCharmNeoForgeConfig.SAUSAGE_WITH_OAT_PATTY_SATURATION.get().floatValue();
                case "lamb_with_corn" -> FarmAndCharmNeoForgeConfig.LAMB_WITH_CORN_SATURATION.get().floatValue();
                case "beef_patty_with_vegetables" -> FarmAndCharmNeoForgeConfig.BEEF_PATTY_WITH_VEGETABLES_SATURATION.get().floatValue();
                case "barley_patties_with_potatoes" -> FarmAndCharmNeoForgeConfig.BARLEY_PATTIES_WITH_POTATOES_SATURATION.get().floatValue();
                case "bacon_with_eggs" -> FarmAndCharmNeoForgeConfig.BACON_WITH_EGGS_SATURATION.get().floatValue();
                case "chicken_wrapped_in_bacon" -> FarmAndCharmNeoForgeConfig.CHICKEN_WRAPPED_IN_BACON_SATURATION.get().floatValue();
                case "cooked_salmon" -> FarmAndCharmNeoForgeConfig.COOKED_SALMON_SATURATION.get().floatValue();
                case "cooked_cod" -> FarmAndCharmNeoForgeConfig.COOKED_COD_SATURATION.get().floatValue();
                case "roasted_chicken" -> FarmAndCharmNeoForgeConfig.ROASTED_CHICKEN_SATURATION.get().floatValue();
                default -> 0.0f;
            };
        } catch (IllegalStateException notLoadedYet) {
            return switch (itemName) {
                case "oat_pancake" -> (float) FarmAndCharmNeoForgeConfig.oatPancakeSaturation;
                case "roasted_corn" -> (float) FarmAndCharmNeoForgeConfig.roastedCornSaturation;
                case "potato_with_roast_meat" -> (float) FarmAndCharmNeoForgeConfig.potatoWithRoastMeatSaturation;
                case "baked_lamb_ham" -> (float) FarmAndCharmNeoForgeConfig.bakedLambHamSaturation;
                case "farmers_breakfast" -> (float) FarmAndCharmNeoForgeConfig.farmersBreakfastSaturation;
                case "stuffed_chicken" -> (float) FarmAndCharmNeoForgeConfig.stuffedChickenSaturation;
                case "stuffed_rabbit" -> (float) FarmAndCharmNeoForgeConfig.stuffedRabbitSaturation;
                case "grandmothers_strawberry_cake" -> (float) FarmAndCharmNeoForgeConfig.grandmothersStrawberryCakeSaturation;
                case "farmers_bread" -> (float) FarmAndCharmNeoForgeConfig.farmersBreadSaturation;
                case "farmer_salad" -> (float) FarmAndCharmNeoForgeConfig.farmerSaladSaturation;
                case "goulash" -> (float) FarmAndCharmNeoForgeConfig.goulashSaturation;
                case "simple_tomato_soup" -> (float) FarmAndCharmNeoForgeConfig.simpleTomatoSoupSaturation;
                case "barley_soup" -> (float) FarmAndCharmNeoForgeConfig.barleySoupSaturation;
                case "onion_soup" -> (float) FarmAndCharmNeoForgeConfig.onionSoupSaturation;
                case "potato_soup" -> (float) FarmAndCharmNeoForgeConfig.potatoSoupSaturation;
                case "pasta_with_onion_sauce" -> (float) FarmAndCharmNeoForgeConfig.pastaWithOnionSauceSaturation;
                case "corn_grits" -> (float) FarmAndCharmNeoForgeConfig.cornGritsSaturation;
                case "mozzarella" -> (float) FarmAndCharmNeoForgeConfig.mozzarellaSaturation;
                case "oatmeal_with_strawberries" -> (float) FarmAndCharmNeoForgeConfig.oatmealWithStrawberriesSaturation;
                case "sausage_with_oat_patty" -> (float) FarmAndCharmNeoForgeConfig.sausageWithOatPattySaturation;
                case "lamb_with_corn" -> (float) FarmAndCharmNeoForgeConfig.lambWithCornSaturation;
                case "beef_patty_with_vegetables" -> (float) FarmAndCharmNeoForgeConfig.beefPattyWithVegetablesSaturation;
                case "barley_patties_with_potatoes" -> (float) FarmAndCharmNeoForgeConfig.barleyPattiesWithPotatoesSaturation;
                case "bacon_with_eggs" -> (float) FarmAndCharmNeoForgeConfig.baconWithEggsSaturation;
                case "chicken_wrapped_in_bacon" -> (float) FarmAndCharmNeoForgeConfig.chickenWrappedInBaconSaturation;
                case "cooked_salmon" -> (float) FarmAndCharmNeoForgeConfig.cookedSalmonSaturation;
                case "cooked_cod" -> (float) FarmAndCharmNeoForgeConfig.cookedCodSaturation;
                case "roasted_chicken" -> (float) FarmAndCharmNeoForgeConfig.roastedChickenSaturation;
                default -> 0.0f;
            };
        }
    }

    public static boolean isFirefliesEnabled() {
        return FarmAndCharmNeoForgeConfig.enableFireflies;
    }
}
