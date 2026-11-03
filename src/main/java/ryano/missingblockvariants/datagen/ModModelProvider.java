package ryano.missingblockvariants.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import ryano.missingblockvariants.block.ModBlocks;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_CHISELED);
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_WALL);
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_CHISELED);
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_STAIRS);
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_WALL);
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE);
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_BUTTON);
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_BRICK_PRESSURE_PLATE);
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_BRICK_BUTTON);
        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_STONE_BRICKS_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_STONE_BRICKS_CHISELED);
        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE);
        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_STONE_BRICK_BUTTON);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }
}
