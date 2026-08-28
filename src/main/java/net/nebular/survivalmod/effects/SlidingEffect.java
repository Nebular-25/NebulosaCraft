package net.nebular.survivalmod.effects;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.Objects;

public class SlidingEffect extends MobEffect {
    protected SlidingEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void onEffectAdded(LivingEntity mob, int amplifier) {
        amplifier = (amplifier * 2) + 2;
        Objects.requireNonNull(mob.getAttribute(Attributes.AIR_DRAG_MODIFIER)).setBaseValue((double) 1 / amplifier);
        Objects.requireNonNull(mob.getAttribute(Attributes.FRICTION_MODIFIER)).setBaseValue((double) 1 / amplifier);
    }

    @Override
    public void onMobRemoved(ServerLevel level, LivingEntity mob, int amplifier, Entity.RemovalReason reason) {
        Objects.requireNonNull(mob.getAttribute(Attributes.AIR_DRAG_MODIFIER)).setBaseValue(1);
        Objects.requireNonNull(mob.getAttribute(Attributes.FRICTION_MODIFIER)).setBaseValue(1);
    }

    @Override
    public void onEffectRemoved(MobEffectInstance effectInstance, LivingEntity entity) {
        Objects.requireNonNull(entity.getAttribute(Attributes.AIR_DRAG_MODIFIER)).setBaseValue(1);
        Objects.requireNonNull(entity.getAttribute(Attributes.FRICTION_MODIFIER)).setBaseValue(1);
    }
}
