package ryano.missingblockvariants.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;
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
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Smooth Stones
    public static final Block SMOOTH_STONE_CRACKED = registerBlock("smooth_stone_cracked",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_STONE_CHISELED = registerBlock("smooth_stone_chiseled",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_STONE_STAIRS = registerBlock("smooth_stone_stairs",
            properties -> new StairBlock(Blocks.SMOOTH_STONE.defaultBlockState(), properties));

    public static final Block SMOOTH_STONE_WALL = registerBlock("smooth_stone_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SMOOTH_STONE_PRESSURE_PLATE = registerBlock("smooth_stone_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.STONE, properties
                    .noCollision()
                    .forceSolidOn()
                    .strength(0.5f)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block SMOOTH_STONE_BUTTON = registerBlock("smooth_stone_button",
            properties -> new ButtonBlock(BlockSetType.STONE, 15, properties
                    .noCollision()
                    .strength(0.5f)
                    .pushReaction(PushReaction.POPPED)));

    // Stone Bricks
    public static final Block STONE_BRICK_PRESSURE_PLATE = registerBlock("stone_brick_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.STONE, properties
                    .noCollision()
                    .forceSolidOn()
                    .strength(0.5f)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block STONE_BRICK_BUTTON = registerBlock("stone_brick_button",
            properties -> new ButtonBlock(BlockSetType.STONE, 25, properties
                    .noCollision()
                    .strength(0.5f)
                    .pushReaction(PushReaction.POPPED)));

    // Mossy Stone Bricks
    public static final Block MOSSY_STONE_BRICKS_CRACKED = registerBlock("mossy_stone_bricks_cracked",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block MOSSY_STONE_BRICKS_CHISELED = registerBlock("mossy_stone_bricks_chiseled",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block MOSSY_STONE_BRICK_PRESSURE_PLATE = registerBlock("mossy_stone_brick_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.STONE, properties
                    .noCollision()
                    .forceSolidOn()
                    .strength(0.5f)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block MOSSY_STONE_BRICK_BUTTON = registerBlock("mossy_stone_brick_button",
            properties -> new ButtonBlock(BlockSetType.STONE, 25, properties
                    .noCollision()
                    .strength(0.5f)
                    .pushReaction(PushReaction.POPPED)));

    // Granites
    public static final Block POLISHED_GRANITE_WALL = registerBlock("polished_granite_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Diorites
    public static final Block POLISHED_DIORITE_WALL = registerBlock("polished_diorite_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Andesites
    public static final Block POLISHED_ANDESITE_WALL = registerBlock("polished_andesite_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Calcites
    public static final Block CALCITE_WALL = registerBlock("calcite_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CALCITE)));

    public static final Block CALCITE_PILLAR = registerBlock("calcite_pillar",
            properties -> new RotatedPillarBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CALCITE)));

    public static final Block POLISHED_CALCITE = registerBlock("polished_calcite",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CALCITE)));

    public static final Block POLISHED_CALCITE_WALL = registerBlock("polished_calcite_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CALCITE)));

    public static final Block POLISHED_CALCITE_BRICKS = registerBlock("polished_calcite_bricks",
            properties -> new Block(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CALCITE)));

    public static final Block POLISHED_CALCITE_BRICK_WALL = registerBlock("polished_calcite_brick_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Deepslates
    public static final Block DEEPSLATE_WALL = registerBlock("deepslate_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    // Sandstones
    public static final Block SMOOTH_SANDSTONE_WALL = registerBlock("smooth_sandstone_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Red Sandstones
    public static final Block SMOOTH_RED_SANDSTONE_WALL = registerBlock("smooth_red_sandstone_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Prismarines
    public static final Block PRISMARINE_BRICK_WALL = registerBlock("prismarine_brick_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block DARK_PRISMARINE_WALL = registerBlock("dark_prismarine_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Basalts
    public static final Block BASALT_WALL = registerBlock("basalt_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.BASALT)));

    public static final Block SMOOTH_BASALT_WALL = registerBlock("smooth_basalt_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.BASALT)));

    // Netherracks
    public static final Block NETHERRACK_WALL = registerBlock("netherrack_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHERRACK)));

    // Purpurs
    public static final Block PURPUR_WALL = registerBlock("purpur_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    // Quartz
    public static final Block SMOOTH_QUARTZ_WALL = registerBlock("smooth_quartz_wall",
            properties -> new WallBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block QUARTZ_BRICK_WALL = registerBlock("quartz_brick_wall",
            properties -> new WallBlock(properties.strength(1.5f)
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
