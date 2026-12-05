package net.hallscribe.hallscribeswilds.registries;

import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.hallscribe.hallscribeswilds.block.HWBlocks;

public class HWStrippableBlocks {
    public static void registerStrippableBlock() {
        BlockTransformerHelper.registerStripping(
                HWBlocks.CYPRESS_LOG,
                HWBlocks.STRIPPED_CYPRESS_LOG
        );
        BlockTransformerHelper.registerStripping(
                HWBlocks.CYPRESS_WOOD,
                HWBlocks.STRIPPED_CYPRESS_WOOD
        );
    }
}
