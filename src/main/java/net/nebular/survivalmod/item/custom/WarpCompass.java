package net.nebular.survivalmod.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.nebular.survivalmod.block.entity.blockentities.magic.ConnectorBlockEntity;
import net.nebular.survivalmod.datagen.advancements.ModCriterions;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.components.ModComponents;
import net.nebular.survivalmod.components.WarpStoneComponent;
import net.nebular.survivalmod.item.ModItems;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

public class WarpCompass extends Item {
    public WarpCompass(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player.getItemInHand(hand).get(ModComponents.WarpStoneData) != null) {
            ItemStack itemStack = player.getItemInHand(hand);
            if (itemStack.getItem() == ModItems.WARP_COMPASS) {
                if (itemStack.get(ModComponents.WarpStoneData).warpPos().size() > 0) {
                    int selectedWarp = itemStack.get(ModComponents.WarpStoneData).selectedWarp();
                    List<BlockPos> warpPos = new ArrayList<>(Collections.emptyList());
                    warpPos.addAll(itemStack.get(ModComponents.WarpStoneData).warpPos());

                    List<String> warpNames = new ArrayList<>(Collections.emptyList());
                    warpNames.addAll(itemStack.get(ModComponents.WarpStoneData).warpName());

                    if (player.isShiftKeyDown()) {
                        player.playSound(SoundEvents.LODESTONE_COMPASS_LOCK);
                        selectedWarp += 1;
                        if (selectedWarp > warpPos.size() - 1) {
                            selectedWarp = 0;
                        }

                        MutableComponent actionbarText = Component.literal("Position: " + warpPos.get(selectedWarp).getX() + " " + warpPos.get(selectedWarp).getY() + " " + warpPos.get(selectedWarp).getZ() + " Name: " + warpNames.get(selectedWarp))
                                .withStyle(ChatFormatting.BLUE);

                        player.sendOverlayMessage(actionbarText);
                        itemStack.set(ModComponents.WarpStoneData, new WarpStoneComponent(warpPos, warpNames, selectedWarp, true));

                        return InteractionResult.PASS;
                    } else {
                        GlobalPos pos = new GlobalPos(level.dimension(), warpPos.get(selectedWarp));
                            if ((level.getBlockEntity(pos.pos().offset(0, -1, 0)) instanceof ConnectorBlockEntity copperConnector)&&
                                    level.getBlockState(pos.pos().offset(0, -1, 0)).getBlock().equals(ModBlocks.WARPSTONE)) {
                                if(copperConnector.getMana() != 1500){
                                    player.playSound(SoundEvents.ITEM_BREAK.value());
                                    return InteractionResult.FAIL;
                                }
                                if (player instanceof ServerPlayer serverPlayer) {
                                    ModCriterions.USE_WARP_COMPASS.trigger(serverPlayer);
                                }
                                copperConnector.setMana(0);
                                player.setPos(Vec3.atCenterOf(warpPos.get(selectedWarp)));
                                player.playSound(SoundEvents.PLAYER_TELEPORT);
                            }else{
                                if(!level.getBlockState(warpPos.get(selectedWarp).offset(0, -1, 0)).getBlock().equals(ModBlocks.WARPSTONE)) {
                                    if (warpPos.size() == 1) {
                                        itemStack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, false);
                                        itemStack.remove(ModComponents.WarpStoneData);
                                    } else {
                                        warpPos.remove(selectedWarp);
                                        warpNames.remove(selectedWarp);
                                        itemStack.set(ModComponents.WarpStoneData, new WarpStoneComponent(warpPos, warpNames, 0, true));
                                    }
                                    player.playSound(SoundEvents.ITEM_BREAK.value());
                                }
                            }
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.FAIL;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> textConsumer, TooltipFlag tooltipFlag) {
        if(itemStack.get(ModComponents.WarpStoneData) != null) {
        int selectedWarp = itemStack.get(ModComponents.WarpStoneData).selectedWarp();
        List<BlockPos> warpPos = itemStack.get(ModComponents.WarpStoneData).warpPos();
        List<String> warpName = itemStack.get(ModComponents.WarpStoneData).warpName();
            for (int i = 0; i < warpPos.size(); i++) {
                if (i == selectedWarp) {
                    textConsumer.accept(Component.literal("Position: " + warpPos.get(i).getX() + " " + warpPos.get(i).getY() + " " + warpPos.get(i).getZ()+ " Name: " + warpName.get(i)).withStyle(ChatFormatting.BLUE, ChatFormatting.BOLD));
                } else {
                    textConsumer.accept(Component.literal("Position: " + warpPos.get(i).getX() + " " + warpPos.get(i).getY() + " " + warpPos.get(i).getZ()+ " Name: " + warpName.get(i)).withStyle(ChatFormatting.GRAY));
                }
            }
        }
    }
}
