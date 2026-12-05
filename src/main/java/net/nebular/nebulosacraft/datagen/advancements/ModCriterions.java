package net.nebular.nebulosacraft.datagen.advancements;

import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.nebular.nebulosacraft.NebulosaCraft;

public class ModCriterions {

    private static <T extends CriterionTrigger<?>> T register(final String name, final T criterion) {
        return (T)(Registry.register(BuiltInRegistries.TRIGGER_TYPES, name, criterion));
    }

    public static final WarpCriterion USE_WARP_COMPASS = register(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "use_warpcompass").toString(), new WarpCriterion());
    public static final EchoPortalCriterion ECHO_PORTAL_USE = register(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "echo_portal_use").toString(), new EchoPortalCriterion());
    public static final PedestalCriterion PEDESTAL_DONE = register(Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "pedestal_done").toString(), new PedestalCriterion());

    public static void init() {
    }
}
