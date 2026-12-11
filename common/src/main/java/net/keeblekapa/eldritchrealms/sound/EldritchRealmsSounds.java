package net.keeblekapa.eldritchrealms.sound;

import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.registry.EldritchRealmsRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;

public class EldritchRealmsSounds {

    public static final SoundEvent ELDRITCH_REALMS_DIMENSION_AMBIENCE =
            registerSoundEvent("eldritch_realms_dimension_ambience");

    public static final SoundEvent TUFF_BRICKS_PLACE =
            registerSoundEvent("tuff_bricks_place");

    public static final SoundEvent TUFF_BRICKS_STEP =
            registerSoundEvent("tuff_bricks_step");

    public static final SoundType TUFF_BRICK_SOUNDS =
            new SoundType(
                    1f,
                    1f,
                    TUFF_BRICKS_PLACE,
                    TUFF_BRICKS_STEP,
                    TUFF_BRICKS_PLACE,
                    SoundEvents.TUFF_HIT,
                    SoundEvents.TUFF_FALL
            );



    private static SoundEvent registerSoundEvent(String name) {
        ResourceLocation id = new ResourceLocation(EldritchRealms.MOD_ID, name);
        SoundEvent sound = SoundEvent.createVariableRangeEvent(id);
        EldritchRealmsRegistries.SOUNDS.register(name, () -> sound);

        return sound;
    }

    public static void registerSounds() {
        EldritchRealms.LOGGER.info("Registering Sounds for " + EldritchRealms.MOD_ID);
    }
}
