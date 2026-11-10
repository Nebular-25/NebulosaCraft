package net.nebular.survivalmod.effects;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.nebular.survivalmod.SurvivalMod;

public class ModEffects {
    public static final Holder<MobEffect> CONFUSION = registerMobEffect("confusion", new ConfusionEffect(MobEffectCategory.HARMFUL, 0xB7776B));
    public static final Holder<MobEffect> SLIDING = registerMobEffect("sliding", new SlidingEffect(MobEffectCategory.NEUTRAL, 0x769EB5));
    public static final Holder<MobEffect> WATER_MINER = registerMobEffect("water_miner", new WaterMinerEffect(MobEffectCategory.BENEFICIAL, 0x2F7ADC));

    private static Holder<MobEffect> registerMobEffect(String name, MobEffect effect){
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name), effect);
    }

    public static void registerEffects(){
        SurvivalMod.LOGGER.info("Registering effects for " + SurvivalMod.MOD_ID);
    }
}
