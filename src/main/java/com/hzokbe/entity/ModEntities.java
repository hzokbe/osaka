package com.hzokbe.entity;

import com.hzokbe.Osaka;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> AYUMU_KASUGA_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Osaka.MOD_ID, "ayumu_kasuga")
    );

    public static final EntityType<AyumuKasuga> AYUMU_KASUGA = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            AYUMU_KASUGA_KEY,
            EntityType.Builder.of(AyumuKasuga::new, MobCategory.CREATURE).sized(0.6F, 1.8F).build(AYUMU_KASUGA_KEY)
    );

    public static void register() {
        FabricDefaultAttributeRegistry.register(AYUMU_KASUGA, AyumuKasuga.createAttributes());

        Osaka.LOGGER.info("Registered entities");
    }
}
