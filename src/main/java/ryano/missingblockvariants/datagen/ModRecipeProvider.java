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
            @Override
            public void buildRecipes() {
                List<ItemLike> STONECUTTER_STONE = List.of(ModBlocks.STONE_CRACKED, ModBlocks.STONE_CHISELED, ModBlocks.STONE_WALL);
                List<ItemLike> STONECUTTER_SMOOTH_STONE = List.of(ModBlocks.SMOOTH_STONE_CRACKED, ModBlocks.SMOOTH_STONE_CHISELED, ModBlocks.SMOOTH_STONE_STAIRS, ModBlocks.SMOOTH_STONE_WALL);
                List<ItemLike> STONECUTTER_MOSSY_STONE_BRICKS = List.of(ModBlocks.MOSSY_STONE_BRICKS_CRACKED, ModBlocks.MOSSY_STONE_BRICKS_CHISELED);

                oreBlasting(List.of(Items.STONE), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.STONE_CRACKED, 0.1f, 100, "cracked_blocks");
                oreSmelting(List.of(Items.SMOOTH_STONE), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.SMOOTH_STONE_CRACKED, 0.1f, 200, "cracked_blocks");
                oreSmelting(List.of(Items.MOSSY_STONE_BRICKS), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.MOSSY_STONE_BRICKS_CRACKED, 0.1f, 200, "cracked_blocks");

                polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE, Ingredient.of(Items.CALCITE))
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);

                bricksBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICKS, Ingredient.of(ModBlocks.POLISHED_CALCITE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_CALCITE), has(ModBlocks.POLISHED_CALCITE))
                        .save(output);

                pillarBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_PILLAR, Ingredient.of(Items.CALCITE))
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);

                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_CHISELED, Ingredient.of(Items.STONE_SLAB))
                        .unlockedBy(getHasName(Items.STONE_SLAB), has(Items.STONE_SLAB))
                        .save(output);

                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STONE_CHISELED, Ingredient.of(Items.SMOOTH_STONE_SLAB))
                        .unlockedBy(getHasName(Items.SMOOTH_STONE_SLAB), has(Items.SMOOTH_STONE_SLAB))
                        .save(output);

                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MOSSY_STONE_BRICKS_CHISELED, Ingredient.of(Items.MOSSY_STONE_BRICK_SLAB))
                        .unlockedBy(getHasName(Items.MOSSY_STONE_BRICK_SLAB), has(Items.MOSSY_STONE_BRICK_SLAB))
                        .save(output);

                stairBuilder(ModBlocks.SMOOTH_STONE_STAIRS, Ingredient.of(Items.SMOOTH_STONE))
                        .unlockedBy(getHasName(Items.SMOOTH_STONE), has(Items.SMOOTH_STONE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_WALL, Ingredient.of(Items.STONE))
                        .unlockedBy(getHasName(Items.STONE), has(Items.STONE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STONE_WALL, Ingredient.of(Items.SMOOTH_STONE))
                        .unlockedBy(getHasName(Items.SMOOTH_STONE), has(Items.SMOOTH_STONE))
                        .save(output);

                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.SMOOTH_STONE_PRESSURE_PLATE, Ingredient.of(Items.SMOOTH_STONE))
                        .unlockedBy(getHasName(Items.SMOOTH_STONE), has(Items.SMOOTH_STONE))
                        .save(output);

                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.STONE_BRICK_PRESSURE_PLATE, Ingredient.of(Items.STONE_BRICKS))
                        .unlockedBy(getHasName(Items.STONE_BRICKS), has(Items.STONE_BRICKS))
                        .save(output);

                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE, Ingredient.of(Items.MOSSY_STONE_BRICKS))
                        .unlockedBy(getHasName(Items.MOSSY_STONE_BRICKS), has(Items.MOSSY_STONE_BRICKS))
                        .save(output);

                buttonBuilder(ModBlocks.SMOOTH_STONE_BUTTON, Ingredient.of(Items.SMOOTH_STONE))
                        .unlockedBy(getHasName(Items.SMOOTH_STONE), has(Items.SMOOTH_STONE))
                        .save(output);

                buttonBuilder(ModBlocks.STONE_BRICK_BUTTON, Ingredient.of(Items.STONE_BRICKS))
                        .unlockedBy(getHasName(Items.STONE_BRICKS), has(Items.STONE_BRICKS))
                        .save(output);

                buttonBuilder(ModBlocks.MOSSY_STONE_BRICK_BUTTON, Ingredient.of(Items.MOSSY_STONE_BRICKS))
                        .unlockedBy(getHasName(Items.MOSSY_STONE_BRICKS), has(Items.MOSSY_STONE_BRICKS))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRANITE_WALL, Ingredient.of(Items.POLISHED_GRANITE))
                        .unlockedBy(getHasName(Items.POLISHED_GRANITE), has(Items.POLISHED_GRANITE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DIORITE_WALL, Ingredient.of(Items.POLISHED_DIORITE))
                        .unlockedBy(getHasName(Items.POLISHED_DIORITE), has(Items.POLISHED_DIORITE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ANDESITE_WALL, Ingredient.of(Items.POLISHED_ANDESITE))
                        .unlockedBy(getHasName(Items.POLISHED_ANDESITE), has(Items.POLISHED_ANDESITE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_WALL, Ingredient.of(Items.CALCITE))
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_WALL, Ingredient.of(ModBlocks.POLISHED_CALCITE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_CALCITE), has(ModBlocks.POLISHED_CALCITE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICK_WALL, Ingredient.of(ModBlocks.POLISHED_CALCITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_CALCITE_BRICKS), has(ModBlocks.POLISHED_CALCITE_BRICKS))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DEEPSLATE_WALL, Ingredient.of(Items.DEEPSLATE))
                        .unlockedBy(getHasName(Items.DEEPSLATE), has(Items.DEEPSLATE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_SANDSTONE_WALL, Ingredient.of(Items.SMOOTH_SANDSTONE))
                        .unlockedBy(getHasName(Items.SMOOTH_SANDSTONE), has(Items.SMOOTH_SANDSTONE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_RED_SANDSTONE_WALL, Ingredient.of(Items.SMOOTH_RED_SANDSTONE))
                        .unlockedBy(getHasName(Items.SMOOTH_RED_SANDSTONE), has(Items.SMOOTH_RED_SANDSTONE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRISMARINE_BRICK_WALL, Ingredient.of(Items.PRISMARINE_BRICKS))
                        .unlockedBy(getHasName(Items.PRISMARINE_BRICKS), has(Items.PRISMARINE_BRICKS))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_PRISMARINE_WALL, Ingredient.of(Items.DARK_PRISMARINE))
                        .unlockedBy(getHasName(Items.DARK_PRISMARINE), has(Items.DARK_PRISMARINE))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BASALT_WALL, Ingredient.of(Items.BASALT))
                        .unlockedBy(getHasName(Items.BASALT), has(Items.BASALT))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_BASALT_WALL, Ingredient.of(Items.SMOOTH_BASALT))
                        .unlockedBy(getHasName(Items.SMOOTH_BASALT), has(Items.SMOOTH_BASALT))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHERRACK_WALL, Ingredient.of(Items.NETHERRACK))
                        .unlockedBy(getHasName(Items.NETHERRACK), has(Items.NETHERRACK))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPUR_WALL, Ingredient.of(Items.PURPUR_BLOCK))
                        .unlockedBy(getHasName(Items.PURPUR_BLOCK), has(Items.PURPUR_BLOCK))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_QUARTZ_WALL, Ingredient.of(Items.SMOOTH_QUARTZ))
                        .unlockedBy(getHasName(Items.SMOOTH_QUARTZ), has(Items.SMOOTH_QUARTZ))
                        .save(output);

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.QUARTZ_BRICK_WALL, Ingredient.of(Items.QUARTZ_BRICKS))
                        .unlockedBy(getHasName(Items.QUARTZ_BRICKS), has(Items.QUARTZ_BRICKS))
                        .save(output);
            }
        };
    }
}
