package net.nebular.nebulosacraft;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.nebular.nebulosacraft.datagen.advancements.ModCriterions;
import net.nebular.nebulosacraft.block.entity.ModBlockEntity;
import net.nebular.nebulosacraft.block.ModBlocks;
import net.nebular.nebulosacraft.components.ModComponents;
import net.nebular.nebulosacraft.creativemodetab.ModCreativeModeTabs;
import net.nebular.nebulosacraft.datagen.loottable.ModLootTableModifier;
import net.nebular.nebulosacraft.datagen.recipe.ModRecipes;
import net.nebular.nebulosacraft.effects.ModEffects;
import net.nebular.nebulosacraft.effects.potions.ModPotions;
import net.nebular.nebulosacraft.entity.ModEntities;
import net.nebular.nebulosacraft.entity.custom.levabo.LevaboEntity;
import net.nebular.nebulosacraft.item.ModItems;
import net.nebular.nebulosacraft.keymapping.ModKeyMappings;
import net.nebular.nebulosacraft.menu.ModMenuTypes;
import net.nebular.nebulosacraft.registries.ModFlammableBlocks;
import net.nebular.nebulosacraft.registries.ModTransformBlocks;
import net.nebular.nebulosacraft.sound.ModSounds;
import net.nebular.nebulosacraft.villager.ModVillagers;
import net.nebular.nebulosacraft.worldgen.biomes.ModBiomes;
import net.nebular.nebulosacraft.worldgen.biomes.ModMaterialRules;

import net.nebular.nebulosacraft.worldgen.gen.ModWorldGeneration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import terrablender.api.MaterialRuleManager;
import terrablender.api.TerraBlenderApi;

public class NebulosaCraft implements ModInitializer, TerraBlenderApi {
	public static final String MOD_ID = "nebulosa-craft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModCriterions.init();

        ModCreativeModeTabs.registerModCreativeModeTabs();
        ModSounds.registerSounds();
        ModEffects.registerEffects();
        ModPotions.registerPotions();
        ModRecipes.registerModRecipes();

        ModKeyMappings.register();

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

        SpawnPlacements.register(ModEntities.LEVABO, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
	}

    @Override
    public void onTerraBlenderInitialized() {
        ModBiomes.registerBiomes();

        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.NETHER, MOD_ID, ModMaterialRules::makeModNetherRules);
        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.END, MOD_ID, ModMaterialRules::makeModEndRules);

    }
}