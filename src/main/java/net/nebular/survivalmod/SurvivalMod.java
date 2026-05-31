package net.nebular.survivalmod;

import net.fabricmc.api.ModInitializer;

import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.components.ModComponents;
import net.nebular.survivalmod.creativemodetab.ModCreativeModeTabs;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.registries.ModFuels;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SurvivalMod implements ModInitializer {
	public static final String MOD_ID = "survival-mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModCreativeModeTabs.registerModCreativeModeTabs();

        ModItems.registerModItems();
        ModBlocks.registerModBlocks();

        ModFuels.registerFuel();

        ModComponents.registerModComponents();
	}
}