package net.nebular.survivalmod;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.nebular.survivalmod.advancements.ModCriterions;
import net.nebular.survivalmod.block.ModBlockEntity;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.components.ModComponents;
import net.nebular.survivalmod.creativemodetab.ModCreativeModeTabs;
import net.nebular.survivalmod.datagen.ModLootTableModifier;
import net.nebular.survivalmod.effects.ModEffects;
import net.nebular.survivalmod.effects.potions.ModPotionRecipes;
import net.nebular.survivalmod.effects.potions.ModPotions;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.registries.ModCompostables;
import net.nebular.survivalmod.registries.ModFuels;
import net.nebular.survivalmod.sound.ModSounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SurvivalMod implements ModInitializer {
	public static final String MOD_ID = "survival-mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

        ModCriterions.init();

        ModCreativeModeTabs.registerModCreativeModeTabs();
        ModSounds.registerSounds();
        ModEffects.registerEffects();
        ModPotions.registerPotions();
        ModPotionRecipes.registerPotionRecipes();

        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModBlockEntity.registerModBlockEntities();

        ModFuels.registerFuel();
        ModCompostables.registerCompostables();

        ModComponents.registerModComponents();
        LootTableEvents.MODIFY.register(ModLootTableModifier::modifyLootTables);
	}
}