package net.hallscribe.hallscribeswilds.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.hallscribe.hallscribeswilds.HallscribeSWilds;
import net.hallscribe.hallscribeswilds.block.HWBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public class HWCreativeModeTab {

    public static void registerModCreativeModeTabs() {
        HallscribeSWilds.LOGGER.info("Registering Creative Mode Tab for " + HallscribeSWilds.MOD_ID);

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(HallscribeSWilds.MOD_ID, "hallscribeswilds"),
                FabricCreativeModeTab.builder()
                        .icon(() -> new ItemStack(HWBlocks.CYPRESS_SAPLING))
                        .title(Component.translatable("creativemodetab.hallscribeswilds.hallscribeswilds"))
                        .displayItems((parameters, output) -> {
                            output.accept(HWBlocks.CYPRESS_SAPLING);

                            output.accept(HWBlocks.CYPRESS_LOG);
                            output.accept(HWBlocks.STRIPPED_CYPRESS_LOG);
                            output.accept(HWBlocks.CYPRESS_WOOD);
                            output.accept(HWBlocks.STRIPPED_CYPRESS_WOOD);

                            output.accept(HWBlocks.CYPRESS_PLANKS);
                            output.accept(HWBlocks.CYPRESS_STAIRS);
                            output.accept(HWBlocks.CYPRESS_SLAB);
                            output.accept(HWBlocks.CYPRESS_BUTTON);
                            output.accept(HWBlocks.CYPRESS_PRESSURE_PLATE);
                            output.accept(HWBlocks.CYPRESS_FENCE);
                            output.accept(HWBlocks.CYPRESS_FENCE_GATE);
                            output.accept(HWBlocks.CYPRESS_DOOR);
                            output.accept(HWBlocks.CYPRESS_TRAPDOOR);

                            output.accept(HWBlocks.CYPRESS_LEAVES);

                            output.accept(HWBlocks.RAFFY);
                            output.accept(HWBlocks.RAFFY_STAIRS);
                            output.accept(HWBlocks.RAFFY_SLAB);
                            output.accept(HWBlocks.RAFFY_WALL);

                            output.accept(HWBlocks.COBBLED_RAFFY);
                            output.accept(HWBlocks.COBBLED_RAFFY_STAIRS);
                            output.accept(HWBlocks.COBBLED_RAFFY_SLAB);
                            output.accept(HWBlocks.COBBLED_RAFFY_WALL);

                            output.accept(HWBlocks.POLISHED_RAFFY);
                            output.accept(HWBlocks.POLISHED_RAFFY_STAIRS);
                            output.accept(HWBlocks.POLISHED_RAFFY_SLAB);
                            output.accept(HWBlocks.POLISHED_RAFFY_WALL);

                            output.accept(HWBlocks.POLISHED_RAFFY_BRICKS);
                            output.accept(HWBlocks.POLISHED_RAFFY_BRICK_STAIRS);
                            output.accept(HWBlocks.POLISHED_RAFFY_BRICK_SLAB);
                            output.accept(HWBlocks.POLISHED_RAFFY_BRICK_WALL);

                            output.accept(HWBlocks.BELLY_BUSH);

                        })

                        .build());
    }
}
