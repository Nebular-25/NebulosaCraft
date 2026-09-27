package net.nebular.survivalmod.block.entity.blockentities.magic;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.nebular.survivalmod.block.entity.ModBlockEntity;

public class ManaTurbineBlockEntity extends ConnectorBlockEntity{
    public ManaTurbineBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntity.MANA_TURBINE_ENTITY, worldPosition, blockState);
    }

    public static void manaTurbineTick(Level level, BlockPos pos, ManaTurbineBlockEntity entity, BlockState state) {
        entity.ticksSinceLast++;
        if (entity.ticksSinceLast == 20)return;
        entity.ticksSinceLast = 0;

        int collectChance = 0;

        for(int x = -1; x < 1; x++) {
            for(int y = -1; y < 1; y++) {
                for(int z = -1; z < 1; z++) {
                    if(pos.offset(x,y,z) != pos){
                        collectChance = collectChance + checkAddedChance(level, pos, x,y,z);
                    }
                }
            }
        }
        if(entity.getMana() < entity.getMaxMana()) {
            if((Math.random() * 60) < collectChance) {
                entity.setMana(entity.getMana() + 1);
            }
        }

        if(entity.getMana() > 0) {entity.poweredTicks = 4;}
        if(entity.poweredTicks > 0){entity.poweredTicks--;}
        if(level.getBlockEntity(entity.getConnectedPos()) instanceof ConnectorBlockEntity connectorBlock) {
            moveMana(entity, connectorBlock, level, pos);
        }else{
            checkConnected(entity);
        }
    }

    public static int checkAddedChance(Level level, BlockPos center, int x, int y, int z){
        if(level.getBlockState(center.offset(x,y,z)).getBlock().equals(Blocks.WATER)){
            return 1;
        }
        return 0;
    }
}
