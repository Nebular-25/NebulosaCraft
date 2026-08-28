package net.nebular.survivalmod.block.custom.natural_blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.nebular.survivalmod.advancements.ModCriterions;


import java.util.Objects;

public class WeakIce extends Block {

    public WeakIce(Properties properties) {
        super(properties);
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
        ItemStack bootItem = Objects.requireNonNull(entity.asLivingEntity()).getItemBySlot(EquipmentSlot.FEET);
            if (!bootItem.getItem().equals(Items.LEATHER_BOOTS)) {
                if (!entity.is(EntityTypeTags.POWDER_SNOW_WALKABLE_MOBS)) {
                    level.destroyBlock(pos, true, entity, 4);
                    level.playSound(entity, pos, SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 1f, 1f);
                }
            }
    }
}
