package net.nebular.survivalmod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.nebular.survivalmod.components.ModComponents;
import net.nebular.survivalmod.components.WarpStoneComponent;
import net.nebular.survivalmod.item.ModItems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Warpstone extends Block {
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
                itemStack.set(ModComponents.WarpStoneData, new WarpStoneComponent(warpPos, warpNames, 0));
                itemStack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
            }else {
                if (!Objects.requireNonNull(itemStack.get(ModComponents.WarpStoneData)).warpPos().contains(pos) && !(itemStack.get(ModComponents.WarpStoneData).warpPos().size() > 5)) {

                    String name = "Warpstone " + toRoman(itemStack.get(ModComponents.WarpStoneData).warpName().size() + 1);

                    List<BlockPos> warpPos = new ArrayList<>(Collections.emptyList());
                    warpPos.addAll(itemStack.get(ModComponents.WarpStoneData).warpPos());
                    warpPos.add(pos);

                    List<String> warpNames = new ArrayList<>(Collections.emptyList());
                    warpNames.addAll(itemStack.get(ModComponents.WarpStoneData).warpName());
                    warpNames.add(name);

                    itemStack.set(ModComponents.WarpStoneData, new WarpStoneComponent(warpPos, warpNames, 0));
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

    public static String toRoman(int number) {
        if (number < 1 || number > 3999) {
            throw new IllegalArgumentException("Number out of range (1–3999): " + number);
        }

        int[] values =    {1000, 900, 500, 400, 100, 90,  50,  40,  10,  9,   5,   4,   1};
        String[] symbols ={"M",  "CM","D", "CD","C", "XC","L", "XL","X", "IX","V", "IV","I"};

        StringBuilder result = new StringBuilder();
        int i = 0;
        while (number > 0) {
            while (number >= values[i]) {
                number -= values[i];
                result.append(symbols[i]);
            }
            i++;
        }
        return result.toString();
    }

}
