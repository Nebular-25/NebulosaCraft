package net.nebular.survivalmod.item.custom.spells;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.Fireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class FireSpell {
    public static void fireball(Level level, Player player) {
            Vec3 position = player.getEyePosition();
            float rotationX = player.getXRot();
            float rotationY = player.getYRot();
            Vec3 vec3 = Vec3.directionFromRotation(rotationX, rotationY);

            net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball fireball = new LargeFireball(EntityType.FIREBALL, level);
            fireball.setPos(position);
            fireball.setDeltaMovement(vec3);
            fireball.addDeltaMovement(vec3);
            level.addFreshEntity(fireball);
    }
    public static void blazeStorm(Level level, Player player) {
        Vec3 vecDirection = player.getLookAngle();
        Vec3 vec = player.getEyePosition().add(vecDirection.scale(10.0));
        double targetPos = vec.x + vec.y + vec.z;

        double xd = vec.x- player.getEyePosition().x;
        double yd = vec.y() - player.getEyePosition().y;
        double zd = vec.z - player.getEyePosition().z;
        double sqd = Math.sqrt(Math.sqrt(targetPos)) * (double)0.5F;

        for(int x = 0; x < 3; x++) {
            Vec3 position = player.getEyePosition();
            Vec3 vec3 = new Vec3(player.getRandom().triangle(xd, 2.297 * sqd), yd, player.getRandom().triangle(zd, 2.297 * sqd));

            Fireball fireball = new SmallFireball(level, player, vec3.normalize());
            fireball.setPos(position);
            level.addFreshEntity(fireball);
        }
    }
}
