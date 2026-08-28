package net.nebular.survivalmod.item.custom.swords;

import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import java.util.Random;

public class ChorusSword extends Item {
    public ChorusSword(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        Vec3 pos = mob.position().add(new Random().nextInt(4) - 2, mob.getY(),new Random().nextInt(4) - 2 );
            attacker.teleportTo(pos.x, pos.y, pos.z);
            attacker.lookAt(EntityAnchorArgument.Anchor.EYES, mob.position().add(0, 0.5, 0));
            attacker.playSound(SoundEvents.CHORUS_FRUIT_TELEPORT);
    }
}
