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
    public static final Block STONE_CRACKED = newBlock("stone_cracked", SoundType.STONE);
    public static final Block STONE_CHISELED = newBlock("stone_chiseled", SoundType.STONE);
    public static final Block STONE_WALL = newWall("stone", SoundType.STONE);

    // Smooth Stones
    public static final Block SMOOTH_STONE_CRACKED = newBlock("smooth_stone_cracked", SoundType.STONE);
    public static final Block SMOOTH_STONE_CHISELED = newBlock("smooth_stone_chiseled", SoundType.STONE);
    public static final Block SMOOTH_STONE_STAIRS = newStairs("smooth_stone", Blocks.SMOOTH_STONE, SoundType.STONE);
    public static final Block SMOOTH_STONE_WALL = newWall("smooth_stone", SoundType.STONE);
    public static final Block SMOOTH_STONE_PRESSURE_PLATE = newPressurePlate("smooth_stone");
    public static final Block SMOOTH_STONE_BUTTON = newButton("smooth_stone", SoundType.STONE);

    // Stone Bricks
    public static final Block STONE_BRICK_PRESSURE_PLATE = newPressurePlate("stone_brick");
    public static final Block STONE_BRICK_BUTTON = newButton("stone_brick", SoundType.STONE, 25);

    // Mossy Stone Bricks
    public static final Block MOSSY_STONE_BRICKS_CRACKED = newBlock("mossy_stone_bricks_cracked", SoundType.STONE);
    public static final Block MOSSY_STONE_BRICKS_CHISELED = newBlock("mossy_stone_bricks_chiseled", SoundType.STONE);
    public static final Block MOSSY_STONE_BRICK_PRESSURE_PLATE = newPressurePlate("mossy_stone_brick");
    public static final Block MOSSY_STONE_BRICK_BUTTON = newButton("mossy_stone_brick", SoundType.STONE, 25);

    // Granites
    public static final Block GRANITE_PRESSURE_PLATE = newPressurePlate("granite");
    public static final Block GRANITE_BUTTON = newButton("granite", SoundType.STONE);
    public static final Block POLISHED_GRANITE_WALL = newWall("polished_granite", SoundType.STONE);
    public static final Block POLISHED_GRANITE_PRESSURE_PLATE = newPressurePlate("polished_granite");
    public static final Block POLISHED_GRANITE_BUTTON = newButton("polished_granite", SoundType.STONE);

    // Diorites
    public static final Block DIORITE_PRESSURE_PLATE = newPressurePlate("diorite");
    public static final Block DIORITE_BUTTON = newButton("diorite", SoundType.STONE);
    public static final Block POLISHED_DIORITE_WALL = newWall("polished_diorite", SoundType.STONE);
    public static final Block POLISHED_DIORITE_PRESSURE_PLATE = newPressurePlate("polished_diorite");
    public static final Block POLISHED_DIORITE_BUTTON = newButton("polished_diorite", SoundType.STONE);

    // Andesites
    public static final Block ANDESITE_PRESSURE_PLATE = newPressurePlate("andesite");
    public static final Block ANDESITE_BUTTON = newButton("andesite", SoundType.STONE);
    public static final Block POLISHED_ANDESITE_WALL = newWall("polished_andesite", SoundType.STONE);
    public static final Block POLISHED_ANDESITE_PRESSURE_PLATE = newPressurePlate("polished_andesite");
    public static final Block POLISHED_ANDESITE_BUTTON = newButton("polished_andesite", SoundType.STONE);

    // Calcites
    public static final Block CALCITE_STAIRS = newStairs("calcite", Blocks.CALCITE, SoundType.CALCITE);
    public static final Block CALCITE_SLAB = newSlab("calcite", SoundType.CALCITE);
    public static final Block CALCITE_WALL = newWall("calcite", SoundType.CALCITE);
    public static final Block CALCITE_PRESSURE_PLATE = newPressurePlate("calcite");
    public static final Block CALCITE_BUTTON = newButton("calcite", SoundType.CALCITE);
    public static final Block CALCITE_PILLAR = registerBlock("calcite_pillar",
            properties -> new RotatedPillarBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(SoundType.CALCITE)));

    public static final Block POLISHED_CALCITE = newBlock("polished_calcite", SoundType.CALCITE);
    public static final Block POLISHED_CALCITE_STAIRS = newStairs("polished_calcite", POLISHED_CALCITE, SoundType.CALCITE);
    public static final Block POLISHED_CALCITE_SLAB = newSlab("polished_calcite", SoundType.CALCITE);
    public static final Block POLISHED_CALCITE_WALL = newWall("polished_calcite", SoundType.CALCITE);
    public static final Block POLISHED_CALCITE_PRESSURE_PLATE = newPressurePlate("polished_calcite");
    public static final Block POLISHED_CALCITE_BUTTON = newButton("polished_calcite", SoundType.CALCITE);

    public static final Block POLISHED_CALCITE_BRICKS = newBlock("polished_calcite_bricks", SoundType.CALCITE);
    public static final Block POLISHED_CALCITE_BRICK_STAIRS = newStairs("polished_calcite_brick", POLISHED_CALCITE_BRICKS, SoundType.CALCITE);
    public static final Block POLISHED_CALCITE_BRICK_SLAB = newSlab("polished_calcite_brick", SoundType.CALCITE);
    public static final Block POLISHED_CALCITE_BRICK_WALL = newWall("polished_calcite_brick", SoundType.CALCITE);
    public static final Block POLISHED_CALCITE_BRICK_PRESSURE_PLATE = newPressurePlate("polished_calcite_brick");
    public static final Block POLISHED_CALCITE_BRICK_BUTTON = newButton("polished_calcite_brick", SoundType.CALCITE);

    // Snows
    public static final Block SNOW_BRICKS = newBlock("snow_bricks", SoundType.SNOW);
    public static final Block SNOW_BRICK_STAIRS = newStairs("snow_brick", SNOW_BRICKS, SoundType.SNOW);
    public static final Block SNOW_BRICK_SLAB = newSlab("snow_brick", SoundType.SNOW);
    public static final Block SNOW_BRICK_WALL = newWall("snow_brick", SoundType.SNOW);
    public static final Block SNOW_BRICK_PRESSURE_PLATE = newPressurePlate("snow_brick");
    public static final Block SNOW_BRICK_BUTTON = newButton("snow_brick", SoundType.SNOW);

    // Ices
    public static final Block PACKED_ICE_CHISELED = newBlock("packed_ice_chiseled", SoundType.GLASS);
    public static final Block PACKED_ICE_BRICKS = newBlock("packed_ice_bricks", SoundType.GLASS);
    public static final Block PACKED_ICE_BRICK_STAIRS = newStairs("packed_ice_brick", PACKED_ICE_BRICKS, SoundType.GLASS);
    public static final Block PACKED_ICE_BRICK_SLAB = newSlab("packed_ice_brick", SoundType.GLASS);
    public static final Block PACKED_ICE_BRICK_WALL = newWall("packed_ice_brick", SoundType.GLASS);
    public static final Block PACKED_ICE_BRICK_PRESSURE_PLATE = newPressurePlate("packed_ice_brick");
    public static final Block PACKED_ICE_BRICK_BUTTON = newButton("packed_ice_brick", SoundType.GLASS);

    // Deepslates
    public static final Block DEEPSLATE_STAIRS = newStairs("deepslate", Blocks.DEEPSLATE, SoundType.DEEPSLATE);
    public static final Block DEEPSLATE_SLAB = newSlab("deepslate", SoundType.DEEPSLATE);
    public static final Block DEEPSLATE_WALL = newWall("deepslate", SoundType.DEEPSLATE);
    public static final Block DEEPSLATE_PRESSURE_PLATE = newPressurePlate("deepslate");
    public static final Block DEEPSLATE_BUTTON = newButton("deepslate", SoundType.DEEPSLATE);

    // Sandstones
    public static final Block SMOOTH_SANDSTONE_WALL = newWall("smooth_sandstone", SoundType.STONE);
    public static final Block SMOOTH_SANDSTONE_PRESSURE_PLATE = newPressurePlate("smooth_sandstone");
    public static final Block SMOOTH_SANDSTONE_BUTTON = newButton("smooth_sandstone", SoundType.STONE);

    // Red Sandstones
    public static final Block SMOOTH_RED_SANDSTONE_WALL = newWall("smooth_red_sandstone", SoundType.STONE);
    public static final Block SMOOTH_RED_SANDSTONE_PRESSURE_PLATE = newPressurePlate("smooth_red_sandstone");
    public static final Block SMOOTH_RED_SANDSTONE_BUTTON = newButton("smooth_red_sandstone", SoundType.STONE);

    // Prismarines
    public static final Block PRISMARINE_BRICK_WALL = newWall("prismarine_brick", SoundType.STONE);
    public static final Block PRISMARINE_BRICK_PRESSURE_PLATE = newPressurePlate("prismarine_brick");
    public static final Block PRISMARINE_BRICK_BUTTON = newButton("prismarine_brick", SoundType.STONE);

    public static final Block DARK_PRISMARINE_WALL = newWall("dark_prismarine", SoundType.STONE);
    public static final Block DARK_PRISMARINE_PRESSURE_PLATE = newPressurePlate("dark_prismarine");
    public static final Block DARK_PRISMARINE_BUTTON = newButton("dark_prismarine", SoundType.STONE);

    // Netherracks
    public static final Block NETHERRACK_STAIRS = newStairs("netherrack", Blocks.NETHERRACK, SoundType.NETHERRACK);
    public static final Block NETHERRACK_SLAB = newSlab("netherrack", SoundType.NETHERRACK);
    public static final Block NETHERRACK_WALL = newWall("netherrack", SoundType.NETHERRACK);
    public static final Block NETHERRACK_PRESSURE_PLATE = newPressurePlate("netherrack");
    public static final Block NETHERRACK_BUTTON = newButton("netherrack", SoundType.NETHERRACK);

    // Purpurs
    public static final Block PURPUR_WALL = newWall("purpur", SoundType.STONE);
    public static final Block PURPUR_PRESSURE_PLATE = newPressurePlate("purpur");
    public static final Block PURPUR_BUTTON = newButton("purpur", SoundType.STONE);

    // Quartz
    public static final Block SMOOTH_QUARTZ_WALL = newWall("smooth_quartz", SoundType.STONE);
    public static final Block SMOOTH_QUARTZ_PRESSURE_PLATE = newPressurePlate("smooth_quartz");
    public static final Block SMOOTH_QUARTZ_BUTTON = newButton("smooth_quartz", SoundType.STONE);

    public static final Block QUARTZ_BRICK_STAIRS = newStairs("quartz_brick", Blocks.QUARTZ_BRICKS, SoundType.STONE);
    public static final Block QUARTZ_BRICK_SLAB = newSlab("quartz_brick", SoundType.STONE);
    public static final Block QUARTZ_BRICK_WALL = newWall("quartz_brick", SoundType.STONE);
    public static final Block QUARTZ_BRICK_PRESSURE_PLATE = newPressurePlate("quartz_brick");
    public static final Block QUARTZ_BRICK_BUTTON = newButton("quartz_brick", SoundType.STONE);

    private static Block newBlock(String name, SoundType sound) {
        return registerBlock(name,
                properties -> new Block(properties.strength(1.5f)
                        .requiresCorrectToolForDrops().sound(sound)));
    }

    private static Block newStairs(String name, Block base, SoundType sound) {
        return registerBlock(name + "_stairs",
                properties -> new StairBlock(base.defaultBlockState(),
                        properties.strength(1.5f).requiresCorrectToolForDrops().sound(sound)));
    }
    private static Block newSlab(String name, SoundType sound) {
        return registerBlock(name + "_slab",
                properties -> new SlabBlock(properties.strength(1.5f)
                        .requiresCorrectToolForDrops().sound(sound)));
    }
    private static Block newWall(String name, SoundType sound) {
        return registerBlock(name + "_wall",
                properties -> new WallBlock(properties.strength(1.5f)
                        .requiresCorrectToolForDrops().sound(sound)));
    }
    private static Block newPressurePlate(String name) {
        return registerBlock(name + "_pressure_plate",
                properties -> new PressurePlateBlock(BlockSetType.STONE, properties
                        .noCollision()
                        .forceSolidOn()
                        .strength(0.5f)
                        .pushReaction(PushReaction.POPPED)));
    }
    private static Block newButton(String name, SoundType sound) {
        return newButton(name, sound, 15);
    }
    private static Block newButton(String name, SoundType sound, int ticksToStayPressed) {
        return registerBlock(name + "_button",
                properties -> new ButtonBlock(BlockSetType.STONE, ticksToStayPressed, properties
                        .noCollision()
                        .strength(0.5f)
                        .pushReaction(PushReaction.POPPED)));
    }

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
