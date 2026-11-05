package ryano.missingblockvariants.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.world.level.block.Blocks;
import ryano.missingblockvariants.block.ModBlocks;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_CHISELED);
        blockModelGenerators.family(Blocks.STONE)
                .wall(ModBlocks.STONE_WALL);

        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_CHISELED);
        blockModelGenerators.family(Blocks.SMOOTH_STONE)
                .stairs(ModBlocks.SMOOTH_STONE_STAIRS)
                .wall(ModBlocks.SMOOTH_STONE_WALL)
                .pressurePlate(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE)
                .button(ModBlocks.SMOOTH_STONE_BUTTON);

        blockModelGenerators.family(Blocks.STONE_BRICKS)
                .pressurePlate(ModBlocks.STONE_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.STONE_BRICK_BUTTON);

        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_STONE_BRICKS_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_STONE_BRICKS_CHISELED);
        blockModelGenerators.family(Blocks.MOSSY_STONE_BRICKS)
                .pressurePlate(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.MOSSY_STONE_BRICK_BUTTON);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }
}
