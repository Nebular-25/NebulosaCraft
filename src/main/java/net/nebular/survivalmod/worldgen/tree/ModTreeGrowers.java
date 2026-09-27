package net.nebular.survivalmod.worldgen.tree;

import net.minecraft.world.level.block.grower.TreeGrower;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.worldgen.ModConfiguredFeatures;

import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower ARCANE_TREE = new TreeGrower(SurvivalMod.MOD_ID + ":arcane_tree",
            Optional.of(ModConfiguredFeatures.MEGA_ARCANE_TREE_KEY), Optional.of(ModConfiguredFeatures.ARCANE_TREE_KEY), Optional.empty());
}
