package net.nebular.survivalmod.datagen.advancements;

import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.nebular.survivalmod.SurvivalMod;

public class ModCriterions {

    private static <T extends CriterionTrigger<?>> T register(final String name, final T criterion) {
        return (T)(Registry.register(BuiltInRegistries.TRIGGER_TYPES, name, criterion));
    }

    public static final WarpCriterion USE_WARP_COMPASS = register(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "use_warpcompass").toString(), new WarpCriterion());
    public static final WorldEaterEggOpenCriterion WORLD_EATER_EGG_OPEN = register(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "world_eater_egg_open").toString(), new WorldEaterEggOpenCriterion());
    public static final BrewingCauldronCriterion BREWING_CAULDRON_DONE_BREWING = register(Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "brewing_cauldron_done_brewing").toString(), new BrewingCauldronCriterion());

    public static void init() {
    }
}
