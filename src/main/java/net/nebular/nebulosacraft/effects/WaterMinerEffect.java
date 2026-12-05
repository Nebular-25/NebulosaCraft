package net.nebular.nebulosacraft.effects;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.Objects;

public class WaterMinerEffect extends MobEffect {
    protected WaterMinerEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void onEffectAdded(LivingEntity mob, int amplifier) {
        Objects.requireNonNull(mob.getAttribute(Attributes.SUBMERGED_MINING_SPEED)).setBaseValue((amplifier * 1.5) + 1.5);
    }

    @Override
    public void onEffectRemoved(MobEffectInstance effectInstance, LivingEntity mob) {
        Objects.requireNonNull(mob.getAttribute(Attributes.SUBMERGED_MINING_SPEED)).setBaseValue(0.2);
    }

    @Override
    public void onMobRemoved(ServerLevel level, LivingEntity mob, int amplifier, Entity.RemovalReason reason) {
        Objects.requireNonNull(mob.getAttribute(Attributes.SUBMERGED_MINING_SPEED)).setBaseValue(0.2);
    }
}
