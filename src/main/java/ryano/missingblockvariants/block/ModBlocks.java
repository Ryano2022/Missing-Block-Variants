package ryano.missingblockvariants.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;
import ryano.missingblockvariants.MissingBlockVariants;

import java.util.function.Function;

public class ModBlocks {

    // Stones
    public static final Block STONE_CRACKED = newBlock("stone_cracked", BlockSoundSets.STONE);
    public static final Block STONE_CHISELED = newBlock("stone_chiseled", BlockSoundSets.STONE);
    public static final Block STONE_WALL = newWall("stone", BlockSoundSets.STONE);

    // Smooth Stones
    public static final Block SMOOTH_STONE_CRACKED = newBlock("smooth_stone_cracked", BlockSoundSets.STONE);
    public static final Block SMOOTH_STONE_CHISELED = newBlock("smooth_stone_chiseled", BlockSoundSets.STONE);
    public static final Block SMOOTH_STONE_STAIRS = newStairs("smooth_stone", Blocks.SMOOTH_STONE, BlockSoundSets.STONE);
    public static final Block SMOOTH_STONE_WALL = newWall("smooth_stone", BlockSoundSets.STONE);
    public static final Block SMOOTH_STONE_PRESSURE_PLATE = newPressurePlate("smooth_stone");
    public static final Block SMOOTH_STONE_BUTTON = newButton("smooth_stone", BlockSoundSets.STONE);

    // Stone Bricks
    public static final Block STONE_BRICK_PRESSURE_PLATE = newPressurePlate("stone_brick");
    public static final Block STONE_BRICK_BUTTON = newButton("stone_brick", BlockSoundSets.STONE, 25);

    // Mossy Stone Bricks
    public static final Block MOSSY_STONE_BRICKS_CRACKED = newBlock("mossy_stone_bricks_cracked", BlockSoundSets.STONE);
    public static final Block MOSSY_STONE_BRICKS_CHISELED = newBlock("mossy_stone_bricks_chiseled", BlockSoundSets.STONE);
    public static final Block MOSSY_STONE_BRICK_PRESSURE_PLATE = newPressurePlate("mossy_stone_brick");
    public static final Block MOSSY_STONE_BRICK_BUTTON = newButton("mossy_stone_brick", BlockSoundSets.STONE, 25);

    // Granites
    public static final Block GRANITE_PRESSURE_PLATE = newPressurePlate("granite");
    public static final Block GRANITE_BUTTON = newButton("granite", BlockSoundSets.STONE);
    public static final Block POLISHED_GRANITE_WALL = newWall("polished_granite", BlockSoundSets.STONE);
    public static final Block POLISHED_GRANITE_PRESSURE_PLATE = newPressurePlate("polished_granite");
    public static final Block POLISHED_GRANITE_BUTTON = newButton("polished_granite", BlockSoundSets.STONE);

    // Diorites
    public static final Block DIORITE_PRESSURE_PLATE = newPressurePlate("diorite");
    public static final Block DIORITE_BUTTON = newButton("diorite", BlockSoundSets.STONE);
    public static final Block POLISHED_DIORITE_WALL = newWall("polished_diorite", BlockSoundSets.STONE);
    public static final Block POLISHED_DIORITE_PRESSURE_PLATE = newPressurePlate("polished_diorite");
    public static final Block POLISHED_DIORITE_BUTTON = newButton("polished_diorite", BlockSoundSets.STONE);

    // Andesites
    public static final Block ANDESITE_PRESSURE_PLATE = newPressurePlate("andesite");
    public static final Block ANDESITE_BUTTON = newButton("andesite", BlockSoundSets.STONE);
    public static final Block POLISHED_ANDESITE_WALL = newWall("polished_andesite", BlockSoundSets.STONE);
    public static final Block POLISHED_ANDESITE_PRESSURE_PLATE = newPressurePlate("polished_andesite");
    public static final Block POLISHED_ANDESITE_BUTTON = newButton("polished_andesite", BlockSoundSets.STONE);

    // Calcites
    public static final Block CALCITE_STAIRS = newStairs("calcite", Blocks.CALCITE, BlockSoundSets.CALCITE);
    public static final Block CALCITE_SLAB = newSlab("calcite", BlockSoundSets.CALCITE);
    public static final Block CALCITE_WALL = newWall("calcite", BlockSoundSets.CALCITE);
    public static final Block CALCITE_PRESSURE_PLATE = newPressurePlate("calcite");
    public static final Block CALCITE_BUTTON = newButton("calcite", BlockSoundSets.CALCITE);
    public static final Block CALCITE_PILLAR = registerBlock("calcite_pillar",
            properties -> new RotatedPillarBlock(properties.strength(1.5f)
                    .requiresCorrectToolForDrops().sound(BlockSoundSets.CALCITE)));

    public static final Block POLISHED_CALCITE = newBlock("polished_calcite", BlockSoundSets.CALCITE);
    public static final Block POLISHED_CALCITE_STAIRS = newStairs("polished_calcite", POLISHED_CALCITE, BlockSoundSets.CALCITE);
    public static final Block POLISHED_CALCITE_SLAB = newSlab("polished_calcite", BlockSoundSets.CALCITE);
    public static final Block POLISHED_CALCITE_WALL = newWall("polished_calcite", BlockSoundSets.CALCITE);
    public static final Block POLISHED_CALCITE_PRESSURE_PLATE = newPressurePlate("polished_calcite");
    public static final Block POLISHED_CALCITE_BUTTON = newButton("polished_calcite", BlockSoundSets.CALCITE);

    public static final Block POLISHED_CALCITE_BRICKS = newBlock("polished_calcite_bricks", BlockSoundSets.CALCITE);
    public static final Block POLISHED_CALCITE_BRICK_STAIRS = newStairs("polished_calcite_brick", POLISHED_CALCITE_BRICKS, BlockSoundSets.CALCITE);
    public static final Block POLISHED_CALCITE_BRICK_SLAB = newSlab("polished_calcite_brick", BlockSoundSets.CALCITE);
    public static final Block POLISHED_CALCITE_BRICK_WALL = newWall("polished_calcite_brick", BlockSoundSets.CALCITE);
    public static final Block POLISHED_CALCITE_BRICK_PRESSURE_PLATE = newPressurePlate("polished_calcite_brick");
    public static final Block POLISHED_CALCITE_BRICK_BUTTON = newButton("polished_calcite_brick", BlockSoundSets.CALCITE);

    // Snows
    public static final Block SNOW_BRICKS = newBlock("snow_bricks", BlockSoundSets.SNOW);
    public static final Block SNOW_BRICK_STAIRS = newStairs("snow_brick", SNOW_BRICKS, BlockSoundSets.SNOW);
    public static final Block SNOW_BRICK_SLAB = newSlab("snow_brick", BlockSoundSets.SNOW);
    public static final Block SNOW_BRICK_WALL = newWall("snow_brick", BlockSoundSets.SNOW);
    public static final Block SNOW_BRICK_PRESSURE_PLATE = newPressurePlate("snow_brick");
    public static final Block SNOW_BRICK_BUTTON = newButton("snow_brick", BlockSoundSets.SNOW);

    // Ices
    public static final Block PACKED_ICE_CHISELED = newBlock("packed_ice_chiseled", BlockSoundSets.ICE);
    public static final Block PACKED_ICE_BRICKS = newBlock("packed_ice_bricks", BlockSoundSets.ICE);
    public static final Block PACKED_ICE_BRICK_STAIRS = newStairs("packed_ice_brick", PACKED_ICE_BRICKS, BlockSoundSets.ICE);
    public static final Block PACKED_ICE_BRICK_SLAB = newSlab("packed_ice_brick", BlockSoundSets.ICE);
    public static final Block PACKED_ICE_BRICK_WALL = newWall("packed_ice_brick", BlockSoundSets.ICE);
    public static final Block PACKED_ICE_BRICK_PRESSURE_PLATE = newPressurePlate("packed_ice_brick");
    public static final Block PACKED_ICE_BRICK_BUTTON = newButton("packed_ice_brick", BlockSoundSets.ICE);

    // Deepslates
    public static final Block DEEPSLATE_STAIRS = newStairs("deepslate", Blocks.DEEPSLATE, BlockSoundSets.DEEPSLATE);
    public static final Block DEEPSLATE_SLAB = newSlab("deepslate", BlockSoundSets.DEEPSLATE);
    public static final Block DEEPSLATE_WALL = newWall("deepslate", BlockSoundSets.DEEPSLATE);
    public static final Block DEEPSLATE_PRESSURE_PLATE = newPressurePlate("deepslate");
    public static final Block DEEPSLATE_BUTTON = newButton("deepslate", BlockSoundSets.DEEPSLATE);

    // Sandstones
    public static final Block SMOOTH_SANDSTONE_WALL = newWall("smooth_sandstone", BlockSoundSets.STONE);
    public static final Block SMOOTH_SANDSTONE_PRESSURE_PLATE = newPressurePlate("smooth_sandstone");
    public static final Block SMOOTH_SANDSTONE_BUTTON = newButton("smooth_sandstone", BlockSoundSets.STONE);

    // Red Sandstones
    public static final Block SMOOTH_RED_SANDSTONE_WALL = newWall("smooth_red_sandstone", BlockSoundSets.STONE);
    public static final Block SMOOTH_RED_SANDSTONE_PRESSURE_PLATE = newPressurePlate("smooth_red_sandstone");
    public static final Block SMOOTH_RED_SANDSTONE_BUTTON = newButton("smooth_red_sandstone", BlockSoundSets.STONE);

    // Prismarines
    public static final Block PRISMARINE_BRICK_WALL = newWall("prismarine_brick", BlockSoundSets.STONE);
    public static final Block PRISMARINE_BRICK_PRESSURE_PLATE = newPressurePlate("prismarine_brick");
    public static final Block PRISMARINE_BRICK_BUTTON = newButton("prismarine_brick", BlockSoundSets.STONE);

    public static final Block DARK_PRISMARINE_WALL = newWall("dark_prismarine", BlockSoundSets.STONE);
    public static final Block DARK_PRISMARINE_PRESSURE_PLATE = newPressurePlate("dark_prismarine");
    public static final Block DARK_PRISMARINE_BUTTON = newButton("dark_prismarine", BlockSoundSets.STONE);

    // Netherracks
    public static final Block NETHERRACK_STAIRS = newStairs("netherrack", Blocks.NETHERRACK, BlockSoundSets.NETHERRACK);
    public static final Block NETHERRACK_SLAB = newSlab("netherrack", BlockSoundSets.NETHERRACK);
    public static final Block NETHERRACK_WALL = newWall("netherrack", BlockSoundSets.NETHERRACK);
    public static final Block NETHERRACK_PRESSURE_PLATE = newPressurePlate("netherrack");
    public static final Block NETHERRACK_BUTTON = newButton("netherrack", BlockSoundSets.NETHERRACK);

    // Purpurs
    public static final Block PURPUR_WALL = newWall("purpur", BlockSoundSets.STONE);
    public static final Block PURPUR_PRESSURE_PLATE = newPressurePlate("purpur");
    public static final Block PURPUR_BUTTON = newButton("purpur", BlockSoundSets.STONE);

    // Quartz
    public static final Block SMOOTH_QUARTZ_WALL = newWall("smooth_quartz", BlockSoundSets.STONE);
    public static final Block SMOOTH_QUARTZ_PRESSURE_PLATE = newPressurePlate("smooth_quartz");
    public static final Block SMOOTH_QUARTZ_BUTTON = newButton("smooth_quartz", BlockSoundSets.STONE);

    public static final Block QUARTZ_BRICK_STAIRS = newStairs("quartz_brick", Blocks.QUARTZ_BRICKS, BlockSoundSets.STONE);
    public static final Block QUARTZ_BRICK_SLAB = newSlab("quartz_brick", BlockSoundSets.STONE);
    public static final Block QUARTZ_BRICK_WALL = newWall("quartz_brick", BlockSoundSets.STONE);
    public static final Block QUARTZ_BRICK_PRESSURE_PLATE = newPressurePlate("quartz_brick");
    public static final Block QUARTZ_BRICK_BUTTON = newButton("quartz_brick", BlockSoundSets.STONE);

    private static Block newBlock(String name, ResourceKey<BlockSoundSet> sound) {
        return registerBlock(name,
                properties -> new Block(properties.strength(1.5f)
                        .requiresCorrectToolForDrops().sound(sound)));
    }

    private static Block newStairs(String name, Block base, ResourceKey<BlockSoundSet> sound) {
        return registerBlock(name + "_stairs",
                properties -> new StairBlock(base.defaultBlockState(),
                        properties.strength(1.5f).requiresCorrectToolForDrops().sound(sound)));
    }
    private static Block newSlab(String name, ResourceKey<BlockSoundSet> sound) {
        return registerBlock(name + "_slab",
                properties -> new SlabBlock(properties.strength(1.5f)
                        .requiresCorrectToolForDrops().sound(sound)));
    }
    private static Block newWall(String name, ResourceKey<BlockSoundSet> sound) {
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
    private static Block newButton(String name, ResourceKey<BlockSoundSet> sound) {
        return newButton(name, sound, 15);
    }
    private static Block newButton(String name, ResourceKey<BlockSoundSet> sound, int ticksToStayPressed) {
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
