package net.nebular.survivalmod.item.custom.spells;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class LightningRing extends Item {
    public LightningRing(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        if (level.isClientSide()){
            player.playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 2f, 0.5f);
            return InteractionResult.PASS;
        }

        if (player.isShiftKeyDown()) {
            int blockX = context.getClickedPos().getX();
            int blockZ = context.getClickedPos().getZ();

            int playerX = player.getBlockX();
            int playerZ = player.getBlockZ();
            int offsetX = blockX - playerX;
            int offsetZ = blockZ - playerZ;
            for(int i = 0; i < 6; i ++) {
                BlockPos clickedPos = context.getClickedPos().offset(offsetX, 0, offsetZ);

                LightningBolt lightningBolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
                lightningBolt.setPos(clickedPos.getCenter());
                level.addFreshEntity(lightningBolt);

                offsetX = offsetX + (blockX - playerX)/1;
                offsetZ = offsetZ + (blockZ - playerZ)/1;

            }
        }
        else{
            LightningBolt lightningBolt = getLightningBolt(context, player, level);
            level.addFreshEntity(lightningBolt);
        }
        return InteractionResult.SUCCESS;
    }

    private static @NotNull LightningBolt getLightningBolt(UseOnContext context, Player player, Level level) {
        int blockX = context.getClickedPos().getX();
        int blockZ = context.getClickedPos().getZ();

        int playerX = player.getBlockX();
        int playerZ = player.getBlockZ();
        int offsetX = blockX - playerX;
        int offsetZ = blockZ - playerZ;

        BlockPos clickedPos = context.getClickedPos().offset(offsetX, 0, offsetZ);

        LightningBolt lightningBolt = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
        lightningBolt.setPos(clickedPos.getCenter());
        return lightningBolt;
    }
}
