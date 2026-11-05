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
                        output.accept(ModBlocks.STONE_CRACKED);
                        output.accept(ModBlocks.STONE_CHISELED);
                        output.accept(ModBlocks.STONE_WALL);
                        output.accept(ModBlocks.SMOOTH_STONE_CRACKED);
                        output.accept(ModBlocks.SMOOTH_STONE_CHISELED);
                        output.accept(ModBlocks.SMOOTH_STONE_STAIRS);
                        output.accept(ModBlocks.SMOOTH_STONE_WALL);
                        output.accept(ModBlocks.SMOOTH_STONE_PRESSURE_PLATE);
                        output.accept(ModBlocks.SMOOTH_STONE_BUTTON);
                        output.accept(ModBlocks.STONE_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.STONE_BRICK_BUTTON);
                        output.accept(ModBlocks.MOSSY_STONE_BRICKS_CRACKED);
                        output.accept(ModBlocks.MOSSY_STONE_BRICKS_CHISELED);
                        output.accept(ModBlocks.MOSSY_STONE_BRICK_PRESSURE_PLATE);
                        output.accept(ModBlocks.MOSSY_STONE_BRICK_BUTTON);
                        output.accept(ModBlocks.POLISHED_GRANITE_WALL);
                        output.accept(ModBlocks.POLISHED_DIORITE_WALL);
                        output.accept(ModBlocks.POLISHED_ANDESITE_WALL);
                        output.accept(ModBlocks.CALCITE_WALL);
                        output.accept(ModBlocks.CALCITE_PILLAR);
                        output.accept(ModBlocks.POLISHED_CALCITE);
                        output.accept(ModBlocks.POLISHED_CALCITE_WALL);
                        output.accept(ModBlocks.POLISHED_CALCITE_BRICKS);
                        output.accept(ModBlocks.POLISHED_CALCITE_BRICK_WALL);
                        output.accept(ModBlocks.DEEPSLATE_WALL);
                        output.accept(ModBlocks.SMOOTH_SANDSTONE_WALL);
                        output.accept(ModBlocks.SMOOTH_RED_SANDSTONE_WALL);
                        output.accept(ModBlocks.PRISMARINE_BRICK_WALL);
                        output.accept(ModBlocks.DARK_PRISMARINE_WALL);
                        output.accept(ModBlocks.BASALT_WALL);
                        output.accept(ModBlocks.SMOOTH_BASALT_WALL);
                        output.accept(ModBlocks.NETHERRACK_WALL);
                        output.accept(ModBlocks.PURPUR_WALL);
                        output.accept(ModBlocks.SMOOTH_QUARTZ_WALL);
                        output.accept(ModBlocks.QUARTZ_BRICK_WALL);
                    }).build());

    public static void registerModCreativeModeTabs() {
        MissingBlockVariants.LOGGER.info("Registering creative mode tabs for " + MissingBlockVariants.MOD_ID);
    }
}
