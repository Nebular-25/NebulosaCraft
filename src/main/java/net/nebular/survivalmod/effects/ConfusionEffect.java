package net.nebular.survivalmod.effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class ConfusionEffect extends MobEffect {
    protected ConfusionEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        Level level = mob.level();
        mob.turn(Math.random(), Math.random());
        mob.addDeltaMovement(Vec3.directionFromRotation(mob.getRotationVector()));
        level.playLocalSound(mob.blockPosition(), SoundEvents.GENERIC_EAT.value(), SoundSource.BLOCKS, 1f, 1f, false);
        return super.applyEffectTick(serverLevel, mob, amplification);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        int baseInterval = 20;

        int interval = Math.max(5, baseInterval - (amplification * 5));

        return true;
    }
}
