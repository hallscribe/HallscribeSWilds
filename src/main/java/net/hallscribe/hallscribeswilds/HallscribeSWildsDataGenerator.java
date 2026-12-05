package net.hallscribe.hallscribeswilds;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.hallscribe.hallscribeswilds.datagen.*;
import net.minecraft.core.RegistrySetBuilder;

public class HallscribeSWildsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(HWModelProvider::new);
		pack.addProvider(HWBlockTagsProvider::new);
		pack.addProvider(HWBlockLootTableProvider::new);
		pack.addProvider(HWItemTagsProvider::new);
		pack.addProvider(HWRecipeProvider::new);
		pack.addProvider(HWRegistryDataProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
	}
}
