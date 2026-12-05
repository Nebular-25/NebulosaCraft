package net.nebular.nebulosacraft.item.custom;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class RottenTomato extends Item {
    public RottenTomato(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.getUseItem().setCount(player.getUseItem().count() - 1);
        return InteractionResult.SUCCESS;
    }
}
