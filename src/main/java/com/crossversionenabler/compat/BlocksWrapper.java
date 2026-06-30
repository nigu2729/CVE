package com.crossversionenabler.compat;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/**
 * 1.12.2の net.minecraft.init.Blocks のダミークラス。
 * 1.20.1では Blocks クラスが別の場所 (net.minecraft.world.level.block.Blocks) にあるため、
 * NoClassDefFoundError や NoSuchFieldError を回避するために存在する。
 *
 * 古いModが参照する可能性のある主要なブロック定数（Mojmap名）と、
 * 難読化名（SRG名）の両方を定義している。
 */
public class BlocksWrapper {

    // ==========================================
    // Mojmap名 (1.20.1の標準的な名前)
    // ==========================================
    public static final Block AIR = Blocks.AIR;
    public static final Block STONE = Blocks.STONE;
    public static final Block DIRT = Blocks.DIRT;
    public static final Block COBBLESTONE = Blocks.COBBLESTONE;
    public static final Block PLANKS = Blocks.OAK_PLANKS;
    public static final Block BEDROCK = Blocks.BEDROCK;
    public static final Block SAND = Blocks.SAND;
    public static final Block GRAVEL = Blocks.GRAVEL;
    public static final Block GOLD_ORE = Blocks.GOLD_ORE;
    public static final Block IRON_ORE = Blocks.IRON_ORE;
    public static final Block COAL_ORE = Blocks.COAL_ORE;
    public static final Block LOG = Blocks.OAK_LOG;
    public static final Block LEAVES = Blocks.OAK_LEAVES;
    public static final Block SPONGE = Blocks.SPONGE;
    public static final Block GLASS = Blocks.GLASS;
    public static final Block LAPIS_ORE = Blocks.LAPIS_ORE;
    public static final Block DISPENSER = Blocks.DISPENSER;
    public static final Block SANDSTONE = Blocks.SANDSTONE;
    public static final Block NOTE_BLOCK = Blocks.NOTE_BLOCK;
    public static final Block BED = Blocks.RED_BED;
    public static final Block GOLDEN_RAIL = Blocks.POWERED_RAIL;
    public static final Block DETECTOR_RAIL = Blocks.DETECTOR_RAIL;
    public static final Block STICKY_PISTON = Blocks.STICKY_PISTON;
    public static final Block WEB = Blocks.COBWEB;
    public static final Block TALL_GRASS = Blocks.GRASS;
    public static final Block DEAD_BUSH = Blocks.DEAD_BUSH;
    public static final Block PISTON = Blocks.PISTON;
    public static final Block WOOL = Blocks.WHITE_WOOL;
    public static final Block YELLOW_FLOWER = Blocks.DANDELION;
    public static final Block RED_FLOWER = Blocks.POPPY;
    public static final Block BROWN_MUSHROOM = Blocks.BROWN_MUSHROOM;
    public static final Block RED_MUSHROOM = Blocks.RED_MUSHROOM;
    public static final Block BRICK_BLOCK = Blocks.BRICKS;
    public static final Block TNT = Blocks.TNT;
    public static final Block BOOKSHELF = Blocks.BOOKSHELF;
    public static final Block MOSSY_COBBLESTONE = Blocks.MOSSY_COBBLESTONE;
    public static final Block OBSIDIAN = Blocks.OBSIDIAN;
    public static final Block TORCH = Blocks.TORCH;
    public static final Block FIRE = Blocks.FIRE;
    public static final Block MOB_SPAWNER = Blocks.SPAWNER;
    public static final Block OAK_STAIRS = Blocks.OAK_STAIRS;
    public static final Block CHEST = Blocks.CHEST;
    public static final Block DIAMOND_ORE = Blocks.DIAMOND_ORE;
    public static final Block DIAMOND_BLOCK = Blocks.DIAMOND_BLOCK;
    public static final Block CRAFTING_TABLE = Blocks.CRAFTING_TABLE;
    public static final Block WHEAT = Blocks.WHEAT;
    public static final Block FARMLAND = Blocks.FARMLAND;
    public static final Block FURNACE = Blocks.FURNACE;
    public static final Block LADDER = Blocks.LADDER;
    public static final Block RAIL = Blocks.RAIL;
    public static final Block STONE_STAIRS = Blocks.STONE_STAIRS;
    public static final Block LEVER = Blocks.LEVER;
    public static final Block STONE_PRESSURE_PLATE = Blocks.STONE_PRESSURE_PLATE;
    public static final Block WOODEN_PRESSURE_PLATE = Blocks.OAK_PRESSURE_PLATE;
    public static final Block REDSTONE_ORE = Blocks.REDSTONE_ORE;
    public static final Block REDSTONE_TORCH = Blocks.REDSTONE_TORCH;
    public static final Block STONE_BUTTON = Blocks.STONE_BUTTON;
    public static final Block SNOW_LAYER = Blocks.SNOW;
    public static final Block ICE = Blocks.ICE;
    public static final Block SNOW_BLOCK = Blocks.SNOW_BLOCK;
    public static final Block CACTUS = Blocks.CACTUS;
    public static final Block CLAY = Blocks.CLAY;
    public static final Block JUKEBOX = Blocks.JUKEBOX;
    public static final Block OAK_FENCE = Blocks.OAK_FENCE;
    public static final Block PUMPKIN = Blocks.PUMPKIN;
    public static final Block NETHERRACK = Blocks.NETHERRACK;
    public static final Block SOUL_SAND = Blocks.SOUL_SAND;
    public static final Block GLOWSTONE = Blocks.GLOWSTONE;
    public static final Block PORTAL = Blocks.NETHER_PORTAL;
    public static final Block LIT_PUMPKIN = Blocks.JACK_O_LANTERN;
    public static final Block TRAPDOOR = Blocks.OAK_TRAPDOOR;
    public static final Block STONE_BRICK = Blocks.STONE_BRICKS;
    public static final Block BROWN_MUSHROOM_BLOCK = Blocks.BROWN_MUSHROOM_BLOCK;
    public static final Block RED_MUSHROOM_BLOCK = Blocks.RED_MUSHROOM_BLOCK;
    public static final Block IRON_BARS = Blocks.IRON_BARS;
    public static final Block GLASS_PANE = Blocks.GLASS_PANE;
    public static final Block MELON_BLOCK = Blocks.MELON;
    public static final Block VINE = Blocks.VINE;
    public static final Block OAK_FENCE_GATE = Blocks.OAK_FENCE_GATE;
    public static final Block MYCELIUM = Blocks.MYCELIUM;
    public static final Block WATERLILY = Blocks.LILY_PAD;
    public static final Block NETHER_BRICK = Blocks.NETHER_BRICKS;
    public static final Block ENCHANTING_TABLE = Blocks.ENCHANTING_TABLE;
    public static final Block END_PORTAL = Blocks.END_PORTAL;
    public static final Block END_PORTAL_FRAME = Blocks.END_PORTAL_FRAME;
    public static final Block END_STONE = Blocks.END_STONE;
    public static final Block DRAGON_EGG = Blocks.DRAGON_EGG;
    public static final Block REDSTONE_LAMP = Blocks.REDSTONE_LAMP;
    public static final Block EMERALD_ORE = Blocks.EMERALD_ORE;
    public static final Block EMERALD_BLOCK = Blocks.EMERALD_BLOCK;
    public static final Block COMMAND_BLOCK = Blocks.COMMAND_BLOCK;
    public static final Block BEACON = Blocks.BEACON;
    public static final Block ANVIL = Blocks.ANVIL;
    public static final Block TRAPPED_CHEST = Blocks.TRAPPED_CHEST;
    public static final Block LIGHT_WEIGHTED_PRESSURE_PLATE = Blocks.LIGHT_WEIGHTED_PRESSURE_PLATE;
    public static final Block HEAVY_WEIGHTED_PRESSURE_PLATE = Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE;
    public static final Block DAYLIGHT_DETECTOR = Blocks.DAYLIGHT_DETECTOR;
    public static final Block REDSTONE_BLOCK = Blocks.REDSTONE_BLOCK;
    public static final Block QUARTZ_ORE = Blocks.NETHER_QUARTZ_ORE;
    public static final Block HOPPER = Blocks.HOPPER;
    public static final Block QUARTZ_BLOCK = Blocks.QUARTZ_BLOCK;
    public static final Block DROPPER = Blocks.DROPPER;
    public static final Block STAINED_HARDENED_CLAY = Blocks.WHITE_TERRACOTTA;
    public static final Block STAINED_GLASS_PANE = Blocks.WHITE_STAINED_GLASS_PANE;
    public static final Block SLIME_BLOCK = Blocks.SLIME_BLOCK;
    public static final Block BARRIER = Blocks.BARRIER;
    public static final Block IRON_TRAPDOOR = Blocks.IRON_TRAPDOOR;
    public static final Block PRISMARINE = Blocks.PRISMARINE;
    public static final Block SEA_LANTERN = Blocks.SEA_LANTERN;
    public static final Block HAY_BLOCK = Blocks.HAY_BLOCK;
    public static final Block CARPET = Blocks.WHITE_CARPET;
    public static final Block HARDENED_CLAY = Blocks.TERRACOTTA;
    public static final Block COAL_BLOCK = Blocks.COAL_BLOCK;
    public static final Block PACKED_ICE = Blocks.PACKED_ICE;
    public static final Block DOUBLE_PLANT = Blocks.SUNFLOWER;

    // ==========================================
    // SRG名 (1.12.2などの古いバージョンで使われる難読化名)
    // Modがどちらを参照しても動くように、両方用意しておく
    // ※ もし他のSRG名でエラーが出た場合も、ここに追加していけばOK
    // ==========================================
    public static final Block field_150350_a = Blocks.AIR;
    public static final Block field_149759_z = Blocks.STONE;
    public static final Block field_150349_c = Blocks.DIRT;
    public static final Block field_150358_y = Blocks.COBBLESTONE;
    public static final Block field_150344_f = Blocks.OAK_PLANKS;
    public static final Block field_150357_h = Blocks.BEDROCK;
    public static final Block field_150346_d = Blocks.SAND;
    public static final Block field_150351_e = Blocks.GRAVEL;
    public static final Block field_150366_p = Blocks.GOLD_ORE;
    public static final Block field_150365_q = Blocks.IRON_ORE;
    public static final Block field_150367_o = Blocks.COAL_ORE;
    public static final Block field_150364_r = Blocks.OAK_LOG;
    public static final Block field_150362_t = Blocks.OAK_LEAVES;
    public static final Block field_150341_y = Blocks.SPONGE;
    public static final Block field_150353_j = Blocks.GLASS;
    public static final Block field_150369_x = Blocks.LAPIS_ORE;
    public static final Block field_150370_z = Blocks.DISPENSER;
    public static final Block field_150352_o = Blocks.SANDSTONE;
    public static final Block field_150371_A = Blocks.NOTE_BLOCK;
    public static final Block field_150324_C = Blocks.RED_BED;
    public static final Block field_150318_E = Blocks.POWERED_RAIL;
    public static final Block field_150323_B = Blocks.DETECTOR_RAIL;
    public static final Block field_150335_W = Blocks.STICKY_PISTON;
    public static final Block field_150322_A = Blocks.COBWEB;
    public static final Block field_150329_H = Blocks.GRASS;
    public static final Block field_150330_I = Blocks.DEAD_BUSH;
    public static final Block field_150332_K = Blocks.PISTON;
    public static final Block field_150325_L = Blocks.WHITE_WOOL;
}