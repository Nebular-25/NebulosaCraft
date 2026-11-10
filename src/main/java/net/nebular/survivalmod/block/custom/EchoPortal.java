package net.nebular.survivalmod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.feature.EndPlatformFeature;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.datagen.advancements.ModCriterions;
import net.nebular.survivalmod.worldgen.dimension.ModDimensions;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class EchoPortal extends Block implements Portal {
    public EchoPortal(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if(random.nextInt(5) == 0){
            level.playLocalSound(pos, SoundEvents.LAVA_AMBIENT, SoundSource.BLOCKS, 1.0F, 0.5F, false);
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
       if(!level.isClientSide()){
            player.teleport(getPortalDestination(((ServerLevel) level), player, pos));
            ModCriterions.ECHO_PORTAL_USE.trigger((ServerPlayer) player);
        }
       return InteractionResult.SUCCESS;
    }

    @Override
    public @Nullable TeleportTransition getPortalDestination(ServerLevel currentLevel, Entity entity, BlockPos portalEntryPos) {
        ResourceKey<Level> currentDimension = currentLevel.dimension();
        boolean isLeavingCustomDim = currentDimension == ModDimensions.ECHO_DIM_LEVEL_KEY;

        LevelData.RespawnData respawnData = currentLevel.getRespawnData();
        ResourceKey<Level> targetDimensionKey = isLeavingCustomDim ? respawnData.dimension() : ModDimensions.ECHO_DIM_LEVEL_KEY;
        BlockPos baseSpawnPos = isLeavingCustomDim ? respawnData.pos() : ServerLevel.END_SPAWN_POINT.above(14);

        ServerLevel targetLevel = currentLevel.getServer().getLevel(targetDimensionKey);
        if (targetLevel == null) {
            return null;
        }

        Vec3 exactSpawnPos = Vec3.atBottomCenterOf(baseSpawnPos);
        float yRot, xRot;
        Set<Relative> relatives;

        ResourceKey<Level> newDimension = currentLevel.dimension() == Level.NETHER ? Level.OVERWORLD : Level.NETHER;
        ServerLevel newLevel = currentLevel.getServer().getLevel(newDimension);
        WorldBorder newWorldBorder = newLevel.getWorldBorder();
        double teleportationScale = DimensionType.getTeleportationScale(currentLevel.dimensionType(), newLevel.dimensionType());
        BlockPos platformCenter = newWorldBorder.clampToBounds(entity.getX() * teleportationScale, entity.getY(), entity.getZ() * teleportationScale);
        BlockPos portalPos = platformCenter;
        if(isLeavingCustomDim) {
            // Returning from Custom Dimension
            if(!targetLevel.getBlockState(portalPos.above()).is(ModBlocks.ECHO_PORTAL)) {
                targetLevel.setBlockAndUpdate(portalPos, Blocks.REINFORCED_DEEPSLATE.defaultBlockState());
                targetLevel.setBlockAndUpdate(portalPos.above(), ModBlocks.ECHO_PORTAL.defaultBlockState());
            }

            yRot = Direction.WEST.toYRot();
            xRot = 0f;
            relatives = Relative.union(Relative.DELTA, Set.of(Relative.X_ROT));
        } else {
            // Entering our custom Dimension

            if(!targetLevel.getBlockState(portalPos.above()).is(ModBlocks.ECHO_PORTAL)) {
                EndPlatformFeature.createEndPlatform(targetLevel, platformCenter, true);

                targetLevel.setBlockAndUpdate(portalPos, Blocks.REINFORCED_DEEPSLATE.defaultBlockState());
                targetLevel.setBlockAndUpdate(portalPos.above(), ModBlocks.ECHO_PORTAL.defaultBlockState());
            }

            yRot = Direction.WEST.toYRot();
            xRot = 0f;
            relatives = Relative.union(Relative.DELTA, Set.of(Relative.X_ROT));

            if(entity instanceof ServerPlayer) {
                exactSpawnPos.subtract(0, 1, 0);
            }
        }
        exactSpawnPos = Vec3.atBottomCenterOf(portalPos.west());

        return new TeleportTransition(
                targetLevel,
                exactSpawnPos,
                Vec3.ZERO,
                yRot,
                xRot,
                relatives,
                TeleportTransition.PLAY_PORTAL_SOUND.then(TeleportTransition.PLACE_PORTAL_TICKET));
    }
}
