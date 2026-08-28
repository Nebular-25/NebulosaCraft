package net.nebular.survivalmod.effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.Random;

public class BleedingEffect extends MobEffect {
    protected BleedingEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        int damage =(int) (mob.getDeltaMovement().length() * 6);
        int chance = (10 / (amplification + 1));
        if(chance >= 1) {
            if (mob.getSpeed() > 0 && new Random().nextInt(chance) == 0) {
                mob.hurtServer(serverLevel, mob.damageSources().generic(), damage);
            }
        }else{
            if (mob.getSpeed() > 0) {
                mob.hurtServer(serverLevel, mob.damageSources().generic(), damage);
            }
        }
        return super.applyEffectTick(serverLevel, mob, amplification);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }
}
