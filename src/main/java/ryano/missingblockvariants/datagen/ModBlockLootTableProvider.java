package ryano.missingblockvariants.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import ryano.missingblockvariants.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    // Slabs need their own loot table so a double slab drops 2.
    private void dropSlab(Block slab) {
        add(slab, createSlabItemTable(slab));
    }

    @Override
    public void generate() {
        // Stones
        dropSelf(ModBlocks.STONE_CRACKED);
        dropSelf(ModBlocks.STONE_CHISELED);
        dropSelf(ModBlocks.STONE_WALL);

        // Smooth Stones
        dropSelf(ModBlocks.SMOOTH_STONE_CRACKED);
        dropSelf(ModBlocks.SMOOTH_STONE_CHISELED);
        dropSelf(ModBlocks.SMOOTH_STONE_STAIRS);
        dropSelf(ModBlocks.SMOOTH_STONE_WALL);
        dropSelf(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE);
        dropSelf(ModBlocks.SMOOTH_STONE_BUTTON);

        // Stone Bricks
        dropSelf(ModBlocks.STONE_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.STONE_BRICK_BUTTON);

        // Mossy Stone Bricks
        dropSelf(ModBlocks.MOSSY_STONE_BRICKS_CRACKED);
        dropSelf(ModBlocks.MOSSY_STONE_BRICKS_CHISELED);
        dropSelf(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.MOSSY_STONE_BRICK_BUTTON);

        // Granites
        dropSelf(ModBlocks.GRANITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.GRANITE_BUTTON);
        dropSelf(ModBlocks.POLISHED_GRANITE_WALL);
        dropSelf(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.POLISHED_GRANITE_BUTTON);

        // Diorites
        dropSelf(ModBlocks.DIORITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.DIORITE_BUTTON);
        dropSelf(ModBlocks.POLISHED_DIORITE_WALL);
        dropSelf(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.POLISHED_DIORITE_BUTTON);

        // Andesites
        dropSelf(ModBlocks.ANDESITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.ANDESITE_BUTTON);
        dropSelf(ModBlocks.POLISHED_ANDESITE_WALL);
        dropSelf(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.POLISHED_ANDESITE_BUTTON);

        // Calcites
        dropSelf(ModBlocks.CALCITE_STAIRS);
        dropSlab(ModBlocks.CALCITE_SLAB);
        dropSelf(ModBlocks.CALCITE_WALL);
        dropSelf(ModBlocks.CALCITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.CALCITE_BUTTON);
        dropSelf(ModBlocks.CALCITE_PILLAR);

        dropSelf(ModBlocks.POLISHED_CALCITE);
        dropSelf(ModBlocks.POLISHED_CALCITE_STAIRS);
        dropSlab(ModBlocks.POLISHED_CALCITE_SLAB);
        dropSelf(ModBlocks.POLISHED_CALCITE_WALL);
        dropSelf(ModBlocks.POLISHED_CALCITE_PRESSURE_PLATE);
        dropSelf(ModBlocks.POLISHED_CALCITE_BUTTON);

        dropSelf(ModBlocks.POLISHED_CALCITE_BRICKS);
        dropSelf(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS);
        dropSlab(ModBlocks.POLISHED_CALCITE_BRICK_SLAB);
        dropSelf(ModBlocks.POLISHED_CALCITE_BRICK_WALL);
        dropSelf(ModBlocks.POLISHED_CALCITE_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.POLISHED_CALCITE_BRICK_BUTTON);

        // Snows
        dropSelf(ModBlocks.SNOW_BRICKS);
        dropSelf(ModBlocks.SNOW_BRICK_STAIRS);
        dropSlab(ModBlocks.SNOW_BRICK_SLAB);
        dropSelf(ModBlocks.SNOW_BRICK_WALL);
        dropSelf(ModBlocks.SNOW_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.SNOW_BRICK_BUTTON);

        // Ices
        dropSelf(ModBlocks.PACKED_ICE_CHISELED);
        dropSelf(ModBlocks.PACKED_ICE_BRICKS);
        dropSelf(ModBlocks.PACKED_ICE_BRICK_STAIRS);
        dropSlab(ModBlocks.PACKED_ICE_BRICK_SLAB);
        dropSelf(ModBlocks.PACKED_ICE_BRICK_WALL);
        dropSelf(ModBlocks.PACKED_ICE_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.PACKED_ICE_BRICK_BUTTON);

        // Deepslates
        dropSelf(ModBlocks.DEEPSLATE_STAIRS);
        dropSlab(ModBlocks.DEEPSLATE_SLAB);
        dropSelf(ModBlocks.DEEPSLATE_WALL);
        dropSelf(ModBlocks.DEEPSLATE_PRESSURE_PLATE);
        dropSelf(ModBlocks.DEEPSLATE_BUTTON);

        // Sandstones
        dropSelf(ModBlocks.SMOOTH_SANDSTONE_WALL);
        dropSelf(ModBlocks.SMOOTH_SANDSTONE_PRESSURE_PLATE);
        dropSelf(ModBlocks.SMOOTH_SANDSTONE_BUTTON);

        // Red Sandstones
        dropSelf(ModBlocks.SMOOTH_RED_SANDSTONE_WALL);
        dropSelf(ModBlocks.SMOOTH_RED_SANDSTONE_PRESSURE_PLATE);
        dropSelf(ModBlocks.SMOOTH_RED_SANDSTONE_BUTTON);

        // Prismarines
        dropSelf(ModBlocks.PRISMARINE_BRICK_WALL);
        dropSelf(ModBlocks.PRISMARINE_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.PRISMARINE_BRICK_BUTTON);

        dropSelf(ModBlocks.DARK_PRISMARINE_WALL);
        dropSelf(ModBlocks.DARK_PRISMARINE_PRESSURE_PLATE);
        dropSelf(ModBlocks.DARK_PRISMARINE_BUTTON);

        // Netherracks
        dropSelf(ModBlocks.NETHERRACK_STAIRS);
        dropSlab(ModBlocks.NETHERRACK_SLAB);
        dropSelf(ModBlocks.NETHERRACK_WALL);
        dropSelf(ModBlocks.NETHERRACK_PRESSURE_PLATE);
        dropSelf(ModBlocks.NETHERRACK_BUTTON);

        // Purpurs
        dropSelf(ModBlocks.PURPUR_WALL);
        dropSelf(ModBlocks.PURPUR_PRESSURE_PLATE);
        dropSelf(ModBlocks.PURPUR_BUTTON);

        // Quartz
        dropSelf(ModBlocks.SMOOTH_QUARTZ_WALL);
        dropSelf(ModBlocks.SMOOTH_QUARTZ_PRESSURE_PLATE);
        dropSelf(ModBlocks.SMOOTH_QUARTZ_BUTTON);

        dropSelf(ModBlocks.QUARTZ_BRICK_STAIRS);
        dropSlab(ModBlocks.QUARTZ_BRICK_SLAB);
        dropSelf(ModBlocks.QUARTZ_BRICK_WALL);
        dropSelf(ModBlocks.QUARTZ_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.QUARTZ_BRICK_BUTTON);
    }
}
