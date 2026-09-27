package net.nebular.survivalmod.block.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.block.entity.blockentities.BrewingCauldronBlockEntity;
import net.nebular.survivalmod.block.entity.blockentities.magic.ConnectorBlockEntity;
import net.nebular.survivalmod.block.entity.blockentities.magic.ManaCondenserBlockEntity;
import net.nebular.survivalmod.block.entity.blockentities.magic.ManaTurbineBlockEntity;

public class ModBlockEntity {
    public static final BlockEntityType<BrewingCauldronBlockEntity> BREWING_CAULDRON_ENTITY =
            register("brewing_cauldron", BrewingCauldronBlockEntity::new, ModBlocks.BREWING_CAULDRON);
    public static final BlockEntityType<ConnectorBlockEntity> CONNECTOR_ENTITY =
            register("connector", ConnectorBlockEntity::new, ModBlocks.COPPER_CONNECTOR, ModBlocks.WARPSTONE);
    public static final BlockEntityType<ManaCondenserBlockEntity> MANA_CONDENSER_ENTITY =
            register("mana_condenser", ManaCondenserBlockEntity::new, ModBlocks.MANA_CONDENSER);
    public static final BlockEntityType<ManaTurbineBlockEntity> MANA_TURBINE_ENTITY =
            register("mana_turbine", ManaTurbineBlockEntity::new, ModBlocks.MANA_TURBINE);

    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }

    public static void registerModBlockEntities() {
        SurvivalMod.LOGGER.info("Register Mod Block for " + SurvivalMod.MOD_ID);
    }
}
