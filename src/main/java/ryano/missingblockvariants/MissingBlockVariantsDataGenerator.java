package ryano.missingblockvariants;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import ryano.missingblockvariants.datagen.ModBlockLootTableProvider;
import ryano.missingblockvariants.datagen.ModBlockTagsProvider;
import ryano.missingblockvariants.datagen.ModModelProvider;
import ryano.missingblockvariants.datagen.ModRecipeProvider;

public class MissingBlockVariantsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
