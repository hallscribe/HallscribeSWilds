package net.hallscribe.hallscribeswilds.registries;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.hallscribe.hallscribeswilds.block.HWBlocks;

public class HWFlammableBlocks {
    public static void registerFlammableBlocks() {
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.STRIPPED_CYPRESS_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.STRIPPED_CYPRESS_WOOD, 5, 5);

        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_PLANKS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_BUTTON, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_PRESSURE_PLATE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_FENCE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_FENCE_GATE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_DOOR, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_TRAPDOOR, 5, 20);

        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.CYPRESS_LEAVES, 30, 60);

        FlammableBlockRegistry.getDefaultInstance().add(HWBlocks.BELLY_BUSH, 30, 60);
    }
}
