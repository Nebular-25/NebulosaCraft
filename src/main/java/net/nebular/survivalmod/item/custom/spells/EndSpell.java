package net.nebular.survivalmod.item.custom.spells;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.hurtingprojectile.DragonFireball;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.PlayerEnderChestContainer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.swing.*;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class EndSpell{

    public static void dragon_fireball(Level level, Player player) {
        Vec3 position = player.getEyePosition();
        float rotarionX = player.getXRot();
        float rotationY = player.getYRot();
        Vec3 vec3 = Vec3.directionFromRotation(rotarionX, rotationY);

        DragonFireball dragonFireball = new DragonFireball(EntityType.DRAGON_FIREBALL, level);
        dragonFireball.setPos(position);
        dragonFireball.setDeltaMovement(vec3);
        dragonFireball.addDeltaMovement(vec3);
        dragonFireball.setOwner(player);
        level.addFreshEntity(dragonFireball);
    }
    public static void summon_ender_chest(Level level, Player player) {
        PlayerEnderChestContainer container = player.getEnderChestInventory();
        if (container != null) {
            ServerLevel serverLevel = (ServerLevel) level;
            player.openMenu(new SimpleMenuProvider((containerId, inventory, player1) -> ChestMenu.threeRows(containerId, inventory, container), Component.translatable("Ender Chest")));
            player.awardStat(Stats.OPEN_ENDERCHEST);
        }
    }
    public static void magic_arrow(Level level, Player player) {
        Vec3 position = player.getEyePosition();
        float rotarionX = player.getXRot();
        float rotationY = player.getYRot();
        Vec3 vec3 = Vec3.directionFromRotation(rotarionX, rotationY);

        net.minecraft.world.entity.projectile.arrow.Arrow arrow = new Arrow(EntityType.ARROW, level);
        arrow.setPos(position);
        arrow.setDeltaMovement(vec3);
        arrow.addDeltaMovement(vec3);
        arrow.addDeltaMovement(vec3);
        arrow.addDeltaMovement(vec3);
        arrow.addDeltaMovement(vec3);
        arrow.addDeltaMovement(vec3);
        arrow.setOwner(player);
        arrow.setNoGravity(true);
        level.addFreshEntity(arrow);
    }

    public static void swap(Level level, Player player) {
        int radius = 50;
        BoundingBox searchArea = new BoundingBox(
                player.getBlockX() - radius, player.getBlockY() - radius, player.getBlockZ() - radius,
                player.getBlockX() + radius, player.getBlockY() + radius, player.getBlockZ() + radius
        );

        List<LivingEntity> mobs = level.getEntitiesOfClass(LivingEntity.class, AABB.of(searchArea));
        mobs.remove(player);

        if (!mobs.isEmpty()) {
            LivingEntity target = mobs.get(new Random().nextInt(mobs.size()));

            double px = player.getX(), py = player.getY(), pz = player.getZ();
            double tx = target.getX(), ty = target.getY(), tz = target.getZ();

            player.teleportTo(tx, ty, tz);
            target.setPos(px, py, pz);

        }
    }
    public static void recall(Level level, Player player) {
        if(player instanceof ServerPlayer serverPlayer) {
            if(serverPlayer.getRespawnConfig() != null) {
                BlockPos respawnPointPos = serverPlayer.getRespawnConfig().respawnData().pos();
                player.teleportTo(respawnPointPos.getX(), respawnPointPos.getY(), respawnPointPos.getZ());
            }else{
                BlockPos respawnPointPos = level.getRespawnData().pos();
                player.teleportTo(respawnPointPos.getX(), respawnPointPos.getY(), respawnPointPos.getZ());
            }
        }
    }
}
