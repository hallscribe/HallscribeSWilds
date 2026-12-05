package net.hallscribe.hallscribeswilds.block;

import net.hallscribe.hallscribeswilds.HallscribeSWilds;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class HWBlocks {

    public static final Block CYPRESS_SAPLING = registerBlock("cypress_sapling",
            properties -> new SaplingBlock(TreeGrower.BIRCH, properties
                    .mapColor(MapColor.METAL).noCollision().randomTicks().instabreak()
                    .sound(SoundType.GRASS).pushReaction(PushReaction.POPPED)));
    public static final Block POTTED_CYPRESS_SAPLING = registerBlockWithoutBlockItem("potted_cypress_sapling",
            properties -> new FlowerPotBlock(CYPRESS_SAPLING, properties
                    .instabreak().noOcclusion().pushReaction(PushReaction.POPPED)));

    public static final Block BELLY_BUSH = registerBlock("belly_bush",
            properties -> new BushBlock(properties
                    .mapColor(MapColor.PLANT)
                    .replaceable()
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));


    public static final Block CYPRESS_LOG = registerBlock("cypress_log",
            properties -> new RotatedPillarBlock(properties
                    .strength(2f)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.PUSH)
                    .ignitedByLava()));
    public static final Block STRIPPED_CYPRESS_LOG = registerBlock("stripped_cypress_log",
            properties -> new RotatedPillarBlock(properties
                    .strength(2f)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.PUSH)
                    .ignitedByLava()
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)));
    public static final Block CYPRESS_WOOD = registerBlock("cypress_wood",
            properties -> new RotatedPillarBlock(properties
                    .strength(2f)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.PUSH)
                    .ignitedByLava()));
    public static final Block STRIPPED_CYPRESS_WOOD = registerBlock("stripped_cypress_wood",
            properties -> new RotatedPillarBlock(properties
                    .strength(2f)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(SoundType.WOOD)
                    .pushReaction(PushReaction.PUSH)
                    .ignitedByLava()
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)));


    public static final Block CYPRESS_PLANKS = registerBlock("cypress_planks",
            properties -> new Block(cypressWoodProperties(properties)));
    public static final Block CYPRESS_STAIRS = registerStairBlock(
            "cypress_stairs", CYPRESS_PLANKS, HWBlocks::cypressWoodProperties);
    public static final Block CYPRESS_SLAB = registerSlabBlock(
            "cypress_slab", HWBlocks::cypressWoodProperties);

    public static final Block CYPRESS_BUTTON = registerButtonBlock("cypress_button", BlockSetType.ACACIA);
    public static final Block CYPRESS_PRESSURE_PLATE = registerPressurePlateBlock(
            "cypress_pressure_plate", BlockSetType.ACACIA);
    public static final Block CYPRESS_FENCE = registerFenceBlock("cypress_fence");
    public static final Block CYPRESS_FENCE_GATE = registerFenceGateBlock("cypress_fence_gate", WoodType.ACACIA);
    public static final Block CYPRESS_DOOR = registerBlock("cypress_door",
            properties -> new DoorBlock(BlockSetType.ACACIA, cypressWoodProperties(properties).noOcclusion()));
    public static final Block CYPRESS_TRAPDOOR = registerBlock("cypress_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.ACACIA, cypressWoodProperties(properties).noOcclusion()));

    public static final Block CYPRESS_LEAVES = registerBlock("cypress_leaves",
            Blocks.leavesProperties(SoundType.GRASS),
            properties -> new UntintedParticleLeavesBlock(
                    0.01F,
                    ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, 0xbbbf6a),
                    AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.TERRACOTTA_GREEN)));


    public static final Block RAFFY = registerBlock("raffy",
            properties -> new Block(raffiStoneProperties(properties)));
    public static final Block RAFFY_STAIRS = registerStairBlock(
            "raffy_stairs", RAFFY, HWBlocks::raffiStoneProperties);
    public static final Block RAFFY_SLAB = registerSlabBlock(
            "raffy_slab", HWBlocks::raffiStoneProperties);
    public static final Block RAFFY_WALL = registerWallBlock(
            "raffy_wall", HWBlocks::raffiStoneProperties);

    public static final Block COBBLED_RAFFY = registerBlock("cobbled_raffy",
            properties -> new Block(raffiStoneProperties(properties)));
    public static final Block COBBLED_RAFFY_STAIRS = registerStairBlock(
            "cobbled_raffy_stairs", COBBLED_RAFFY, HWBlocks::raffiStoneProperties);
    public static final Block COBBLED_RAFFY_SLAB = registerSlabBlock(
            "cobbled_raffy_slab", HWBlocks::raffiStoneProperties);
    public static final Block COBBLED_RAFFY_WALL = registerWallBlock(
            "cobbled_raffy_wall", HWBlocks::raffiStoneProperties);

    public static final Block POLISHED_RAFFY = registerBlock("polished_raffy",
            properties -> new Block(raffiStoneProperties(properties)));
    public static final Block POLISHED_RAFFY_STAIRS = registerStairBlock(
            "polished_raffy_stairs", POLISHED_RAFFY, HWBlocks::raffiStoneProperties);
    public static final Block POLISHED_RAFFY_SLAB = registerSlabBlock(
            "polished_raffy_slab", HWBlocks::raffiStoneProperties);
    public static final Block POLISHED_RAFFY_WALL = registerWallBlock(
            "polished_raffy_wall", HWBlocks::raffiStoneProperties);

    public static final Block POLISHED_RAFFY_BRICKS = registerBlock("polished_raffy_bricks",
            properties -> new Block(raffiStoneProperties(properties)));
    public static final Block POLISHED_RAFFY_BRICK_STAIRS = registerStairBlock(
            "polished_raffy_brick_stairs", POLISHED_RAFFY_BRICKS, HWBlocks::raffiStoneProperties);
    public static final Block POLISHED_RAFFY_BRICK_SLAB = registerSlabBlock(
            "polished_raffy_brick_slab", HWBlocks::raffiStoneProperties);
    public static final Block POLISHED_RAFFY_BRICK_WALL = registerWallBlock(
            "polished_raffy_brick_wall", HWBlocks::raffiStoneProperties);

    private static BlockBehaviour.Properties cypressWoodProperties(BlockBehaviour.Properties properties) {
        return properties
                .strength(2f, 3f)
                .sound(SoundType.WOOD)
                .pushReaction(PushReaction.PUSH)
                .ignitedByLava()
                .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN);
    }

    private static Block registerButtonBlock(String name, BlockSetType blockSetType) {
        return registerBlock(name, properties -> new ButtonBlock(blockSetType, 20,
                cypressWoodProperties(properties).noCollision().strength(0.5F)));
    }

    private static Block registerPressurePlateBlock(String name, BlockSetType blockSetType) {
        return registerBlock(name, properties -> new PressurePlateBlock(blockSetType,
                cypressWoodProperties(properties)
                        .forceSolidOn()
                        .instrument(NoteBlockInstrument.BASS)
                        .noCollision()
                        .strength(0.5F)
                        .pushReaction(PushReaction.POPPED)));
    }

    private static Block registerFenceBlock(String name) {
        return registerBlock(name, properties -> new FenceBlock(cypressWoodProperties(properties)));
    }

    private static Block registerFenceGateBlock(String name, WoodType woodType) {
        return registerBlock(name, properties -> new FenceGateBlock(woodType, cypressWoodProperties(properties)));
    }

    private static BlockBehaviour.Properties raffiStoneProperties(BlockBehaviour.Properties properties) {
        return properties
                .requiresCorrectToolForDrops()
                .strength(1.5F, 6.0F)
                .sound(SoundType.STONE)
                .pushReaction(PushReaction.PUSH)
                .mapColor(MapColor.TERRACOTTA_WHITE);
    }

    public static  Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        return registerBlock(name, BlockBehaviour.Properties.of(), function);
    }

    private static Block registerStairBlock(String name, Block baseBlock,
                                            Function<BlockBehaviour.Properties, BlockBehaviour.Properties> properties) {
        return registerBlock(name, input -> new StairBlock(baseBlock.defaultBlockState(),
                properties.apply(input)));
    }

    private static Block registerSlabBlock(String name,
                                           Function<BlockBehaviour.Properties, BlockBehaviour.Properties> properties) {
        return registerBlock(name, input -> new SlabBlock(properties.apply(input)));
    }

    private static Block registerWallBlock(String name,
                                           Function<BlockBehaviour.Properties, BlockBehaviour.Properties> properties) {
        return registerBlock(name, input -> new WallBlock(properties.apply(input)));
    }

    private static Block registerBlock(String name, BlockBehaviour.Properties properties, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(properties.setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, name), toRegister);
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, name))));
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, name)))));
    }

    public static void registerHWBlocks() {
        HallscribeSWilds.LOGGER.info("Registering Blocks for " + HallscribeSWilds.MOD_ID);
    }

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }
}
