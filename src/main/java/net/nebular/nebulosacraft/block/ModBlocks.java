package net.nebular.nebulosacraft.block;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.block.custom.*;
import net.nebular.nebulosacraft.block.custom.magic_blocks.*;
import net.nebular.nebulosacraft.block.custom.natural_blocks.*;
import net.nebular.nebulosacraft.worldgen.tree.ModTreeGrowers;

import java.util.function.Function;

public class ModBlocks {
    public static final Block CHROMERITE_ORE = registerBlock("chromerite_ore",
            Block::new, BlockBehaviour.Properties.of().strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE).mapColor(MapColor.STONE), false);
    public static final Block CHROMERITE_DEEPSLATE_ORE = registerBlock("chromerite_deepslate_ore",
            Block::new, BlockBehaviour.Properties.of().strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE).mapColor(MapColor.DEEPSLATE), false);
    public static final Block CHROMERITE_BLOCK = registerBlock("chromerite_block",
            Block::new, BlockBehaviour.Properties.of().strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.TUFF).mapColor(MapColor.COLOR_LIGHT_BLUE), false);
    public static final Block CHROMERITE_BRICKS = registerBlock("chromerite_tiles",
            Block::new, BlockBehaviour.Properties.of().strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.TUFF_BRICKS).mapColor(MapColor.COLOR_LIGHT_BLUE), false);

    public static final Block ECHORITE = registerBlock("echorite",
            Block::new, BlockBehaviour.Properties.of().strength(5f)
                    .requiresCorrectToolForDrops().sound(SoundType.SCULK_CATALYST).mapColor(MapColor.COLOR_BLUE), true);
    public static final Block VOID_CRYSTAL = registerBlock("void_crystal",
            Block::new, BlockBehaviour.Properties.of().strength(10f)
                    .requiresCorrectToolForDrops().sound(SoundType.GLASS).mapColor(MapColor.COLOR_BLACK), true);

    public static final Block ARCANE_LEAVES = registerSpecialBlock("arcane_leaves",
            properties -> new ArcaneLeaves(0.05f, ParticleTypes.PALE_OAK_LEAVES,
                    AmbientLeavesBlockSoundPlayer.noAmbientSound(),properties.sound(SoundType.CHERRY_LEAVES).isSuffocating(Blocks::never).strength(0.2F)
                            .isValidSpawn(Blocks::ocelotOrParrot).noOcclusion().ignitedByLava().pushReaction(PushReaction.POPPED).randomTicks()));
    public static final Block ARCANE_SAPLING = registerSpecialBlock("arcane_sapling",
            properties -> new SaplingBlock(ModTreeGrowers.ARCANE_TREE, properties.mapColor(MapColor.COLOR_LIGHT_GREEN).noCollision().randomTicks().instabreak().sound(SoundType.CHERRY_SAPLING).pushReaction(PushReaction.POPPED)));
    public static final Block POTTED_ARCANE_SAPLING = registerBlockWithoutBlockItem("potted_arcane_sapling",
            properties -> new FlowerPotBlock(ARCANE_SAPLING, properties.noOcclusion().instabreak().pushReaction(PushReaction.POPPED)));

    public static final Block ARCANE_LOG = registerBlock("arcane_log",
            RotatedPillarBlock::new, BlockBehaviour.Properties.of().strength(2f).ignitedByLava()
                    .sound(SoundType.CHERRY_WOOD).instrument(NoteBlockInstrument.BASS), false);
    public static final Block ARCANE_WOOD = registerBlock("arcane_wood",
            RotatedPillarBlock::new, BlockBehaviour.Properties.of().strength(2f).ignitedByLava()
                    .sound(SoundType.CHERRY_WOOD).instrument(NoteBlockInstrument.BASS), false);
    public static final Block STRIPPED_ARCANE_LOG = registerBlock("stripped_arcane_log",
            RotatedPillarBlock::new, BlockBehaviour.Properties.of().strength(2f).ignitedByLava()
                    .sound(SoundType.CHERRY_WOOD).instrument(NoteBlockInstrument.BASS), false);
    public static final Block STRIPPED_ARCANE_WOOD = registerBlock("stripped_arcane_wood",
            RotatedPillarBlock::new, BlockBehaviour.Properties.of().strength(2f).ignitedByLava()
                    .sound(SoundType.CHERRY_WOOD).instrument(NoteBlockInstrument.BASS), false);
    public static final Block ARCANE_PLANKS = registerBlock("arcane_planks",
            Block::new, BlockBehaviour.Properties.of().strength(2f).ignitedByLava()
                    .sound(SoundType.CHERRY_WOOD).instrument(NoteBlockInstrument.BASS).mapColor(MapColor.COLOR_LIGHT_GREEN), false);

    public static final Block ARCANE_STAIRS = registerSpecialBlock("arcane_stairs",
            properties -> new  StairBlock(ModBlocks.ARCANE_PLANKS.defaultBlockState(), properties.strength(2f).sound(SoundType.CHERRY_WOOD)));
    public static final Block ARCANE_SLAB = registerBlock("arcane_slab",
            SlabBlock::new, BlockBehaviour.Properties.of().strength(2f).sound(SoundType.CHERRY_WOOD), false);
    public static final Block ARCANE_BUTTON = registerSpecialBlock("arcane_button",
            properties -> new ButtonBlock(BlockSetType.CHERRY, 30, properties.strength(2f)));
    public static final Block ARCANE_PRESSURE_PLATE = registerSpecialBlock("arcane_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.CHERRY, properties.strength(2f).forceSolidOn().noCollision().pushReaction(PushReaction.POPPED)));
    public static final Block ARCANE_FENCE = registerSpecialBlock("arcane_fence",
            properties -> new FenceBlock(properties.strength(2f).sound(SoundType.CHERRY_WOOD)));
    public static final Block ARCANE_FENCE_GATE = registerSpecialBlock("arcane_fence_gate",
            properties -> new FenceGateBlock(WoodType.CHERRY, properties.strength(2f).sound(SoundType.CHERRY_WOOD)));
    public static final Block ARCANE_DOOR = registerSpecialBlock("arcane_door",
            properties -> new DoorBlock(BlockSetType.CHERRY, properties.strength(2f).sound(SoundType.CHERRY_WOOD).noOcclusion()));
    public static final Block ARCANE_TRAPDOOR = registerSpecialBlock("arcane_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.CHERRY, properties.strength(2f).sound(SoundType.CHERRY_WOOD).noOcclusion()));

    public static final Block TOMATO_CROP = registerBlockWithoutBlockItem("tomato_crop", properties ->
            new TomatoCropBlock(properties.noCollision().randomTicks().instabreak().sound(SoundType.CROP)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block QUICKSAND = registerBlock("quicksand", Quicksand::new,BlockBehaviour.Properties
            .of().strength(0.5F).sound(SoundType.SAND).dynamicShape().noOcclusion().isSuffocating(Blocks::always).isRedstoneConductor(Blocks::never).noCollision(), false);
    public static final Block WEAK_ICE = registerSpecialBlock("weak_ice",
            properties -> new WeakIce(properties.strength(0.5f).sound(SoundType.GLASS).pushReaction(PushReaction.POPPED).noOcclusion()));
    public static final Block DRAGON_SAND = registerSpecialBlock("dragon_sand", properties -> new SandBlock(
            new ColorRGBA(0x2E213A), properties.instrument(NoteBlockInstrument.SNARE).strength(0.55f).sound(SoundType.SAND)));
    public static final Block DRAGON_SANDSTONE = registerSpecialBlock("dragon_sandstone", properties -> new Block(
            properties.instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block DRAGON_SANDSTONE_STAIR = registerSpecialBlock("dragon_sandstone_stair", properties -> new StairBlock(DRAGON_SANDSTONE.defaultBlockState() ,
            properties.requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block DRAGON_SANDSTONE_SLAB = registerSpecialBlock("dragon_sandstone_slab", properties -> new SlabBlock(
            properties.requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block SMOOTH_DRAGON_SANDSTONE = registerSpecialBlock("smooth_dragon_sandstone", properties -> new Block(
            properties.instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block SMOOTH_DRAGON_SANDSTONE_STAIR = registerSpecialBlock("smooth_dragon_sandstone_stair", properties -> new StairBlock(SMOOTH_DRAGON_SANDSTONE.defaultBlockState() ,
            properties.requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block SMOOTH_DRAGON_SANDSTONE_SLAB = registerSpecialBlock("smooth_dragon_sandstone_slab", properties -> new SlabBlock(
            properties.requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block CUT_DRAGON_SANDSTONE = registerSpecialBlock("cut_dragon_sandstone", properties -> new Block(
            properties.instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block CUT_DRAGON_SANDSTONE_SLAB = registerSpecialBlock("cut_dragon_sandstone_slab", properties -> new SlabBlock(
            properties.requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block CHISELED_DRAGON_SANDSTONE = registerSpecialBlock("chiseled_dragon_sandstone", properties -> new Block(
            properties.instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(0.85f)));
    public static final Block VOID_STONE = registerSpecialBlock("void_stone", properties -> new Block(
            properties.instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1f, 10f)));

    public static final Block WILD_CROP = registerSpecialBlock("wild_crop",
            properties -> new TallGrassBlock(properties.replaceable().noCollision().noOcclusion().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).ignitedByLava().pushReaction(PushReaction.POPPED)));

    public static final Block WARPSTONE = registerSpecialBlock("warpstone",
            properties -> new Warpstone(properties.strength(5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));

    public static final Block ECHO_PORTAL = registerSpecialBlock("echo_portal",
            properties -> new EchoPortal(properties.strength(3f).lightLevel(state -> 15).sound(SoundType.GLASS).noOcclusion().pushReaction(PushReaction.IMMOVEABLE)));

    public static final Block CALIBRATED_REDSTONE_LAMP = registerSpecialBlock("calibrated_redstone_lamp",
            properties -> new CalibratedRedstoneLamp(properties.strength(0.3F).lightLevel(CalibratedRedstoneLamp::getLuminance).sound(SoundType.GLASS).requiresCorrectToolForDrops()));
    public static final Block REDSTONE_LAUNCHER = registerSpecialBlock("redstone_launcher",
            properties -> new RedstoneLauncher(properties.sound(SoundType.STONE).strength(0.3f).requiresCorrectToolForDrops()));

    public static final Block PEDESTAL = registerSpecialBlock("pedestal",
            properties -> new Pedestal(properties.strength(3f).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().pushReaction(PushReaction.IMMOVEABLE)));

    public static ResourceKey<Block> getRK(Block block){
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name), toRegister);
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties settings, boolean fireproof) {
        Block toRegister = function.apply(settings.setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name))));
        if(fireproof){
            registerFireproofBlockItem(name, toRegister);
        }else {
            registerBlockItem(name, toRegister);
        }
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name), toRegister);
    }

    private static Block registerSpecialBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name)))));
    }

    private static void registerFireproofBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, name))).fireResistant()));
    }

    public static void registerModBlocks() {
        NebulosaCraft.LOGGER.info("Register Mod Block for " + NebulosaCraft.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(CHROMERITE_BLOCK);
            fabricCreativeModeTabOutput.accept(CHROMERITE_BRICKS);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(CHROMERITE_ORE);
            fabricCreativeModeTabOutput.accept(CHROMERITE_DEEPSLATE_ORE);
        });
    }
}

