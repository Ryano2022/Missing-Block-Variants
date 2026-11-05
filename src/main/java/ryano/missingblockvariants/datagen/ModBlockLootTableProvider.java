package ryano.missingblockvariants.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import ryano.missingblockvariants.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.STONE_CRACKED);
        dropSelf(ModBlocks.STONE_CHISELED);
        dropSelf(ModBlocks.STONE_WALL);
        dropSelf(ModBlocks.SMOOTH_STONE_CRACKED);
        dropSelf(ModBlocks.SMOOTH_STONE_CHISELED);
        dropSelf(ModBlocks.SMOOTH_STONE_STAIRS);
        dropSelf(ModBlocks.SMOOTH_STONE_WALL);
        dropSelf(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE);
        dropSelf(ModBlocks.SMOOTH_STONE_BUTTON);
        dropSelf(ModBlocks.STONE_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.STONE_BRICK_BUTTON);
        dropSelf(ModBlocks.MOSSY_STONE_BRICKS_CRACKED);
        dropSelf(ModBlocks.MOSSY_STONE_BRICKS_CHISELED);
        dropSelf(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE);
        dropSelf(ModBlocks.MOSSY_STONE_BRICK_BUTTON);
        dropSelf(ModBlocks.POLISHED_GRANITE_WALL);
        dropSelf(ModBlocks.POLISHED_DIORITE_WALL);
        dropSelf(ModBlocks.POLISHED_ANDESITE_WALL);
        dropSelf(ModBlocks.CALCITE_WALL);
        dropSelf(ModBlocks.CALCITE_PILLAR);
        dropSelf(ModBlocks.POLISHED_CALCITE);
        dropSelf(ModBlocks.POLISHED_CALCITE_WALL);
        dropSelf(ModBlocks.POLISHED_CALCITE_BRICKS);
        dropSelf(ModBlocks.POLISHED_CALCITE_BRICK_WALL);
        dropSelf(ModBlocks.DEEPSLATE_WALL);
        dropSelf(ModBlocks.SMOOTH_SANDSTONE_WALL);
        dropSelf(ModBlocks.SMOOTH_RED_SANDSTONE_WALL);
        dropSelf(ModBlocks.PRISMARINE_BRICK_WALL);
        dropSelf(ModBlocks.DARK_PRISMARINE_WALL);
        dropSelf(ModBlocks.BASALT_WALL);
        dropSelf(ModBlocks.SMOOTH_BASALT_WALL);
        dropSelf(ModBlocks.NETHERRACK_WALL);
        dropSelf(ModBlocks.PURPUR_WALL);
        dropSelf(ModBlocks.SMOOTH_QUARTZ_WALL);
        dropSelf(ModBlocks.QUARTZ_BRICK_WALL);
    }
}
