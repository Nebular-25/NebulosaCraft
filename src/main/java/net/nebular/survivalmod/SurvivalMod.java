package net.nebular.survivalmod;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.nebular.survivalmod.datagen.advancements.ModCriterions;
import net.nebular.survivalmod.block.entity.ModBlockEntity;
import net.nebular.survivalmod.block.ModBlocks;
import net.nebular.survivalmod.components.ModComponents;
import net.nebular.survivalmod.creativemodetab.ModCreativeModeTabs;
import net.nebular.survivalmod.datagen.loottable.ModLootTableModifier;
import net.nebular.survivalmod.datagen.recipe.ModRecipes;
import net.nebular.survivalmod.effects.ModEffects;
import net.nebular.survivalmod.effects.potions.ModPotions;
import net.nebular.survivalmod.entity.ModEntities;
import net.nebular.survivalmod.entity.custom.LevaboEntity;
import net.nebular.survivalmod.item.ModItems;
import net.nebular.survivalmod.menu.ModMenuTypes;
import net.nebular.survivalmod.registries.ModFlammableBlocks;
import net.nebular.survivalmod.registries.ModTransformBlocks;
import net.nebular.survivalmod.sound.ModSounds;
import net.nebular.survivalmod.villager.ModVillagers;
import net.nebular.survivalmod.worldgen.gen.ModWorldGeneration;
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
        ModRecipes.registerModRecipes();

        ModVillagers.register();
        ModMenuTypes.registerModMenuTypes();

        ModWorldGeneration.generateModWorldGen();

        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModBlockEntity.registerModBlockEntities();

        ModFlammableBlocks.registerFlammableBlocks();
        ModTransformBlocks.registerStrippableBlocks();

        ModEntities.registerModEntities();

        FabricDefaultAttributeRegistry.register(ModEntities.LEVABO, LevaboEntity.createAttributes());

        ModComponents.registerModComponents();
        LootTableEvents.MODIFY.register(ModLootTableModifier::modifyLootTables);
	}
}