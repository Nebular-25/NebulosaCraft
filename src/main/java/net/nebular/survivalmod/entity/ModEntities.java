package net.nebular.survivalmod.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.entity.custom.LevaboEntity;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> LEVABO_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "levabo"));

    public static final EntityType<LevaboEntity> LEVABO = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "levabo"),
            EntityType.Builder.of(LevaboEntity::new, MobCategory.CREATURE).sized(0.75f, 1.5f).build(LEVABO_KEY));


    public static void registerModEntities() {
        SurvivalMod.LOGGER.info("Registering Mod Entities for " + SurvivalMod.MOD_ID);
    }
}
