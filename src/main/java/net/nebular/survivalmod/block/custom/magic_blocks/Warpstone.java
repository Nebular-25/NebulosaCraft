package net.nebular.survivalmod.block.custom.magic_blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.nebular.survivalmod.specialTasks.GlobalTasks;
import net.nebular.survivalmod.block.entity.blockentities.magic.ConnectorBlockEntity;
import net.nebular.survivalmod.components.ModComponents;
import net.nebular.survivalmod.components.WarpStoneComponent;
import net.nebular.survivalmod.item.ModItems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Warpstone extends CopperConnector {
    public Warpstone(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        pos = pos.offset(0, 1, 0);
        if(itemStack.getItem().equals(ModItems.WARP_COMPASS)){
            if(itemStack.get(ModComponents.WarpStoneData) == null){

                String name = "Warpstone I";

                List<BlockPos> warpPos = List.of(pos);
                List<String> warpNames = List.of(name);
                itemStack.set(ModComponents.WarpStoneData, new WarpStoneComponent(warpPos, warpNames, 0, true));
                itemStack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
            }else {
                if (!Objects.requireNonNull(itemStack.get(ModComponents.WarpStoneData)).warpPos().contains(pos) && !(itemStack.get(ModComponents.WarpStoneData).warpPos().size() > 5)) {

                    String name = "Warpstone " + GlobalTasks.toRoman(itemStack.get(ModComponents.WarpStoneData).warpName().size() + 1);

                    List<BlockPos> warpPos = new ArrayList<>(Collections.emptyList());
                    warpPos.addAll(itemStack.get(ModComponents.WarpStoneData).warpPos());
                    warpPos.add(pos);

                    List<String> warpNames = new ArrayList<>(Collections.emptyList());
                    warpNames.addAll(itemStack.get(ModComponents.WarpStoneData).warpName());
                    warpNames.add(name);

                    itemStack.set(ModComponents.WarpStoneData, new WarpStoneComponent(warpPos, warpNames, 0, true));
                }else{
                    player.playSound(SoundEvents.ITEM_BREAK.value());
                    return InteractionResult.SUCCESS;
                }
            }
            player.playSound(SoundEvents.LODESTONE_COMPASS_LOCK);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (level.getBlockEntity(pos) instanceof ConnectorBlockEntity copperConnector) {
            if(copperConnector.getMana() == 1500 && random.nextInt(5) == 0) {
                level.playLocalSound(pos, SoundEvents.BEACON_AMBIENT, SoundSource.BLOCKS, 1f, 1f, true);
            }
        }
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (level.getBlockEntity(pos) instanceof ConnectorBlockEntity connectorBlock) {
            connectorBlock.setMaxMana(1500);
            connectorBlock.setManaTransfer(10);
        }
    }

}
