package net.nebular.nebulosacraft.entity.custom.levabo;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class LevaboAbilities {
    public static void slamDown(Level level, LevaboEntity entity){
        Vec3 movement = entity.getDeltaMovement();

        entity.setDeltaMovement(movement.x, -10, movement.z);
        level.playLocalSound(entity.blockPosition(), SoundEvents.CAMEL_DASH, SoundSource.NEUTRAL, 1f, 1f, false);

        entity.ability_cooldown = 20;
    }
}
