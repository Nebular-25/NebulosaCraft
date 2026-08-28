package net.nebular.survivalmod.effects.potions;


import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.effects.ModEffects;

public class ModPotions {
    public static final Holder<Potion> SLIDING_POTION = registerPotion("sliding_potion",
            new Potion("sliding_potion", new MobEffectInstance(ModEffects.SLIDING, 1200, 0)));
    public static final Holder<Potion> WATER_MINER_POTION = registerPotion("water_miner_potion",
            new Potion("water_miner_potion", new MobEffectInstance(ModEffects.WATER_MINER, 1200, 0)));

    private static Holder<Potion> registerPotion(String name, Potion potion){
        return Registry.registerForHolder(BuiltInRegistries.POTION, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name), potion);
    }

    public static void registerPotions(){
        SurvivalMod.LOGGER.info("Registering potions for " + SurvivalMod.MOD_ID);
    }
}
