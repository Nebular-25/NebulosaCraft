package net.nebular.nebulosacraft.worldgen.tree;

import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.worldgen.ModFeatures;

public class ModTreeGrowers {
    public static final TreeGrower ARCANE_TREE = new TreeGrower(NebulosaCraft.MOD_ID + ":arcane_tree",
            WeightedList.of(ModFeatures.ARCANE_TREE_KEY), WeightedList.of(ModFeatures.MEGA_ARCANE_TREE_KEY), WeightedList.of(), null);
}
