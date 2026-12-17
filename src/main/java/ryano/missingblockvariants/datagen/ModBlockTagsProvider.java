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
                // Stones
                .add(ModBlocks.getRK(ModBlocks.STONE_CRACKED))
                .add(ModBlocks.getRK(ModBlocks.STONE_CHISELED))
                .add(ModBlocks.getRK(ModBlocks.STONE_WALL))
                // Smooth Stones
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_CRACKED))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_CHISELED))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_BUTTON))
                // Stone Bricks
                .add(ModBlocks.getRK(ModBlocks.STONE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.STONE_BRICK_BUTTON))
                // Mossy Stone Bricks
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICKS_CRACKED))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICKS_CHISELED))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICK_BUTTON))
                // Granites
                .add(ModBlocks.getRK(ModBlocks.GRANITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.GRANITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_BUTTON))
                // Diorites
                .add(ModBlocks.getRK(ModBlocks.DIORITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.DIORITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_BUTTON))
                // Andesites
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_BUTTON))
                // Calcites
                .add(ModBlocks.getRK(ModBlocks.CALCITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_PILLAR))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_BUTTON))
                // Snows
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_BUTTON))
                // Ices
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_CHISELED))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_BUTTON))
                // Deepslates
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_WALL))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_BUTTON))
                // Sandstones
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_BUTTON))
                // Red Sandstones
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_BUTTON))
                // Prismarines
                .add(ModBlocks.getRK(ModBlocks.PRISMARINE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.PRISMARINE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.PRISMARINE_BRICK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.DARK_PRISMARINE_WALL))
                .add(ModBlocks.getRK(ModBlocks.DARK_PRISMARINE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.DARK_PRISMARINE_BUTTON))
                // Netherracks
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_WALL))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_BUTTON))
                // Purpurs
                .add(ModBlocks.getRK(ModBlocks.PURPUR_WALL))
                .add(ModBlocks.getRK(ModBlocks.PURPUR_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.PURPUR_BUTTON))
                // Quartz
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_QUARTZ_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_QUARTZ_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_QUARTZ_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_BUTTON));

        tag(BlockTags.STAIRS)
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_STAIRS));

        tag(BlockTags.SLABS)
                .add(ModBlocks.getRK(ModBlocks.CALCITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_SLAB));

        tag(BlockTags.WALLS)
                .add(ModBlocks.getRK(ModBlocks.STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.PRISMARINE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.DARK_PRISMARINE_WALL))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_WALL))
                .add(ModBlocks.getRK(ModBlocks.PURPUR_WALL))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_QUARTZ_WALL))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_WALL));

        tag(BlockTags.STONE_PRESSURE_PLATES)
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.STONE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.GRANITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.DIORITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.PRISMARINE_BRICK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.DARK_PRISMARINE_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.PURPUR_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_QUARTZ_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_PRESSURE_PLATE));

        tag(BlockTags.STONE_BUTTONS)
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_STONE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.STONE_BRICK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.MOSSY_STONE_BRICK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.GRANITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.DIORITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_GRANITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DIORITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_ANDESITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_BRICK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.SNOW_BRICK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.PACKED_ICE_BRICK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_SANDSTONE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_RED_SANDSTONE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.PRISMARINE_BRICK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.DARK_PRISMARINE_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.NETHERRACK_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.PURPUR_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.SMOOTH_QUARTZ_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_BRICK_BUTTON));
    }
}
