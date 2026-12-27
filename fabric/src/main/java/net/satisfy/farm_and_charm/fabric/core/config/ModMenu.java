package net.satisfy.farm_and_charm.fabric.core.config;

import net.satisfy.farm_and_charm.FarmAndCharm;
import net.satisfy.foundation.client.gui.LetsDoConfigScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.autoconfig.AutoConfig;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class ModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new LetsDoConfigScreen(parent, FarmAndCharm.MOD_ID, screen -> AutoConfig.getConfigScreen(FarmAndCharmFabricConfig.class, screen).get());
    }
}