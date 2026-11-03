package ryano.missingblockvariants;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ryano.missingblockvariants.block.ModBlocks;
import ryano.missingblockvariants.creativemodetab.ModCreativeModeTabs;

public class MissingBlockVariants implements ModInitializer {
	public static final String MOD_ID = "missingblockvariants";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModBlocks.registerModBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
