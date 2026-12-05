package net.nebular.nebulosacraft.effects.potions;


import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.effects.ModEffects;

public class ModPotions {
    public static final Holder<Potion> SLIDING_POTION = registerPotion("sliding", new Potion("sliding", new MobEffectInstance(ModEffects.SLIDING, 3600, 0)));
    public static final Holder<Potion> LONG_SLIDING_POTION = registerPotion("long_sliding", new Potion("sliding", new MobEffectInstance(ModEffects.SLIDING, 9600, 0)));
    public static final Holder<Potion> STRONG_SLIDING_POTION = registerPotion("strong_sliding", new Potion("sliding", new MobEffectInstance(ModEffects.SLIDING, 1800, 1)));
    public static final Holder<Potion> WATER_MINER_POTION = registerPotion("water_miner", new Potion("water_miner", new MobEffectInstance(ModEffects.WATER_MINER, 3600, 0)));
    public static final Holder<Potion> LONG_WATER_MINER_POTION = registerPotion("long_water_miner",new Potion("water_miner", new MobEffectInstance(ModEffects.WATER_MINER, 9600, 0)));
    public static final Holder<Potion> STRONG_WATER_MINER_POTION = registerPotion("strong_water_miner", new Potion("water_miner", new MobEffectInstance(ModEffects.WATER_MINER, 1800, 1)));
    public static final Holder<Potion> LEVITATION_POTION = registerPotion("levitation", new Potion("levitation", new MobEffectInstance(MobEffects.LEVITATION, 2600, 0)));
    public static final Holder<Potion> LONG_LEVITATION_POTION = registerPotion("long_levitation", new Potion("levitation", new MobEffectInstance(MobEffects.LEVITATION, 8600, 0)));
    public static final Holder<Potion> STRONG_LEVITATION_POTION = registerPotion("strong_levitation", new Potion("levitation", new MobEffectInstance(MobEffects.LEVITATION, 800, 1)));
    public static final Holder<Potion> HASTE_POTION = registerPotion("haste", new Potion("haste", new MobEffectInstance(MobEffects.HASTE, 3600, 0)));
    public static final Holder<Potion> LONG_HASTE_POTION = registerPotion("long_haste", new Potion("haste", new MobEffectInstance(MobEffects.HASTE, 9600, 0)));
    public static final Holder<Potion> STRONG_HASTE_POTION = registerPotion("strong_haste", new Potion("haste", new MobEffectInstance(MobEffects.HASTE, 1800, 1)));
    public static final Holder<Potion> CURED_POTION = registerPotion("cured", new Potion("cured", new MobEffectInstance(ModEffects.CURED, 1, 0)));
    public static final Holder<Potion> STRONG_CURED_POTION = registerPotion("strong_cured", new Potion("cured", new MobEffectInstance(ModEffects.CURED, 1, 1)));

    public static Holder<Potion> registerPotion(String name ,Potion potion){
        return Registry.registerForHolder(BuiltInRegistries.POTION, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name), potion);
    }

    public static void registerPotions(){
        NebulosaCraft.LOGGER.info("Registering potions for " + NebulosaCraft.MOD_ID);
    }
}
