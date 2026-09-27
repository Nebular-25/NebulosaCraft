package net.nebular.survivalmod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.nebular.survivalmod.block.entity.blockentities.magic.ConnectorBlockEntity;
import net.nebular.survivalmod.components.ConnectingComponent;
import net.nebular.survivalmod.components.ModComponents;
import org.jspecify.annotations.Nullable;

public class ChromeriteDustedStick extends Item {
    public ChromeriteDustedStick(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        boolean connecting = false;
        if (itemStack.get(ModComponents.ConnectingData) != null) {
            connecting = itemStack.get(ModComponents.ConnectingData).connected();
        }
        itemStack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, connecting);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        ItemStack item = context.getItemInHand();
        Player player = context.getPlayer();
        boolean connecting = false;
        BlockPos connectingPos = BlockPos.ZERO;
        if (item.get(ModComponents.ConnectingData) != null) {
            connecting = item.get(ModComponents.ConnectingData).connected();
            connectingPos = item.get(ModComponents.ConnectingData).pos();
        }
        if (player.isShiftKeyDown()) {
            if (connecting) {
                level.playLocalSound(pos, SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.BLOCKS, 1f, 1f, true);
                item.set(ModComponents.ConnectingData, new ConnectingComponent(BlockPos.ZERO, false));
            }else{
                if (level.getBlockEntity(pos) instanceof ConnectorBlockEntity connectorBlock) {
                    level.playLocalSound(pos, SoundEvents.BEACON_DEACTIVATE, SoundSource.BLOCKS, 1f, 1f, true);
                    connectorBlock.setConnectedPos(BlockPos.ZERO);
                }
            }
            return InteractionResult.SUCCESS;
        }
        if (level.getBlockEntity(pos) instanceof ConnectorBlockEntity connectorBlock) {
            if (!connecting) {
                level.playLocalSound(pos, SoundEvents.AMETHYST_BLOCK_PLACE, SoundSource.BLOCKS, 1f, 1f, true);
                item.set(ModComponents.ConnectingData, new ConnectingComponent(pos, true));
            } else {
                if (level.getBlockEntity(connectingPos) instanceof ConnectorBlockEntity oldConnectorBlock) {
                    if (!pos.equals(connectingPos) && !connectorBlock.getConnectedPos().equals(connectingPos) && isInDistant(pos, connectingPos, 32)) {
                        connectBlocks(level, pos, item, oldConnectorBlock);
                    } else {
                        return InteractionResult.PASS;
                    }
                }
            }
            item.hurtAndBreak(1, player, player.getUsedItemHand());
            player.awardStat(Stats.ITEM_USED.get(this));
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private void connectBlocks(Level level, BlockPos pos, ItemStack item, ConnectorBlockEntity oldConnectorBlock) {
        level.playLocalSound(pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1f, 1f, true);
        item.set(ModComponents.ConnectingData, new ConnectingComponent(BlockPos.ZERO, false));
        oldConnectorBlock.setConnectedPos(pos);
    }

    private static boolean isInDistant(BlockPos start, BlockPos end, int maxDistant){
        Vec3 startVec = Vec3.atCenterOf(start);
        Vec3 endVec = Vec3.atCenterOf(end);

        Vec3 diff = endVec.subtract(startVec);
        double distance = diff.length();
        return distance < maxDistant;
    }
}
