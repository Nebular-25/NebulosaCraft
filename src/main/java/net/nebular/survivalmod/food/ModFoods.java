package net.nebular.survivalmod.food;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties GLOW_LEAF = new FoodProperties.Builder().nutrition(2).saturationModifier(0.4F).build();
    public static final FoodProperties INK = new FoodProperties.Builder().nutrition(1).saturationModifier(0.1F).alwaysEdible().build();
    public static final FoodProperties SPLENDOR_BERRIES = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
    public static final FoodProperties TOMATO = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
    public static final FoodProperties TOMATO_SOUP = new FoodProperties.Builder().nutrition(8).saturationModifier(0.4F).build();
    public static final FoodProperties AMETHYST_DUST = new FoodProperties.Builder().nutrition(1).saturationModifier(0.1F).build();


    public static final Consumable GLOW_LEAF_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1f)
            .sound(SoundEvents.GENERIC_EAT)
            .hasConsumeParticles(true)
            .build();
    public static final Consumable INK_CONSUMABLE = Consumables.defaultDrink()
            .consumeSeconds(1.4f)
            .sound(SoundEvents.HONEY_DRINK)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.POISON, 400,1)))
            .hasConsumeParticles(false)
            .build();
    public static final Consumable AMETHYST_DUST_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(2f)
            .sound(SoundEvents.GENERIC_EAT)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 1200, 1)))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 1400, 2)))
            .hasConsumeParticles(true)
            .build();
    public static final Consumable TOMATO_SOUP_CONSUMABLE = Consumables.defaultDrink()
            .consumeSeconds(1.6f)
            .sound(SoundEvents.GENERIC_DRINK)
            .hasConsumeParticles(true)
            .build();

}
