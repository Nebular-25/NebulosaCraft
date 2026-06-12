package net.nebular.survivalmod.block;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.PushReaction;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.block.custom.Quicksand;
import net.nebular.survivalmod.block.custom.StrippableLogs;
import net.nebular.survivalmod.block.custom.StrippableWoods;
import net.nebular.survivalmod.block.custom.SuspiciousIce;

import java.awt.*;
import java.util.function.Function;

public class ModBlocks {
    public static final Block CHROMERITE_ORE = registerBlock("chromerite_ore",
            Block::new, BlockBehaviour.Properties.of().strength(8f, 4f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE));
    public static final Block CHROMERITE_DEEPSLATE_ORE = registerBlock("chromerite_deepslate_ore",
            Block::new, BlockBehaviour.Properties.of().strength(6f, 10f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE));
    public static final Block CHROMERITE_BLOCK = registerBlock("chromerite_block",
            Block::new, BlockBehaviour.Properties.of().strength(7f, 15f)
                    .requiresCorrectToolForDrops().sound(SoundType.BONE_BLOCK));
    public static final Block RAW_CHROMERITE_BLOCK = registerBlock("raw_chromerite_block",
            Block::new, BlockBehaviour.Properties.of().strength(6f, 10f)
                    .requiresCorrectToolForDrops().sound(SoundType.BONE_BLOCK));
    public static final Block CHROMERITE_BRICKS = registerBlock("chromerite_tiles",
            Block::new, BlockBehaviour.Properties.of().strength(7f, 15f)
                    .requiresCorrectToolForDrops().sound(SoundType.TUFF_BRICKS));
    public static final Block CHROMERITE_PILLAR = registerBlock("chromerite_pillar",
            Block::new, BlockBehaviour.Properties.of().strength(7f, 15f)
                    .requiresCorrectToolForDrops().sound(SoundType.TUFF_BRICKS));

    public static final Block STAR_BERRY_BUSH = registerBlock("star_berry_bush",
            SweetBerryBushBlock::new, BlockBehaviour.Properties
                    .of().strength(0f, 0f).sound(SoundType.SWEET_BERRY_BUSH).forceSolidOn().noCollision().pushReaction(PushReaction.DESTROY).noOcclusion());

    public static final Block ARCANE_LEAVES = registerStairBlock("arcane_leaves",
            properties -> new UntintedParticleLeavesBlock(0.04f, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -4000), properties.sound(SoundType.CHERRY_LEAVES).noOcclusion()));
    public static final Block ARCANE_LOG = registerBlock("arcane_log",
            StrippableLogs::new, BlockBehaviour.Properties
                    .of().strength(2f, 3f).sound(SoundType.CHERRY_WOOD));
    public static final Block ARCANE_WOOD = registerBlock("arcane_wood",
            StrippableWoods::new, BlockBehaviour.Properties
                    .of().strength(2f, 3f).sound(SoundType.CHERRY_WOOD));
    public static final Block STRIPPED_ARCANE_LOG = registerBlock("stripped_arcane_log",
            RotatedPillarBlock::new, BlockBehaviour.Properties
                    .of().strength(2f, 3f).sound(SoundType.CHERRY_WOOD));
    public static final Block STRIPPED_ARCANE_WOOD = registerBlock("stripped_arcane_wood",
            RotatedPillarBlock::new, BlockBehaviour.Properties
                    .of().strength(2f, 3f).sound(SoundType.CHERRY_WOOD));
    public static final Block ARCANE_PLANKS = registerBlock("arcane_planks",
            Block::new, BlockBehaviour.Properties
                    .of().strength(2f, 3f).sound(SoundType.CHERRY_WOOD));
    public static final Block ARCANE_STAIRS = registerStairBlock("arcane_stairs",
            properties -> new  StairBlock(ModBlocks.ARCANE_PLANKS.defaultBlockState(),
                    properties.strength(2f, 3f).sound(SoundType.CHERRY_WOOD)));
    public static final Block ARCANE_SLAB = registerBlock("arcane_slab",
            SlabBlock::new, BlockBehaviour.Properties
                    .of().strength(2f, 3f).sound(SoundType.CHERRY_WOOD));
    public static final Block ARCANE_BUTTON = registerStairBlock("arcane_button",
            properties -> new ButtonBlock(BlockSetType.CHERRY, 30,
                    properties.strength(2f)));
    public static final Block ARCANE_PRESSURE_PLATE = registerStairBlock("arcane_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.CHERRY,
                    properties.strength(2f).forceSolidOn().noCollision().pushReaction(PushReaction.DESTROY)));
    public static final Block ARCANE_FENCE = registerStairBlock("arcane_fence",
            properties -> new FenceBlock(properties.strength(2f).sound(SoundType.CHERRY_WOOD)));
    public static final Block ARCANE_FENCE_GATE = registerStairBlock("arcane_fence_gate",
            properties -> new FenceGateBlock(WoodType.CHERRY, properties.strength(2f).sound(SoundType.CHERRY_WOOD)));
    public static final Block ARCANE_DOOR = registerStairBlock("arcane_door",
            properties -> new DoorBlock(BlockSetType.CHERRY, properties.strength(2f).sound(SoundType.CHERRY_WOOD).noOcclusion()));
    public static final Block ARCANE_TRAPDOOR = registerStairBlock("arcane_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.CHERRY, properties.strength(2f).sound(SoundType.CHERRY_WOOD).noOcclusion()));

    public static final Block QUICKSAND = registerBlock("quicksand", Quicksand::new,BlockBehaviour.Properties
            .of().strength(0.5F).sound(SoundType.SAND).forceSolidOn().noCollision());
    public static final Block SUSPICIOUS_ICE = registerStairBlock("suspicious_ice",
    properties -> new SuspiciousIce(properties.strength(0.5f).sound(SoundType.GLASS).pushReaction(PushReaction.DESTROY)));
    public static final Block IRON_COPPER_CASING = registerBlock("iron_copper_casing",
            Block::new, BlockBehaviour.Properties
                    .of().strength(2f, 3f).sound(SoundType.WOOD));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties settings) {
        Block toRegister = function.apply(settings.setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name), toRegister);
    }

    private static Block registerStairBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, name)))));
    }


    public static void registerModBlocks() {
        SurvivalMod.LOGGER.info("Register Mod Block for " + SurvivalMod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(CHROMERITE_BLOCK);
            fabricCreativeModeTabOutput.accept(RAW_CHROMERITE_BLOCK);
            fabricCreativeModeTabOutput.accept(CHROMERITE_BRICKS);
            fabricCreativeModeTabOutput.accept(CHROMERITE_PILLAR);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(CHROMERITE_ORE);
            fabricCreativeModeTabOutput.accept(CHROMERITE_DEEPSLATE_ORE);
        });
    }
}

