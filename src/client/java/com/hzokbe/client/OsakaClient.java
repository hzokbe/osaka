package com.hzokbe.client;

import com.hzokbe.Osaka;
import net.fabricmc.api.ClientModInitializer;

public class OsakaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Osaka.LOGGER.info("Initializing {} client", Osaka.MOD_ID);
    }
}
