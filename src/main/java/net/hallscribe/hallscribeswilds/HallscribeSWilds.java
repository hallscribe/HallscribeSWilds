package net.hallscribe.hallscribeswilds;

import net.fabricmc.api.ModInitializer;

import net.hallscribe.hallscribeswilds.block.HWBlocks;
import net.hallscribe.hallscribeswilds.creativemodetab.HWCreativeModeTab;
import net.hallscribe.hallscribeswilds.item.HWItems;

import net.hallscribe.hallscribeswilds.registries.HWFlammableBlocks;
import net.hallscribe.hallscribeswilds.registries.HWStrippableBlocks;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import terrablender.api.TerraBlenderApi;

public class HallscribeSWilds implements ModInitializer, TerraBlenderApi {
	public static final String MOD_ID = "hallscribeswilds";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		HWBlocks.registerHWBlocks();
		HWItems.registerHWItems();
		HWCreativeModeTab.registerModCreativeModeTabs();

		HWFlammableBlocks.registerFlammableBlocks();
		HWStrippableBlocks.registerStrippableBlock();
	}

	@Override
	public void onTerraBlenderInitialized() {
	}
}
