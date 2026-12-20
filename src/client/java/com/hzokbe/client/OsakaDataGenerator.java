package com.hzokbe.client;

import com.hzokbe.Osaka;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class OsakaDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        Osaka.LOGGER.info("Initializing {} data generator", Osaka.MOD_ID);
    }
}
