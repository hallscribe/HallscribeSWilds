package net.hallscribe.hallscribeswilds.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.hallscribe.hallscribeswilds.block.HWBlocks;
import net.hallscribe.hallscribeswilds.item.HWItems;
import net.hallscribe.hallscribeswilds.tags.HWTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class HWItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public HWItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        tag(HWTags.Items.CYPRESS_LOGS)
                .add(HWItems.getRK(HWBlocks.CYPRESS_LOG.asItem()))
                .add(HWItems.getRK(HWBlocks.CYPRESS_WOOD.asItem()))
                .add(HWItems.getRK(HWBlocks.STRIPPED_CYPRESS_LOG.asItem()))
                .add(HWItems.getRK(HWBlocks.STRIPPED_CYPRESS_WOOD.asItem()));

        tag(ItemTags.LOGS_THAT_BURN)
                .addTag(HWTags.Items.CYPRESS_LOGS);

        tag(ItemTags.PLANKS)
                .add(HWItems.getRK(HWBlocks.CYPRESS_PLANKS.asItem()));

        tag(ItemTags.LEAVES)
                .add(HWItems.getRK(HWBlocks.CYPRESS_LEAVES.asItem()));

        tag(ItemTags.SAPLINGS)
                .add(HWItems.getRK(HWBlocks.CYPRESS_SAPLING.asItem()));

        tag(HWTags.Items.RAFFY)
                .add(HWItems.getRK(HWBlocks.RAFFY.asItem()));

        tag(ItemTags.WALLS)
                .add(HWItems.getRK(HWBlocks.RAFFY_WALL.asItem()));

        tag(ItemTags.WOODEN_DOORS)
                .add(HWItems.getRK(HWBlocks.CYPRESS_DOOR.asItem()));

        tag(ItemTags.WOODEN_TRAPDOORS)
                .add(HWItems.getRK(HWBlocks.CYPRESS_TRAPDOOR.asItem()));
    }
}
