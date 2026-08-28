package net.nebular.survivalmod.item.custom.swords;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class NetherrackSword extends Item {
    public NetherrackSword(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if(attacker.isOnFire()){
            mob.setRemainingFireTicks(100);
        }
    }
}
