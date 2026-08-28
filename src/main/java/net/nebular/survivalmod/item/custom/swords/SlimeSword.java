package net.nebular.survivalmod.item.custom.swords;

import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class SlimeSword extends Item {
    public SlimeSword(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        Vec3 vec3 = mob.getDeltaMovement().add(0, 1, 0);
        mob.lerpMotion(vec3);
    }
}
