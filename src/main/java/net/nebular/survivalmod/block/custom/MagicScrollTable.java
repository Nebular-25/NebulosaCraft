package net.nebular.survivalmod.block.custom;

import net.minecraft.core.BlockPos;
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
import net.nebular.survivalmod.item.ModItems;

import java.util.List;
import java.util.Random;

public class MagicScrollTable extends Block {
    public MagicScrollTable(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        List<String> spells = List.of(
                "Dragon Breath",
                "Summon Ender Chest",
                "Swap",
                "Recall",
                "Fireball",
                "Blaze Storm",
                "Ice Wall"
        );
        if(itemStack.is(ModItems.MAGIC_SCROLL)){
            String spell = spells.get(new Random().nextInt(spells.size()));
            itemStack.set(ModComponents.MAGIC_SCROLL_SPELL, spell);
            itemStack.set(ModComponents.MAGIC_SCROLL_MANA_COST, 0);
            player.playSound(SoundEvents.UI_CARTOGRAPHY_TABLE_TAKE_RESULT, 2f, 1f);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }
}
