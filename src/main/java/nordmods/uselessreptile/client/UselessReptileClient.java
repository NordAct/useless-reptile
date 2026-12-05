package nordmods.uselessreptile.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import nordmods.uselessreptile.UselessReptile;
import nordmods.uselessreptile.client.config.URClientConfig;
import nordmods.uselessreptile.client.init.*;
import nordmods.uselessreptile.client.util.CurrentFluteModeProperty;

@Environment(EnvType.CLIENT)
public class UselessReptileClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Registry.register(BuiltInClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, UselessReptile.id("current_flute_mode"), CurrentFluteModeProperty.TYPE);
        URAtlases.init();
        URClientConfig.init();
        URRenderers.init();
        URGuiPipeline.init();
        URKeyMappings.init();
        URClientPayloadHandlers.init();
        URHudElements.init();
        URClientModEvents.init();
    }
}