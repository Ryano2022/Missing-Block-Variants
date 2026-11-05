package ryano.missingblockvariants.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.TexturedModel;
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

        blockModelGenerators.family(Blocks.POLISHED_GRANITE)
                .wall(ModBlocks.POLISHED_GRANITE_WALL);

        blockModelGenerators.family(Blocks.POLISHED_DIORITE)
                .wall(ModBlocks.POLISHED_DIORITE_WALL);

        blockModelGenerators.family(Blocks.POLISHED_ANDESITE)
                .wall(ModBlocks.POLISHED_ANDESITE_WALL);

        blockModelGenerators.family(Blocks.CALCITE)
                .wall(ModBlocks.CALCITE_WALL);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.CALCITE_PILLAR, TexturedModel.COLUMN);

        blockModelGenerators.family(ModBlocks.POLISHED_CALCITE)
                .wall(ModBlocks.POLISHED_CALCITE_WALL);

        blockModelGenerators.family(ModBlocks.POLISHED_CALCITE_BRICKS)
                .wall(ModBlocks.POLISHED_CALCITE_BRICK_WALL);

        blockModelGenerators.family(Blocks.DEEPSLATE)
                .wall(ModBlocks.DEEPSLATE_WALL);

        blockModelGenerators.family(Blocks.SMOOTH_SANDSTONE)
                .wall(ModBlocks.SMOOTH_SANDSTONE_WALL);

        blockModelGenerators.family(Blocks.SMOOTH_RED_SANDSTONE)
                .wall(ModBlocks.SMOOTH_RED_SANDSTONE_WALL);

        blockModelGenerators.family(Blocks.PRISMARINE_BRICKS)
                .wall(ModBlocks.PRISMARINE_BRICK_WALL);

        blockModelGenerators.family(Blocks.DARK_PRISMARINE)
                .wall(ModBlocks.DARK_PRISMARINE_WALL);

        blockModelGenerators.family(Blocks.BASALT)
                .wall(ModBlocks.BASALT_WALL);

        blockModelGenerators.family(Blocks.SMOOTH_BASALT)
                .wall(ModBlocks.SMOOTH_BASALT_WALL);

        blockModelGenerators.family(Blocks.NETHERRACK)
                .wall(ModBlocks.NETHERRACK_WALL);

        blockModelGenerators.family(Blocks.PURPUR_BLOCK)
                .wall(ModBlocks.PURPUR_WALL);

        blockModelGenerators.family(Blocks.SMOOTH_QUARTZ)
                .wall(ModBlocks.SMOOTH_QUARTZ_WALL);

        blockModelGenerators.family(Blocks.QUARTZ_BRICKS)
                .wall(ModBlocks.QUARTZ_BRICK_WALL);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }
}
