package net.nebular.survivalmod.block;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.nebular.survivalmod.SurvivalMod;

public class ModBlockEntities extends BlockEntity {
    public ModBlockEntities(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type,pos, state);
    }
    public static final BlockEntityType<BrushableBlockEntity> SUSPICIOUS_ICE_BLOCK_ENTITY =
            register("suspicious_ice", BrushableBlockEntity::new, ModBlocks.SUSPICIOUS_ICE);

    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ){
        Identifier id = Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }
}
