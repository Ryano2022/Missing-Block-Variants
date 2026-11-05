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
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICKS_CRACKED))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICKS_CHISELED))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_PILLAR))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.PRISMARINE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.DARK_PRISMARINE_WALL))
                .add(ModBlocks.getRK(ModBlocks.BASALT_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_BASALT_WALL))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_WALL))
                .add(ModBlocks.getRK(ModBlocks.PURPUR_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_QUARTZ_WALL))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_WALL));

        tag(BlockTags.WALLS)
                .add(ModBlocks.getRK(ModBlocks.STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.PRISMARINE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.DARK_PRISMARINE_WALL))
                .add(ModBlocks.getRK(ModBlocks.BASALT_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_BASALT_WALL))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_WALL))
                .add(ModBlocks.getRK(ModBlocks.PURPUR_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_QUARTZ_WALL))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_WALL));
    }
}
