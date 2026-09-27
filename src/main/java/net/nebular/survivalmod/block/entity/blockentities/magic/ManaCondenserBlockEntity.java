package net.nebular.survivalmod.block.entity.blockentities.magic;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.nebular.survivalmod.block.custom.magic_blocks.CopperConnector;
import net.nebular.survivalmod.block.entity.ModBlockEntity;

public class ManaCondenserBlockEntity extends ConnectorBlockEntity{
    public ManaCondenserBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntity.MANA_CONDENSER_ENTITY, worldPosition, blockState);
    }

    public static void manaCondenserTick(Level level, BlockPos pos, ManaCondenserBlockEntity entity, BlockState state) {
        entity.ticksSinceLast++;
        if (entity.ticksSinceLast == 20)return;
        entity.ticksSinceLast = 0;

        int addedMana = (int) Math.floor((double) 10 - ((164 + pos.offset(0, -100, 0).getY()) / 38.4));

        if(entity.getMana() != entity.getMaxMana()) {
            entity.setMana(Math.min(entity.getMana() + addedMana, entity.getMaxMana()));
        }

        if(entity.getMana() > 0) {entity.poweredTicks = 4;}
        if(entity.poweredTicks > 0){entity.poweredTicks--;}

        if(level.getBlockEntity(entity.getConnectedPos()) instanceof ConnectorBlockEntity connectorBlock) {
            moveMana(entity, connectorBlock, level, pos);
        }else{
            checkConnected(entity);
        }
    }
}
