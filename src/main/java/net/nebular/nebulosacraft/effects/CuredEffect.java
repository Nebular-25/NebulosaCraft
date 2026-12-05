package net.nebular.nebulosacraft.effects;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.InstantaneousMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.nebular.nebulosacraft.NebulosaCraft;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

public class CuredEffect extends InstantaneousMobEffect {
    protected CuredEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void applyInstantaneousEffect(final ServerLevel serverLevel, final @Nullable Entity source, final @Nullable Entity owner, final LivingEntity mob, final int amplification, final double scale) {
    if (mob.getType().getCategory() == MobCategory.MONSTER && (mob.getHealth() <= 40 || mob.getType() == EntityTypes.WARDEN)) {
            addModifier(mob, amplification, Attributes.MAX_HEALTH, "max_health_cured");
            addModifier(mob, amplification, Attributes.ATTACK_DAMAGE, "attack_damage_cured");
            addModifier(mob, amplification, Attributes.MOVEMENT_SPEED, "movement_speed_cured");
        }

        for (int i = 0; i < mob.getActiveEffects().size(); i++) {
            Holder<MobEffect> effect = mob.getActiveEffects().stream().toList().get(i).getEffect();
            if (effect.value().getCategory() == MobEffectCategory.HARMFUL) {
                mob.removeEffect(effect);
            }
        }

    }

    public void addModifier(LivingEntity mob, int amplification, Holder<Attribute> attribute, String modifier){
        Objects.requireNonNull(mob.getAttribute(attribute)).addOrReplacePermanentModifier(new AttributeModifier(
                Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, modifier), (mob.getAttribute(attribute).getBaseValue() / -(amplification + 1.5)), AttributeModifier.Operation.ADD_VALUE));
    }
}
