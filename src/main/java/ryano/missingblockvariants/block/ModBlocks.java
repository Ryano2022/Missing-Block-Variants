package ryano.missingblockvariants.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import ryano.missingblockvariants.MissingBlockVariants;

import java.util.function.Function;

public class ModBlocks {
    // Stones
    public static final Block STONE_CRACKED = registerBlock("stone_cracked",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block STONE_CHISELED = registerBlock("stone_chiseled",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block STONE_WALL = registerBlock("stone_wall",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Smooth Stones
    public static final Block SMOOTH_STONE_CRACKED = registerBlock("smooth_stone_cracked",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_STONE_CHISELED = registerBlock("smooth_stone_chiseled",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_STONE_STAIRS = registerBlock("smooth_stone_stairs",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_STONE_WALL = registerBlock("smooth_stone_wall",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_STONE_PRESSURE_PLATE = registerBlock("smooth_stone_pressure_plate",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_STONE_BUTTON = registerBlock("smooth_stone_button",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Stone Bricks
    public static final Block STONE_BRICK_PRESSURE_PLATE = registerBlock("stone_brick_pressure_plate",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block STONE_BRICK_BUTTON = registerBlock("stone_brick_button",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Mossy Stone Bricks
    public static final Block MOSSY_STONE_BRICKS_CRACKED = registerBlock("mossy_stone_bricks_cracked",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block MOSSY_STONE_BRICKS_CHISELED = registerBlock("mossy_stone_bricks_chiseled",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block MOSSY_STONE_BRICK_PRESSURE_PLATE = registerBlock("mossy_stone_brick_pressure_plate",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block MOSSY_STONE_BRICK_BUTTON = registerBlock("mossy_stone_brick_button",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MissingBlockVariants.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MissingBlockVariants.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MissingBlockVariants.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MissingBlockVariants.MOD_ID, name)))));
    }

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    public static void registerModBlocks() {
        MissingBlockVariants.LOGGER.info("Registering mod blocks for " + MissingBlockVariants.MOD_ID);
    }
}
