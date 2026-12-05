package net.nebular.nebulosacraft.block.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.block.entity.blockentities.magic.*;

public class ModBlockEntity {
    public static final BlockEntityType<PedestalBlockEntity> PEDESTAL =
            register("pedestal", PedestalBlockEntity::new, ModBlocks.PEDESTAL);

    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }

    public static void registerModBlockEntities() {
        NebulosaCraft.LOGGER.info("Register Mod Block for " + NebulosaCraft.MOD_ID);
    }
}
