package ryano.missingblockvariants.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import ryano.missingblockvariants.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.STONE_CRACKED))
                .add(ModBlocks.getRK(ModBlocks.STONE_CHISELED))
                .add(ModBlocks.getRK(ModBlocks.STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_CRACKED))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_CHISELED))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.STONE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.STONE_BRICK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICKS_CRACKED))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICKS_CHISELED))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICK_BUTTON));
    }
}
