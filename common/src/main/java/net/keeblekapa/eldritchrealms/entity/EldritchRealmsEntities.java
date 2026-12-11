package net.keeblekapa.eldritchrealms.entity;

import dev.architectury.registry.level.entity.EntityAttributeRegistry;
import dev.architectury.registry.registries.RegistrySupplier;
import net.keeblekapa.eldritchrealms.EldritchRealms;
import net.keeblekapa.eldritchrealms.entity.custom.GlimmerSporeEntity;
import net.keeblekapa.eldritchrealms.entity.custom.GloomSporeEntity;
import net.keeblekapa.eldritchrealms.registry.EldritchRealmsRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class EldritchRealmsEntities {
    public static final RegistrySupplier<EntityType<GloomSporeEntity>> GLOOM_SPORE =
            EldritchRealmsRegistries.ENTITIES.register("gloom_spore", () ->
                    EntityType.Builder.<GloomSporeEntity>of(GloomSporeEntity::new, MobCategory.MONSTER)
                            .sized(0.25F, 0.25F).build(EldritchRealms.MOD_ID + ":gloom_spore"));

    public static final RegistrySupplier<EntityType<GlimmerSporeEntity>> GLIMMER_SPORE =
            EldritchRealmsRegistries.ENTITIES.register("glimmer_spore", () ->
                    EntityType.Builder.<GlimmerSporeEntity>of(GlimmerSporeEntity::new, MobCategory.CREATURE)
                            .sized(0.25F, 0.25F).build(EldritchRealms.MOD_ID + ":glimmer_spore"));

    public static void registerEntities() {
        EldritchRealms.LOGGER.info("Registering entities for " + EldritchRealms.MOD_ID);
    }

    public static void registerAttributes() {
        EntityAttributeRegistry.register(GLOOM_SPORE, GloomSporeEntity::createAttributes);
        EntityAttributeRegistry.register(GLIMMER_SPORE, GlimmerSporeEntity::createAttributes);
    }
}
