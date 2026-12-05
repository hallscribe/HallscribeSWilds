package net.hallscribe.hallscribeswilds;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.hallscribe.hallscribeswilds.block.HWBlocks;
import net.minecraft.client.color.block.BlockTintSources;

import java.util.List;

public class HallscribeSWildsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockColorRegistry.register(
                List.of(BlockTintSources.grass()),
                HWBlocks.BELLY_BUSH
        );
    }
}
