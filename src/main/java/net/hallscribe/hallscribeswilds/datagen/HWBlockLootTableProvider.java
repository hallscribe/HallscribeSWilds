package net.hallscribe.hallscribeswilds.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.hallscribe.hallscribeswilds.block.HWBlocks;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class HWBlockLootTableProvider extends FabricBlockLootSubProvider {
    public HWBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(HWBlocks.CYPRESS_SAPLING);
        add(HWBlocks.POTTED_CYPRESS_SAPLING, block -> createPotFlowerItemTable(HWBlocks.CYPRESS_SAPLING));

        add(HWBlocks.BELLY_BUSH, noDrop());

        add(HWBlocks.CYPRESS_LEAVES, block -> createLeavesDrops(block, HWBlocks.CYPRESS_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));

        dropSelf(HWBlocks.CYPRESS_LOG);
        dropSelf(HWBlocks.CYPRESS_WOOD);
        dropSelf(HWBlocks.STRIPPED_CYPRESS_LOG);
        dropSelf(HWBlocks.STRIPPED_CYPRESS_WOOD);

        dropSelf(HWBlocks.CYPRESS_PLANKS);
        dropSelf(HWBlocks.CYPRESS_STAIRS);
        add(HWBlocks.CYPRESS_SLAB, createSlabItemTable(HWBlocks.CYPRESS_SLAB));
        dropSelf(HWBlocks.CYPRESS_BUTTON);
        dropSelf(HWBlocks.CYPRESS_PRESSURE_PLATE);
        dropSelf(HWBlocks.CYPRESS_FENCE);
        dropSelf(HWBlocks.CYPRESS_FENCE_GATE);
        add(HWBlocks.CYPRESS_DOOR, this::createDoorTable);
        dropSelf(HWBlocks.CYPRESS_TRAPDOOR);

        dropSelf(HWBlocks.RAFFY);
        dropSelf(HWBlocks.RAFFY_STAIRS);
        add(HWBlocks.RAFFY_SLAB, createSlabItemTable(HWBlocks.RAFFY_SLAB));
        dropSelf(HWBlocks.RAFFY_WALL);

        dropSelf(HWBlocks.COBBLED_RAFFY);
        dropSelf(HWBlocks.COBBLED_RAFFY_STAIRS);
        add(HWBlocks.COBBLED_RAFFY_SLAB, createSlabItemTable(HWBlocks.COBBLED_RAFFY_SLAB));
        dropSelf(HWBlocks.COBBLED_RAFFY_WALL);

        dropSelf(HWBlocks.POLISHED_RAFFY);
        dropSelf(HWBlocks.POLISHED_RAFFY_STAIRS);
        add(HWBlocks.POLISHED_RAFFY_SLAB, createSlabItemTable(HWBlocks.POLISHED_RAFFY_SLAB));
        dropSelf(HWBlocks.POLISHED_RAFFY_WALL);

        dropSelf(HWBlocks.POLISHED_RAFFY_BRICKS);
        dropSelf(HWBlocks.POLISHED_RAFFY_BRICK_STAIRS);
        add(HWBlocks.POLISHED_RAFFY_BRICK_SLAB, createSlabItemTable(HWBlocks.POLISHED_RAFFY_BRICK_SLAB));
        dropSelf(HWBlocks.POLISHED_RAFFY_BRICK_WALL);
    }
}
