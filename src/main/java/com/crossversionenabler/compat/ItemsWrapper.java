package com.crossversionenabler.compat;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/**
 * 1.12.2の net.minecraft.init.Items のダミークラス。
 * 1.20.1では Items クラスが別の場所にあるため、
 * NoClassDefFoundError や NoSuchFieldError を回避するために存在する。
 */
public class ItemsWrapper {

    // ==========================================
    // Mojmap名 (1.20.1の標準的な名前)
    // ==========================================
    public static final Item AIR = Items.AIR;
    public static final Item STONE = Items.STONE;
    public static final Item GRASS_BLOCK = Items.GRASS_BLOCK;
    public static final Item DIRT = Items.DIRT;
    public static final Item COBBLESTONE = Items.COBBLESTONE;
    public static final Item OAK_PLANKS = Items.OAK_PLANKS;
    public static final Item BEDROCK = Items.BEDROCK;
    public static final Item SAND = Items.SAND;
    public static final Item GRAVEL = Items.GRAVEL;
    public static final Item GOLD_ORE = Items.GOLD_ORE;
    public static final Item IRON_ORE = Items.IRON_ORE;
    public static final Item COAL_ORE = Items.COAL_ORE;
    public static final Item OAK_LOG = Items.OAK_LOG;
    public static final Item OAK_LEAVES = Items.OAK_LEAVES;
    public static final Item SPONGE = Items.SPONGE;
    public static final Item GLASS = Items.GLASS;
    public static final Item LAPIS_ORE = Items.LAPIS_ORE;
    public static final Item DISPENSER = Items.DISPENSER;
    public static final Item SANDSTONE = Items.SANDSTONE;
    public static final Item NOTE_BLOCK = Items.NOTE_BLOCK;
    public static final Item RED_BED = Items.RED_BED;
    public static final Item POWERED_RAIL = Items.POWERED_RAIL;
    public static final Item DETECTOR_RAIL = Items.DETECTOR_RAIL;
    public static final Item STICKY_PISTON = Items.STICKY_PISTON;
    public static final Item COBWEB = Items.COBWEB;
    public static final Item GRASS = Items.GRASS;
    public static final Item DEAD_BUSH = Items.DEAD_BUSH;
    public static final Item PISTON = Items.PISTON;
    public static final Item WHITE_WOOL = Items.WHITE_WOOL;
    public static final Item DANDELION = Items.DANDELION;
    public static final Item POPPY = Items.POPPY;
    public static final Item BROWN_MUSHROOM = Items.BROWN_MUSHROOM;
    public static final Item RED_MUSHROOM = Items.RED_MUSHROOM;
    public static final Item BRICKS = Items.BRICKS;
    public static final Item TNT = Items.TNT;
    public static final Item BOOKSHELF = Items.BOOKSHELF;
    public static final Item MOSSY_COBBLESTONE = Items.MOSSY_COBBLESTONE;
    public static final Item OBSIDIAN = Items.OBSIDIAN;
    public static final Item TORCH = Items.TORCH;
    public static final Item SPAWNER = Items.SPAWNER;
    public static final Item OAK_STAIRS = Items.OAK_STAIRS;
    public static final Item CHEST = Items.CHEST;
    public static final Item DIAMOND_ORE = Items.DIAMOND_ORE;
    public static final Item DIAMOND = Items.DIAMOND;
    public static final Item CRAFTING_TABLE = Items.CRAFTING_TABLE;
    public static final Item WHEAT = Items.WHEAT;
    public static final Item FARMLAND = Items.FARMLAND;
    public static final Item FURNACE = Items.FURNACE;
    public static final Item LADDER = Items.LADDER;
    public static final Item RAIL = Items.RAIL;
    public static final Item STONE_STAIRS = Items.STONE_STAIRS;
    public static final Item LEVER = Items.LEVER;
    public static final Item STONE_PRESSURE_PLATE = Items.STONE_PRESSURE_PLATE;
    public static final Item OAK_PRESSURE_PLATE = Items.OAK_PRESSURE_PLATE;
    public static final Item REDSTONE_ORE = Items.REDSTONE_ORE;
    public static final Item REDSTONE_TORCH = Items.REDSTONE_TORCH;
    public static final Item STONE_BUTTON = Items.STONE_BUTTON;
    public static final Item SNOW = Items.SNOW;
    public static final Item ICE = Items.ICE;
    public static final Item SNOW_BLOCK = Items.SNOW_BLOCK;
    public static final Item CACTUS = Items.CACTUS;
    public static final Item CLAY = Items.CLAY;
    public static final Item JUKEBOX = Items.JUKEBOX;
    public static final Item OAK_FENCE = Items.OAK_FENCE;
    public static final Item PUMPKIN = Items.PUMPKIN;
    public static final Item NETHERRACK = Items.NETHERRACK;
    public static final Item SOUL_SAND = Items.SOUL_SAND;
    public static final Item GLOWSTONE = Items.GLOWSTONE;
    public static final Item JACK_O_LANTERN = Items.JACK_O_LANTERN;
    public static final Item OAK_TRAPDOOR = Items.OAK_TRAPDOOR;
    public static final Item STONE_BRICKS = Items.STONE_BRICKS;
    public static final Item BROWN_MUSHROOM_BLOCK = Items.BROWN_MUSHROOM_BLOCK;
    public static final Item RED_MUSHROOM_BLOCK = Items.RED_MUSHROOM_BLOCK;
    public static final Item IRON_BARS = Items.IRON_BARS;
    public static final Item GLASS_PANE = Items.GLASS_PANE;
    public static final Item MELON = Items.MELON;
    public static final Item VINE = Items.VINE;
    public static final Item OAK_FENCE_GATE = Items.OAK_FENCE_GATE;
    public static final Item MYCELIUM = Items.MYCELIUM;
    public static final Item LILY_PAD = Items.LILY_PAD;
    public static final Item NETHER_BRICKS = Items.NETHER_BRICKS;
    public static final Item ENCHANTING_TABLE = Items.ENCHANTING_TABLE;
    public static final Item END_PORTAL_FRAME = Items.END_PORTAL_FRAME;
    public static final Item END_STONE = Items.END_STONE;
    public static final Item DRAGON_EGG = Items.DRAGON_EGG;
    public static final Item REDSTONE_LAMP = Items.REDSTONE_LAMP;
    public static final Item EMERALD_ORE = Items.EMERALD_ORE;
    public static final Item EMERALD = Items.EMERALD;
    public static final Item COMMAND_BLOCK = Items.COMMAND_BLOCK;
    public static final Item BEACON = Items.BEACON;
    public static final Item ANVIL = Items.ANVIL;
    public static final Item TRAPPED_CHEST = Items.TRAPPED_CHEST;
    public static final Item LIGHT_WEIGHTED_PRESSURE_PLATE = Items.LIGHT_WEIGHTED_PRESSURE_PLATE;
    public static final Item HEAVY_WEIGHTED_PRESSURE_PLATE = Items.HEAVY_WEIGHTED_PRESSURE_PLATE;
    public static final Item DAYLIGHT_DETECTOR = Items.DAYLIGHT_DETECTOR;
    public static final Item REDSTONE_BLOCK = Items.REDSTONE_BLOCK;
    public static final Item NETHER_QUARTZ_ORE = Items.NETHER_QUARTZ_ORE;
    public static final Item HOPPER = Items.HOPPER;
    public static final Item QUARTZ_BLOCK = Items.QUARTZ_BLOCK;
    public static final Item DROPPER = Items.DROPPER;
    public static final Item WHITE_TERRACOTTA = Items.WHITE_TERRACOTTA;
    public static final Item WHITE_STAINED_GLASS_PANE = Items.WHITE_STAINED_GLASS_PANE;
    public static final Item SLIME_BLOCK = Items.SLIME_BLOCK;
    public static final Item BARRIER = Items.BARRIER;
    public static final Item IRON_TRAPDOOR = Items.IRON_TRAPDOOR;
    public static final Item PRISMARINE = Items.PRISMARINE;
    public static final Item SEA_LANTERN = Items.SEA_LANTERN;
    public static final Item HAY_BLOCK = Items.HAY_BLOCK;
    public static final Item WHITE_CARPET = Items.WHITE_CARPET;
    public static final Item TERRACOTTA = Items.TERRACOTTA;
    public static final Item COAL_BLOCK = Items.COAL_BLOCK;
    public static final Item PACKED_ICE = Items.PACKED_ICE;
    public static final Item SUNFLOWER = Items.SUNFLOWER;

    // ==========================================
    // SRG名 (1.12.2などの古いバージョンで使われる難読化名)
    // Modがどちらを参照しても動くように、両方用意しておく
    // ==========================================
    public static final Item field_151043_a = Items.AIR;
    public static final Item field_190931_a = Items.AIR;
    public static final Item field_151044_b = Items.STONE;
    public static final Item field_151045_c = Items.GRASS_BLOCK;
    public static final Item field_151046_d = Items.DIRT;
    public static final Item field_151047_e = Items.COBBLESTONE;
    public static final Item field_151048_f = Items.OAK_PLANKS;
    public static final Item field_151049_g = Items.BEDROCK;
    public static final Item field_151050_h = Items.SAND;
    public static final Item field_151051_i = Items.GRAVEL;
    public static final Item field_151052_j = Items.GOLD_ORE;
    public static final Item field_151053_k = Items.IRON_ORE;
    public static final Item field_151054_l = Items.COAL_ORE;
    public static final Item field_151055_m = Items.OAK_LOG;
    public static final Item field_151056_n = Items.OAK_LEAVES;
    public static final Item field_151057_o = Items.SPONGE;
    public static final Item field_151058_p = Items.GLASS;
    public static final Item field_151059_q = Items.LAPIS_ORE;
    public static final Item field_151060_r = Items.DISPENSER;
    public static final Item field_151061_s = Items.SANDSTONE;
    public static final Item field_151062_t = Items.NOTE_BLOCK;
    public static final Item field_151063_u = Items.RED_BED;
    public static final Item field_151064_v = Items.POWERED_RAIL;
    public static final Item field_151065_w = Items.DETECTOR_RAIL;
    public static final Item field_151066_x = Items.STICKY_PISTON;
    public static final Item field_151067_y = Items.COBWEB;
    public static final Item field_151068_z = Items.GRASS;
}