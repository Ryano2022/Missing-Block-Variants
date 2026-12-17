package ryano.missingblockvariants.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import ryano.missingblockvariants.block.ModBlocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {

            private void makeStairs(ItemLike stairs, ItemLike base) {
                stairBuilder(stairs, Ingredient.of(base))
                        .unlockedBy(getHasName(base), has(base))
                        .save(output);
            }

            private void makeSlab(ItemLike slab, ItemLike base) {
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, slab, Ingredient.of(base))
                        .unlockedBy(getHasName(base), has(base))
                        .save(output);
            }

            private void makeWall(ItemLike wall, ItemLike base) {
                wallBuilder(RecipeCategory.BUILDING_BLOCKS, wall, Ingredient.of(base))
                        .unlockedBy(getHasName(base), has(base))
                        .save(output);
            }

            private void makePressurePlate(ItemLike plate, ItemLike base) {
                pressurePlateBuilder(RecipeCategory.REDSTONE, plate, Ingredient.of(base))
                        .unlockedBy(getHasName(base), has(base))
                        .save(output);
            }

            private void makeButton(ItemLike button, ItemLike base) {
                buttonBuilder(button, Ingredient.of(base))
                        .unlockedBy(getHasName(base), has(base))
                        .save(output);
            }

            private void cut(ItemLike result, ItemLike base) {
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base);
            }

            private void cut(ItemLike result, ItemLike base, int count) {
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, count);
            }

            @Override
            public void buildRecipes() {
                // Cracked Blocks
                oreBlasting(List.of(Items.STONE), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.STONE_CRACKED, 0.1f, 100, "cracked_blocks");
                oreSmelting(List.of(Items.SMOOTH_STONE), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.SMOOTH_STONE_CRACKED, 0.1f, 200, "cracked_blocks");
                oreSmelting(List.of(Items.MOSSY_STONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.MOSSY_STONE_BRICKS_CRACKED, 0.1f, 200, "cracked_blocks");

                // Stones
                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_CHISELED, Ingredient.of(Items.STONE_SLAB))
                        .unlockedBy(getHasName(Items.STONE_SLAB), has(Items.STONE_SLAB))
                        .save(output);
                makeWall(ModBlocks.STONE_WALL, Items.STONE);
                cut(ModBlocks.STONE_CHISELED, Items.STONE);
                cut(ModBlocks.STONE_WALL, Items.STONE);

                // Smooth Stones
                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STONE_CHISELED, Ingredient.of(Items.SMOOTH_STONE_SLAB))
                        .unlockedBy(getHasName(Items.SMOOTH_STONE_SLAB), has(Items.SMOOTH_STONE_SLAB))
                        .save(output);
                makeStairs(ModBlocks.SMOOTH_STONE_STAIRS, Items.SMOOTH_STONE);
                makeWall(ModBlocks.SMOOTH_STONE_WALL, Items.SMOOTH_STONE);
                makePressurePlate(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE, Items.SMOOTH_STONE);
                makeButton(ModBlocks.SMOOTH_STONE_BUTTON, Items.SMOOTH_STONE);
                cut(ModBlocks.SMOOTH_STONE_CHISELED, Items.SMOOTH_STONE);
                cut(ModBlocks.SMOOTH_STONE_STAIRS, Items.SMOOTH_STONE);
                cut(ModBlocks.SMOOTH_STONE_WALL, Items.SMOOTH_STONE);

                // Stone Bricks
                makePressurePlate(ModBlocks.STONE_BRICK_PRESSURE_PLATE, Items.STONE_BRICKS);
                makeButton(ModBlocks.STONE_BRICK_BUTTON, Items.STONE_BRICKS);

                // Mossy Stone Bricks
                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_STONE_BRICKS_CHISELED, Ingredient.of(Items.MOSSY_STONE_BRICK_SLAB))
                        .unlockedBy(getHasName(Items.MOSSY_STONE_BRICK_SLAB), has(Items.MOSSY_STONE_BRICK_SLAB))
                        .save(output);
                makePressurePlate(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE, Items.MOSSY_STONE_BRICKS);
                makeButton(ModBlocks.MOSSY_STONE_BRICK_BUTTON, Items.MOSSY_STONE_BRICKS);
                cut(ModBlocks.MOSSY_STONE_BRICKS_CHISELED, Items.MOSSY_STONE_BRICKS);

                // Granites
                makePressurePlate(ModBlocks.GRANITE_PRESSURE_PLATE, Items.GRANITE);
                makeButton(ModBlocks.GRANITE_BUTTON, Items.GRANITE);
                makeWall(ModBlocks.POLISHED_GRANITE_WALL, Items.POLISHED_GRANITE);
                makePressurePlate(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE, Items.POLISHED_GRANITE);
                makeButton(ModBlocks.POLISHED_GRANITE_BUTTON, Items.POLISHED_GRANITE);
                cut(ModBlocks.POLISHED_GRANITE_WALL, Items.GRANITE);
                cut(ModBlocks.POLISHED_GRANITE_WALL, Items.POLISHED_GRANITE);

                // Diorites
                makePressurePlate(ModBlocks.DIORITE_PRESSURE_PLATE, Items.DIORITE);
                makeButton(ModBlocks.DIORITE_BUTTON, Items.DIORITE);
                makeWall(ModBlocks.POLISHED_DIORITE_WALL, Items.POLISHED_DIORITE);
                makePressurePlate(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE, Items.POLISHED_DIORITE);
                makeButton(ModBlocks.POLISHED_DIORITE_BUTTON, Items.POLISHED_DIORITE);
                cut(ModBlocks.POLISHED_DIORITE_WALL, Items.DIORITE);
                cut(ModBlocks.POLISHED_DIORITE_WALL, Items.POLISHED_DIORITE);

                // Andesites
                makePressurePlate(ModBlocks.ANDESITE_PRESSURE_PLATE, Items.ANDESITE);
                makeButton(ModBlocks.ANDESITE_BUTTON, Items.GRANITE);
                makeWall(ModBlocks.POLISHED_ANDESITE_WALL, Items.POLISHED_ANDESITE);
                makePressurePlate(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE, Items.POLISHED_ANDESITE);
                makeButton(ModBlocks.POLISHED_ANDESITE_BUTTON, Items.POLISHED_ANDESITE);
                cut(ModBlocks.POLISHED_ANDESITE_WALL, Items.ANDESITE);
                cut(ModBlocks.POLISHED_ANDESITE_WALL, Items.POLISHED_ANDESITE);

                // Calcites
                /*
                makeStairs(ModBlocks.CALCITE_STAIRS, Items.CALCITE);
                makeSlab(ModBlocks.CALCITE_SLAB, Items.CALCITE);
                makeWall(ModBlocks.CALCITE_WALL, Items.CALCITE);
                 */
                makePressurePlate(ModBlocks.CALCITE_PRESSURE_PLATE, Items.CALCITE);
                makeButton(ModBlocks.CALCITE_BUTTON, Items.CALCITE);
                /*
                pillarBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_PILLAR, Ingredient.of(Items.CALCITE))
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);
                cut(ModBlocks.CALCITE_STAIRS, Items.CALCITE);
                cut(ModBlocks.CALCITE_SLAB, Items.CALCITE, 2);
                cut(ModBlocks.CALCITE_WALL, Items.CALCITE);
                cut(ModBlocks.CALCITE_PILLAR, Items.CALCITE);
                polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE, Ingredient.of(Items.CALCITE))
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);
                makeStairs(ModBlocks.POLISHED_CALCITE_STAIRS, ModBlocks.POLISHED_CALCITE);
                makeSlab(ModBlocks.POLISHED_CALCITE_SLAB, ModBlocks.POLISHED_CALCITE);
                makeWall(ModBlocks.POLISHED_CALCITE_WALL, ModBlocks.POLISHED_CALCITE);
                */
                makePressurePlate(ModBlocks.POLISHED_CALCITE_PRESSURE_PLATE, Items.POLISHED_CALCITE);
                makeButton(ModBlocks.POLISHED_CALCITE_BUTTON, Items.POLISHED_CALCITE);
                /*
                cut(ModBlocks.POLISHED_CALCITE, Items.CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_STAIRS, Items.CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_SLAB, Items.CALCITE, 2);
                cut(ModBlocks.POLISHED_CALCITE_WALL, Items.CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_STAIRS, ModBlocks.POLISHED_CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_SLAB, ModBlocks.POLISHED_CALCITE, 2);
                cut(ModBlocks.POLISHED_CALCITE_WALL, ModBlocks.POLISHED_CALCITE);
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICKS, Ingredient.of(ModBlocks.POLISHED_CALCITE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_CALCITE), has(ModBlocks.POLISHED_CALCITE))
                        .save(output);
                makeStairs(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS, ModBlocks.POLISHED_CALCITE_BRICKS);
                makeSlab(ModBlocks.POLISHED_CALCITE_BRICK_SLAB, ModBlocks.POLISHED_CALCITE_BRICKS);
                makeWall(ModBlocks.POLISHED_CALCITE_BRICK_WALL, ModBlocks.POLISHED_CALCITE_BRICKS);
                */
                makePressurePlate(ModBlocks.POLISHED_CALCITE_BRICK_PRESSURE_PLATE, Items.POLISHED_CALCITE_BRICKS);
                makeButton(ModBlocks.POLISHED_CALCITE_BRICK_BUTTON, Items.POLISHED_CALCITE_BRICKS);
                /*
                cut(ModBlocks.POLISHED_CALCITE_BRICKS, Items.CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS, Items.CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_SLAB, Items.CALCITE, 2);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_WALL, Items.CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_BRICKS, ModBlocks.POLISHED_CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS, ModBlocks.POLISHED_CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_SLAB, ModBlocks.POLISHED_CALCITE, 2);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_WALL, ModBlocks.POLISHED_CALCITE);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS, ModBlocks.POLISHED_CALCITE_BRICKS);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_SLAB, ModBlocks.POLISHED_CALCITE_BRICKS, 2);
                cut(ModBlocks.POLISHED_CALCITE_BRICK_WALL, ModBlocks.POLISHED_CALCITE_BRICKS);
                */

                // Snows
                /*
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SNOW_BRICKS, Ingredient.of(Items.SNOW_BLOCK))
                        .unlockedBy(getHasName(Items.SNOW_BLOCK), has(Items.SNOW_BLOCK))
                        .save(output);
                makeStairs(ModBlocks.SNOW_BRICK_STAIRS, ModBlocks.SNOW_BRICKS);
                makeSlab(ModBlocks.SNOW_BRICK_SLAB, ModBlocks.SNOW_BRICKS);
                makeWall(ModBlocks.SNOW_BRICK_WALL, ModBlocks.SNOW_BRICKS);
                */
                makePressurePlate(ModBlocks.SNOW_BRICK_PRESSURE_PLATE, Items.SNOW_BRICKS);
                makeButton(ModBlocks.SNOW_BRICK_BUTTON, Items.SNOW_BRICKS);

                // Ices
                /*
                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICKS, Ingredient.of(Items.PACKED_ICE))
                        .unlockedBy(getHasName(Items.PACKED_ICE), has(Items.PACKED_ICE))
                        .save(output);
                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_CHISELED, Ingredient.of(ModBlocks.PACKED_ICE_BRICK_SLAB))
                        .unlockedBy(getHasName(ModBlocks.PACKED_ICE_BRICK_SLAB), has(ModBlocks.PACKED_ICE_BRICK_SLAB))
                        .save(output);
                makeStairs(ModBlocks.PACKED_ICE_BRICK_STAIRS, ModBlocks.PACKED_ICE_BRICKS);
                makeSlab(ModBlocks.PACKED_ICE_BRICK_SLAB, ModBlocks.PACKED_ICE_BRICKS);
                makeWall(ModBlocks.PACKED_ICE_BRICK_WALL, ModBlocks.PACKED_ICE_BRICKS);
                */
                makePressurePlate(ModBlocks.PACKED_ICE_BRICK_PRESSURE_PLATE, Items.PACKED_ICE_BRICKS);
                makeButton(ModBlocks.PACKED_ICE_BRICK_BUTTON, Items.PACKED_ICE_BRICKS);

                // Deepslates
                makeStairs(ModBlocks.DEEPSLATE_STAIRS, Items.DEEPSLATE);
                makeSlab(ModBlocks.DEEPSLATE_SLAB, Items.DEEPSLATE);
                makeWall(ModBlocks.DEEPSLATE_WALL, Items.DEEPSLATE);
                makePressurePlate(ModBlocks.DEEPSLATE_PRESSURE_PLATE, Items.DEEPSLATE);
                makeButton(ModBlocks.DEEPSLATE_BUTTON, Items.DEEPSLATE);
                cut(ModBlocks.DEEPSLATE_STAIRS, Items.DEEPSLATE);
                cut(ModBlocks.DEEPSLATE_SLAB, Items.DEEPSLATE, 2);
                cut(ModBlocks.DEEPSLATE_WALL, Items.DEEPSLATE);

                // Sandstones
                makeWall(ModBlocks.SMOOTH_SANDSTONE_WALL, Items.SMOOTH_SANDSTONE);
                makePressurePlate(ModBlocks.SMOOTH_SANDSTONE_PRESSURE_PLATE, Items.SMOOTH_SANDSTONE);
                makeButton(ModBlocks.SMOOTH_SANDSTONE_BUTTON, Items.SMOOTH_SANDSTONE);
                cut(ModBlocks.SMOOTH_SANDSTONE_WALL, Items.SMOOTH_SANDSTONE);

                // Red Sandstones
                makeWall(ModBlocks.SMOOTH_RED_SANDSTONE_WALL, Items.SMOOTH_RED_SANDSTONE);
                makePressurePlate(ModBlocks.SMOOTH_RED_SANDSTONE_PRESSURE_PLATE, Items.SMOOTH_RED_SANDSTONE);
                makeButton(ModBlocks.SMOOTH_RED_SANDSTONE_BUTTON, Items.SMOOTH_RED_SANDSTONE);
                cut(ModBlocks.SMOOTH_RED_SANDSTONE_WALL, Items.SMOOTH_RED_SANDSTONE);

                // Prismarines
                makeWall(ModBlocks.PRISMARINE_BRICK_WALL, Items.PRISMARINE_BRICKS);
                makePressurePlate(ModBlocks.PRISMARINE_BRICK_PRESSURE_PLATE, Items.PRISMARINE_BRICKS);
                makeButton(ModBlocks.PRISMARINE_BRICK_BUTTON, Items.PRISMARINE_BRICKS);
                cut(ModBlocks.PRISMARINE_BRICK_WALL, Items.PRISMARINE_BRICKS);

                makeWall(ModBlocks.DARK_PRISMARINE_WALL, Items.DARK_PRISMARINE);
                makePressurePlate(ModBlocks.DARK_PRISMARINE_PRESSURE_PLATE, Items.DARK_PRISMARINE);
                makeButton(ModBlocks.DARK_PRISMARINE_BUTTON, Items.DARK_PRISMARINE);
                cut(ModBlocks.DARK_PRISMARINE_WALL, Items.DARK_PRISMARINE);

                // Netherracks
                makeStairs(ModBlocks.NETHERRACK_STAIRS, Items.NETHERRACK);
                makeSlab(ModBlocks.NETHERRACK_SLAB, Items.NETHERRACK);
                makeWall(ModBlocks.NETHERRACK_WALL, Items.NETHERRACK);
                makePressurePlate(ModBlocks.NETHERRACK_PRESSURE_PLATE, Items.NETHERRACK);
                makeButton(ModBlocks.NETHERRACK_BUTTON, Items.NETHERRACK);
                cut(ModBlocks.NETHERRACK_STAIRS, Items.NETHERRACK);
                cut(ModBlocks.NETHERRACK_SLAB, Items.NETHERRACK, 2);
                cut(ModBlocks.NETHERRACK_WALL, Items.NETHERRACK);

                // Purpurs
                makeWall(ModBlocks.PURPUR_WALL, Items.PURPUR_BLOCK);
                makePressurePlate(ModBlocks.PURPUR_PRESSURE_PLATE, Items.PURPUR_BLOCK);
                makeButton(ModBlocks.PURPUR_BUTTON, Items.PURPUR_BLOCK);
                cut(ModBlocks.PURPUR_WALL, Items.PURPUR_BLOCK);

                // Quartz
                makeWall(ModBlocks.SMOOTH_QUARTZ_WALL, Items.SMOOTH_QUARTZ);
                makePressurePlate(ModBlocks.SMOOTH_QUARTZ_PRESSURE_PLATE, Items.SMOOTH_QUARTZ);
                makeButton(ModBlocks.SMOOTH_QUARTZ_BUTTON, Items.SMOOTH_QUARTZ);
                cut(ModBlocks.SMOOTH_QUARTZ_WALL, Items.SMOOTH_QUARTZ);

                makeStairs(ModBlocks.QUARTZ_BRICK_STAIRS, Items.QUARTZ_BRICKS);
                makeSlab(ModBlocks.QUARTZ_BRICK_SLAB, Items.QUARTZ_BRICKS);
                makeWall(ModBlocks.QUARTZ_BRICK_WALL, Items.QUARTZ_BRICKS);
                makePressurePlate(ModBlocks.QUARTZ_BRICK_PRESSURE_PLATE, Items.QUARTZ_BRICKS);
                makeButton(ModBlocks.QUARTZ_BRICK_BUTTON, Items.QUARTZ_BRICKS);
                cut(ModBlocks.QUARTZ_BRICK_STAIRS, Items.QUARTZ_BRICKS);
                cut(ModBlocks.QUARTZ_BRICK_SLAB, Items.QUARTZ_BRICKS, 2);
                cut(ModBlocks.QUARTZ_BRICK_WALL, Items.QUARTZ_BRICKS);
            }
        };
    }
}
