package com.hzokbe.sound;

import com.hzokbe.Osaka;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static SoundEvent AYUMU_KASUGA_AMBIENT;

    public static SoundEvent AYUMU_KASUGA_HURT;

    public static SoundEvent AYUMU_KASUGA_DEATH;

    private static SoundEvent registerSound(String path) {
        var id = Identifier.fromNamespaceAndPath(Osaka.MOD_ID, path);

        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void register() {
        AYUMU_KASUGA_AMBIENT = registerSound("entity.ayumu_kasuga.ambient");

        AYUMU_KASUGA_HURT = registerSound("entity.ayumu_kasuga.hurt");

        AYUMU_KASUGA_DEATH = registerSound("entity.ayumu_kasuga.death");

        Osaka.LOGGER.info("Registered sounds");
    }
}
