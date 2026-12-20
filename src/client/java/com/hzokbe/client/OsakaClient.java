package com.hzokbe.client;

import com.hzokbe.Osaka;
import com.hzokbe.client.renderer.AyumuKasugaRenderer;
import com.hzokbe.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class OsakaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Osaka.LOGGER.info("Initializing {} client", Osaka.MOD_ID);

        EntityRenderers.register(
                BuiltInClientRegistries.ENTITY_RENDERER,
                ModEntities.AYUMU_KASUGA,
                AyumuKasugaRenderer::new
        );
    }
}
