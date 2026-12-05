package net.hallscribe.hallscribeswilds.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.hallscribe.hallscribeswilds.block.HWBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;

public class HWModelProvider extends FabricModelProvider {
    public HWModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.woodProvider(HWBlocks.CYPRESS_LOG).log(HWBlocks.CYPRESS_LOG).wood(HWBlocks.CYPRESS_WOOD);
        blockModelGenerators.woodProvider(HWBlocks.STRIPPED_CYPRESS_LOG).log(HWBlocks.STRIPPED_CYPRESS_LOG).wood(HWBlocks.STRIPPED_CYPRESS_WOOD);

        blockModelGenerators.createTrivialCube(HWBlocks.CYPRESS_LEAVES);

        blockModelGenerators.createPlantWithDefaultItem(HWBlocks.CYPRESS_SAPLING, HWBlocks.POTTED_CYPRESS_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);

        blockModelGenerators.createCrossBlockWithDefaultItem(HWBlocks.BELLY_BUSH, BlockModelGenerators.PlantType.TINTED);

        blockModelGenerators.family(HWBlocks.CYPRESS_PLANKS)
                .stairs(HWBlocks.CYPRESS_STAIRS)
                .slab(HWBlocks.CYPRESS_SLAB)
                .button(HWBlocks.CYPRESS_BUTTON)
                .pressurePlate(HWBlocks.CYPRESS_PRESSURE_PLATE)
                .fence(HWBlocks.CYPRESS_FENCE)
                .fenceGate(HWBlocks.CYPRESS_FENCE_GATE);

        blockModelGenerators.createDoor(HWBlocks.CYPRESS_DOOR);
        blockModelGenerators.createOrientableTrapdoor(HWBlocks.CYPRESS_TRAPDOOR);


        blockModelGenerators.family(HWBlocks.RAFFY)
                .stairs(HWBlocks.RAFFY_STAIRS)
                .slab(HWBlocks.RAFFY_SLAB)
                .wall(HWBlocks.RAFFY_WALL);

        blockModelGenerators.family(HWBlocks.COBBLED_RAFFY)
                .stairs(HWBlocks.COBBLED_RAFFY_STAIRS)
                .slab(HWBlocks.COBBLED_RAFFY_SLAB)
                .wall(HWBlocks.COBBLED_RAFFY_WALL);

        blockModelGenerators.family(HWBlocks.POLISHED_RAFFY)
                .stairs(HWBlocks.POLISHED_RAFFY_STAIRS)
                .slab(HWBlocks.POLISHED_RAFFY_SLAB)
                .wall(HWBlocks.POLISHED_RAFFY_WALL);

        blockModelGenerators.family(HWBlocks.POLISHED_RAFFY_BRICKS)
                .stairs(HWBlocks.POLISHED_RAFFY_BRICK_STAIRS)
                .slab(HWBlocks.POLISHED_RAFFY_BRICK_SLAB)
                .wall(HWBlocks.POLISHED_RAFFY_BRICK_WALL);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
    }
}
