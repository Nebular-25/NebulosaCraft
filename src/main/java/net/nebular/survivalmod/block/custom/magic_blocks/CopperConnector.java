package net.nebular.survivalmod.block.custom.magic_blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.nebular.survivalmod.block.entity.ModBlockEntity;
import net.nebular.survivalmod.block.entity.blockentities.BrewingCauldronBlockEntity;
import net.nebular.survivalmod.block.entity.blockentities.magic.ConnectorBlockEntity;
import net.nebular.survivalmod.item.ModItems;
import org.jspecify.annotations.Nullable;

public class CopperConnector extends BaseEntityBlock {
    public static final BooleanProperty POWERED = BooleanProperty.create("powered");

    public CopperConnector(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if(player.getUsedItemHand().equals(InteractionHand.MAIN_HAND)){
            if(!player.getMainHandItem().getItem().equals(ModItems.CHROMERITE_DUSTED_STICK)) {
                if(level.getBlockEntity(pos) instanceof ConnectorBlockEntity connectorBlock) {
                    player.sendOverlayMessage(Component.literal("Mana: " + connectorBlock.mana + "/" + connectorBlock.maxMana));

                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(CopperConnector::new);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ConnectorBlockEntity(pos, state);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (level.getBlockEntity(pos) instanceof ConnectorBlockEntity connectorBlock) {
            connectorBlock.setMaxMana(5);
            connectorBlock.setManaTransfer(1);
        }
    }

    public static int getLuminance(BlockState state) {
            if (state.getValue(POWERED)) {
                return 10;
            } else {
                return 0;
            }
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(POWERED, false);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(POWERED);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        return createTickerHelper(type, ModBlockEntity.CONNECTOR_ENTITY, (level1, pos,state, entity) -> ConnectorBlockEntity.tick(level1, pos, entity, state));
    }
}
