package net.nebular.nebulosacraft.effects;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.nebular.nebulosacraft.NebulosaCraft;

public class ModEffects {
    public static final Holder<MobEffect> CURED = registerMobEffect("cured", new CuredEffect(MobEffectCategory.NEUTRAL, 0xBB3959));
    public static final Holder<MobEffect> SLIDING = registerMobEffect("sliding", new SlidingEffect(MobEffectCategory.NEUTRAL, 0x769EB5));
    public static final Holder<MobEffect> WATER_MINER = registerMobEffect("water_miner", new WaterMinerEffect(MobEffectCategory.BENEFICIAL, 0x3D85D1));

    private static Holder<MobEffect> registerMobEffect(String name, MobEffect effect){
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name), effect);
    }

    public static void registerEffects(){
        NebulosaCraft.LOGGER.info("Registering effects for " + NebulosaCraft.MOD_ID);
    }
}
