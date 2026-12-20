package com.hzokbe;

import com.hzokbe.entity.ModEntities;
import com.hzokbe.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Osaka implements ModInitializer {
    public static final String MOD_ID = "osaka";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {}", MOD_ID);

        ModEntities.register();

        ModSounds.register();
    }
}
