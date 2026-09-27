package net.nebular.survivalmod.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.nebular.survivalmod.block.entity.ModBlockEntity;
import net.nebular.survivalmod.block.entity.blockentities.BrewingCauldronBlockEntity;
import net.nebular.survivalmod.specialTasks.GlobalMaps;
import org.jspecify.annotations.Nullable;

import java.util.Map;

public class BrewingCauldron extends BaseEntityBlock {

    public BrewingCauldron(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(BrewingCauldron::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BrewingCauldronBlockEntity(pos, state);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston) {
        updateHeat(level, pos);
    }

    private void updateHeat(Level level, BlockPos pos){
        Block below = level.getBlockState(pos.offset(0, -1, 0)).getBlock();
        if(level.getBlockEntity(pos) instanceof BrewingCauldronBlockEntity brewingCauldronBlock){
            brewingCauldronBlock.setHeat(GlobalMaps.heatMap.getOrDefault(below, 0));
        }
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        updateHeat(level, pos);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack destroyedWith) {
        if(level.getBlockEntity(pos) instanceof BrewingCauldronBlockEntity brewingCauldronBlock){
            brewingCauldronBlock.drops();
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if(!level.isClientSide()) {
            if(level.getBlockEntity(pos) instanceof BrewingCauldronBlockEntity brewingCauldronBlock) {
                player.openMenu(brewingCauldronBlock);
            }
        }


        return InteractionResult.SUCCESS;
    }



    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if(level.isClientSide()) {
            return null;
        }

        return createTickerHelper(type, ModBlockEntity.BREWING_CAULDRON_ENTITY, (level1, pos, state, entity) -> entity.tick(level1, pos, state));
    }
}
