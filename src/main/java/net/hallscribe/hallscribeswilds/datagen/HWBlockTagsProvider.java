package net.hallscribe.hallscribeswilds.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.hallscribe.hallscribeswilds.block.HWBlocks;
import net.hallscribe.hallscribeswilds.tags.HWTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class HWBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public HWBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(HWBlocks.getRK(HWBlocks.RAFFY))
                .add(HWBlocks.getRK(HWBlocks.RAFFY_STAIRS))
                .add(HWBlocks.getRK(HWBlocks.RAFFY_SLAB))
                .add(HWBlocks.getRK(HWBlocks.RAFFY_WALL))

                .add(HWBlocks.getRK(HWBlocks.COBBLED_RAFFY))
                .add(HWBlocks.getRK(HWBlocks.COBBLED_RAFFY_STAIRS))
                .add(HWBlocks.getRK(HWBlocks.COBBLED_RAFFY_SLAB))
                .add(HWBlocks.getRK(HWBlocks.COBBLED_RAFFY_WALL))

                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_STAIRS))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_SLAB))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_WALL))

                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_BRICKS))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_BRICK_STAIRS))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_BRICK_SLAB))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_BRICK_WALL));

        tag(BlockTags.WALLS)
                .add(HWBlocks.getRK(HWBlocks.RAFFY_WALL))
                .add(HWBlocks.getRK(HWBlocks.COBBLED_RAFFY_WALL))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_WALL))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_BRICK_WALL));

        tag(HWTags.Blocks.CYPRESS_LOGS)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_LOG))
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_WOOD))
                .add(HWBlocks.getRK(HWBlocks.STRIPPED_CYPRESS_LOG))
                .add(HWBlocks.getRK(HWBlocks.STRIPPED_CYPRESS_WOOD));

        tag(BlockTags.LOGS)
                .addTag(HWTags.Blocks.CYPRESS_LOGS);

        tag(BlockTags.PLANKS)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_PLANKS));

        tag(BlockTags.WOODEN_STAIRS)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_STAIRS));

        tag(BlockTags.WOODEN_SLABS)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_SLAB));

        tag(BlockTags.WOODEN_BUTTONS)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_BUTTON));

        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_PRESSURE_PLATE));

        tag(BlockTags.WOODEN_FENCES)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_FENCE));

        tag(BlockTags.FENCE_GATES)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_FENCE_GATE));

        tag(BlockTags.WOODEN_DOORS)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_DOOR));

        tag(BlockTags.WOODEN_TRAPDOORS)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_TRAPDOOR));

        tag(BlockTags.LEAVES)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_LEAVES));

        tag(BlockTags.FLOWER_POTS)
                .add(HWBlocks.getRK(HWBlocks.POTTED_CYPRESS_SAPLING));

        tag(BlockTags.SHEARS_MINOR_BREAKING_SPEED)
                .add(HWBlocks.getRK(HWBlocks.CYPRESS_LEAVES))
                .add(HWBlocks.getRK(HWBlocks.BELLY_BUSH));

        tag(HWTags.Blocks.RAFFY_BLOCKS)
                .add(HWBlocks.getRK(HWBlocks.RAFFY))
                .add(HWBlocks.getRK(HWBlocks.COBBLED_RAFFY))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY))
                .add(HWBlocks.getRK(HWBlocks.POLISHED_RAFFY_BRICKS));

    }
}
