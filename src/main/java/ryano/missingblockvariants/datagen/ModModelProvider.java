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
        // Stones
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.STONE_CHISELED);
        blockModelGenerators.family(Blocks.STONE)
                .wall(ModBlocks.STONE_WALL);

        // Smooth Stones
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.SMOOTH_STONE_CHISELED);
        blockModelGenerators.family(Blocks.SMOOTH_STONE)
                .stairs(ModBlocks.SMOOTH_STONE_STAIRS)
                .wall(ModBlocks.SMOOTH_STONE_WALL)
                .pressurePlate(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE)
                .button(ModBlocks.SMOOTH_STONE_BUTTON);

        // Stone Bricks
        blockModelGenerators.family(Blocks.STONE_BRICKS)
                .pressurePlate(ModBlocks.STONE_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.STONE_BRICK_BUTTON);

        // Mossy Stone Bricks
        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_STONE_BRICKS_CRACKED);
        blockModelGenerators.createTrivialCube(ModBlocks.MOSSY_STONE_BRICKS_CHISELED);
        blockModelGenerators.family(Blocks.MOSSY_STONE_BRICKS)
                .pressurePlate(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.MOSSY_STONE_BRICK_BUTTON);

        // Granites
        blockModelGenerators.family(Blocks.GRANITE)
                .pressurePlate(ModBlocks.GRANITE_PRESSURE_PLATE)
                .button(ModBlocks.GRANITE_BUTTON);

        blockModelGenerators.family(Blocks.POLISHED_GRANITE)
                .wall(ModBlocks.POLISHED_GRANITE_WALL)
                .pressurePlate(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE)
                .button(ModBlocks.POLISHED_GRANITE_BUTTON);

        // Diorites
        blockModelGenerators.family(Blocks.DIORITE)
                .pressurePlate(ModBlocks.DIORITE_PRESSURE_PLATE)
                .button(ModBlocks.DIORITE_BUTTON);

        blockModelGenerators.family(Blocks.POLISHED_DIORITE)
                .wall(ModBlocks.POLISHED_DIORITE_WALL)
                .pressurePlate(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE)
                .button(ModBlocks.POLISHED_DIORITE_BUTTON);

        // Andesites
        blockModelGenerators.family(Blocks.ANDESITE)
                .pressurePlate(ModBlocks.ANDESITE_PRESSURE_PLATE)
                .button(ModBlocks.ANDESITE_BUTTON);

        blockModelGenerators.family(Blocks.POLISHED_ANDESITE)
                .wall(ModBlocks.POLISHED_ANDESITE_WALL)
                .pressurePlate(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE)
                .button(ModBlocks.POLISHED_ANDESITE_BUTTON);

        // Calcites
        blockModelGenerators.family(Blocks.CALCITE)
                .stairs(ModBlocks.CALCITE_STAIRS)
                .slab(ModBlocks.CALCITE_SLAB)
                .wall(ModBlocks.CALCITE_WALL)
                .pressurePlate(ModBlocks.CALCITE_PRESSURE_PLATE)
                .button(ModBlocks.CALCITE_BUTTON);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.CALCITE_PILLAR, TexturedModel.COLUMN);

        blockModelGenerators.family(ModBlocks.POLISHED_CALCITE)
                .stairs(ModBlocks.POLISHED_CALCITE_STAIRS)
                .slab(ModBlocks.POLISHED_CALCITE_SLAB)
                .wall(ModBlocks.POLISHED_CALCITE_WALL)
                .pressurePlate(ModBlocks.POLISHED_CALCITE_PRESSURE_PLATE)
                .button(ModBlocks.POLISHED_CALCITE_BUTTON);

        blockModelGenerators.family(ModBlocks.POLISHED_CALCITE_BRICKS)
                .stairs(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS)
                .slab(ModBlocks.POLISHED_CALCITE_BRICK_SLAB)
                .wall(ModBlocks.POLISHED_CALCITE_BRICK_WALL)
                .pressurePlate(ModBlocks.POLISHED_CALCITE_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.POLISHED_CALCITE_BRICK_BUTTON);

        // Snows
        blockModelGenerators.family(ModBlocks.SNOW_BRICKS)
                .stairs(ModBlocks.SNOW_BRICK_STAIRS)
                .slab(ModBlocks.SNOW_BRICK_SLAB)
                .wall(ModBlocks.SNOW_BRICK_WALL)
                .pressurePlate(ModBlocks.SNOW_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.SNOW_BRICK_BUTTON);

        // Ices
        blockModelGenerators.createTrivialCube(ModBlocks.PACKED_ICE_CHISELED);
        blockModelGenerators.family(ModBlocks.PACKED_ICE_BRICKS)
                .stairs(ModBlocks.PACKED_ICE_BRICK_STAIRS)
                .slab(ModBlocks.PACKED_ICE_BRICK_SLAB)
                .wall(ModBlocks.PACKED_ICE_BRICK_WALL)
                .pressurePlate(ModBlocks.PACKED_ICE_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.PACKED_ICE_BRICK_BUTTON);

        // Deepslates
        blockModelGenerators.family(Blocks.DEEPSLATE)
                .stairs(ModBlocks.DEEPSLATE_STAIRS)
                .slab(ModBlocks.DEEPSLATE_SLAB)
                .wall(ModBlocks.DEEPSLATE_WALL)
                .pressurePlate(ModBlocks.DEEPSLATE_PRESSURE_PLATE)
                .button(ModBlocks.DEEPSLATE_BUTTON);

        // Sandstones
        blockModelGenerators.family(Blocks.SMOOTH_SANDSTONE)
                .wall(ModBlocks.SMOOTH_SANDSTONE_WALL)
                .pressurePlate(ModBlocks.SMOOTH_SANDSTONE_PRESSURE_PLATE)
                .button(ModBlocks.SMOOTH_SANDSTONE_BUTTON);

        // Red Sandstones
        blockModelGenerators.family(Blocks.SMOOTH_RED_SANDSTONE)
                .wall(ModBlocks.SMOOTH_RED_SANDSTONE_WALL)
                .pressurePlate(ModBlocks.SMOOTH_RED_SANDSTONE_PRESSURE_PLATE)
                .button(ModBlocks.SMOOTH_RED_SANDSTONE_BUTTON);

        // Prismarines
        blockModelGenerators.family(Blocks.PRISMARINE_BRICKS)
                .wall(ModBlocks.PRISMARINE_BRICK_WALL)
                .pressurePlate(ModBlocks.PRISMARINE_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.PRISMARINE_BRICK_BUTTON);

        blockModelGenerators.family(Blocks.DARK_PRISMARINE)
                .wall(ModBlocks.DARK_PRISMARINE_WALL)
                .pressurePlate(ModBlocks.DARK_PRISMARINE_PRESSURE_PLATE)
                .button(ModBlocks.DARK_PRISMARINE_BUTTON);

        // Netherracks
        blockModelGenerators.family(Blocks.NETHERRACK)
                .stairs(ModBlocks.NETHERRACK_STAIRS)
                .slab(ModBlocks.NETHERRACK_SLAB)
                .wall(ModBlocks.NETHERRACK_WALL)
                .pressurePlate(ModBlocks.NETHERRACK_PRESSURE_PLATE)
                .button(ModBlocks.NETHERRACK_BUTTON);

        // Purpurs
        blockModelGenerators.family(Blocks.PURPUR_BLOCK)
                .wall(ModBlocks.PURPUR_WALL)
                .pressurePlate(ModBlocks.PURPUR_PRESSURE_PLATE)
                .button(ModBlocks.PURPUR_BUTTON);

        // Quartz
        blockModelGenerators.family(Blocks.SMOOTH_QUARTZ)
                .wall(ModBlocks.SMOOTH_QUARTZ_WALL)
                .pressurePlate(ModBlocks.SMOOTH_QUARTZ_PRESSURE_PLATE)
                .button(ModBlocks.SMOOTH_QUARTZ_BUTTON);

        blockModelGenerators.family(Blocks.QUARTZ_BRICKS)
                .stairs(ModBlocks.QUARTZ_BRICK_STAIRS)
                .slab(ModBlocks.QUARTZ_BRICK_SLAB)
                .wall(ModBlocks.QUARTZ_BRICK_WALL)
                .pressurePlate(ModBlocks.QUARTZ_BRICK_PRESSURE_PLATE)
                .button(ModBlocks.QUARTZ_BRICK_BUTTON);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }
}
