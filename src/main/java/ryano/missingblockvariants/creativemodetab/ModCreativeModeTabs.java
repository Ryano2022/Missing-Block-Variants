package ryano.missingblockvariants.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import ryano.missingblockvariants.MissingBlockVariants;
import ryano.missingblockvariants.block.ModBlocks;

public class ModCreativeModeTabs {
    public static final CreativeModeTab MISSING_VARIANTS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(MissingBlockVariants.MOD_ID, "variant_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.STONE_CHISELED))
                    .title(Component.translatable("creativemodetab.missingblockvariants.variant_items"))
                    .displayItems((parameters, output) -> {
                        // Stones
                        output.accept(ModBlocks.STONE_CRACKED);
                        output.accept(ModBlocks.STONE_CHISELED);
                        output.accept(ModBlocks.STONE_WALL);

                        // Smooth Stones
                        output.accept(ModBlocks.SMOOTH_STONE_CRACKED);
                        output.accept(ModBlocks.SMOOTH_STONE_CHISELED);
                        output.accept(ModBlocks.SMOOTH_STONE_STAIRS);
                        output.accept(ModBlocks.SMOOTH_STONE_WALL);
                        output.accept(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE);
                        output.accept(ModBlocks.SMOOTH_STONE_BUTTON);

                        // Stone Bricks
                        output.accept(ModBlocks.STONE_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.STONE_BRICK_BUTTON);

                        // Mossy Stone Bricks
                        output.accept(ModBlocks.MOSSY_STONE_BRICKS_CRACKED);
                        output.accept(ModBlocks.MOSSY_STONE_BRICKS_CHISELED);
                        output.accept(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.MOSSY_STONE_BRICK_BUTTON);

                        // Granites
                        output.accept(ModBlocks.GRANITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.GRANITE_BUTTON);
                        output.accept(ModBlocks.POLISHED_GRANITE_WALL);
                        output.accept(ModBlocks.POLISHED_GRANITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.POLISHED_GRANITE_BUTTON);

                        // Diorites
                        output.accept(ModBlocks.DIORITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.DIORITE_BUTTON);
                        output.accept(ModBlocks.POLISHED_DIORITE_WALL);
                        output.accept(ModBlocks.POLISHED_DIORITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.POLISHED_DIORITE_BUTTON);

                        // Andesites
                        output.accept(ModBlocks.ANDESITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.ANDESITE_BUTTON);
                        output.accept(ModBlocks.POLISHED_ANDESITE_WALL);
                        output.accept(ModBlocks.POLISHED_ANDESITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.POLISHED_ANDESITE_BUTTON);

                        // Calcites
                        output.accept(ModBlocks.CALCITE_STAIRS);
                        output.accept(ModBlocks.CALCITE_SLAB);
                        output.accept(ModBlocks.CALCITE_WALL);
                        output.accept(ModBlocks.CALCITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.CALCITE_BUTTON);
                        output.accept(ModBlocks.CALCITE_PILLAR);

                        output.accept(ModBlocks.POLISHED_CALCITE);
                        output.accept(ModBlocks.POLISHED_CALCITE_STAIRS);
                        output.accept(ModBlocks.POLISHED_CALCITE_SLAB);
                        output.accept(ModBlocks.POLISHED_CALCITE_WALL);
                        output.accept(ModBlocks.POLISHED_CALCITE_PRESSURE_PLATE);
                        output.accept(ModBlocks.POLISHED_CALCITE_BUTTON);

                        output.accept(ModBlocks.POLISHED_CALCITE_BRICKS);
                        output.accept(ModBlocks.POLISHED_CALCITE_BRICK_STAIRS);
                        output.accept(ModBlocks.POLISHED_CALCITE_BRICK_SLAB);
                        output.accept(ModBlocks.POLISHED_CALCITE_BRICK_WALL);
                        output.accept(ModBlocks.POLISHED_CALCITE_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.POLISHED_CALCITE_BRICK_BUTTON);

                        // Snows
                        output.accept(ModBlocks.SNOW_BRICKS);
                        output.accept(ModBlocks.SNOW_BRICK_STAIRS);
                        output.accept(ModBlocks.SNOW_BRICK_SLAB);
                        output.accept(ModBlocks.SNOW_BRICK_WALL);
                        output.accept(ModBlocks.SNOW_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.SNOW_BRICK_BUTTON);

                        // Ices
                        output.accept(ModBlocks.PACKED_ICE_CHISELED);
                        output.accept(ModBlocks.PACKED_ICE_BRICKS);
                        output.accept(ModBlocks.PACKED_ICE_BRICK_STAIRS);
                        output.accept(ModBlocks.PACKED_ICE_BRICK_SLAB);
                        output.accept(ModBlocks.PACKED_ICE_BRICK_WALL);
                        output.accept(ModBlocks.PACKED_ICE_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.PACKED_ICE_BRICK_BUTTON);

                        // Deepslates
                        output.accept(ModBlocks.DEEPSLATE_STAIRS);
                        output.accept(ModBlocks.DEEPSLATE_SLAB);
                        output.accept(ModBlocks.DEEPSLATE_WALL);
                        output.accept(ModBlocks.DEEPSLATE_PRESSURE_PLATE);
                        output.accept(ModBlocks.DEEPSLATE_BUTTON);

                        // Sandstones
                        output.accept(ModBlocks.SMOOTH_SANDSTONE_WALL);
                        output.accept(ModBlocks.SMOOTH_SANDSTONE_PRESSURE_PLATE);
                        output.accept(ModBlocks.SMOOTH_SANDSTONE_BUTTON);

                        // Red Sandstones
                        output.accept(ModBlocks.SMOOTH_RED_SANDSTONE_WALL);
                        output.accept(ModBlocks.SMOOTH_RED_SANDSTONE_PRESSURE_PLATE);
                        output.accept(ModBlocks.SMOOTH_RED_SANDSTONE_BUTTON);

                        // Prismarines
                        output.accept(ModBlocks.PRISMARINE_BRICK_WALL);
                        output.accept(ModBlocks.PRISMARINE_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.PRISMARINE_BRICK_BUTTON);

                        output.accept(ModBlocks.DARK_PRISMARINE_WALL);
                        output.accept(ModBlocks.DARK_PRISMARINE_PRESSURE_PLATE);
                        output.accept(ModBlocks.DARK_PRISMARINE_BUTTON);

                        // Netherracks
                        output.accept(ModBlocks.NETHERRACK_STAIRS);
                        output.accept(ModBlocks.NETHERRACK_SLAB);
                        output.accept(ModBlocks.NETHERRACK_WALL);
                        output.accept(ModBlocks.NETHERRACK_PRESSURE_PLATE);
                        output.accept(ModBlocks.NETHERRACK_BUTTON);

                        // Purpurs
                        output.accept(ModBlocks.PURPUR_WALL);
                        output.accept(ModBlocks.PURPUR_PRESSURE_PLATE);
                        output.accept(ModBlocks.PURPUR_BUTTON);

                        // Quartz
                        output.accept(ModBlocks.SMOOTH_QUARTZ_WALL);
                        output.accept(ModBlocks.SMOOTH_QUARTZ_PRESSURE_PLATE);
                        output.accept(ModBlocks.SMOOTH_QUARTZ_BUTTON);

                        output.accept(ModBlocks.QUARTZ_BRICK_STAIRS);
                        output.accept(ModBlocks.QUARTZ_BRICK_SLAB);
                        output.accept(ModBlocks.QUARTZ_BRICK_WALL);
                        output.accept(ModBlocks.QUARTZ_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.QUARTZ_BRICK_BUTTON);
                    }).build());

    public static void registerModCreativeModeTabs() {
        MissingBlockVariants.LOGGER.info("Registering creative mode tabs for " + MissingBlockVariants.MOD_ID);
    }
}
