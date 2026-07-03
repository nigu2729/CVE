package com.crossversionenabler.compat.wrapper;

import com.crossversionenabler.compat.adapter.CompatBlock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BlocksWrapper {

    private static final Map<net.minecraft.world.level.block.Block, CompatBlock> CACHE = new ConcurrentHashMap<>();

    private static CompatBlock getOrCreate(net.minecraft.world.level.block.Block vanillaBlock) {
        return CACHE.computeIfAbsent(vanillaBlock, b -> new CompatBlock());
    }

    public static Object AIR() { return getOrCreate(net.minecraft.world.level.block.Blocks.AIR); }
    public static Object field_150350_a() { return getOrCreate(net.minecraft.world.level.block.Blocks.AIR); }

    public static Object STONE() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE); }
    public static Object field_150348_b() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE); }

    public static Object GRASS() { return getOrCreate(net.minecraft.world.level.block.Blocks.GRASS_BLOCK); }
    public static Object field_150349_c() { return getOrCreate(net.minecraft.world.level.block.Blocks.GRASS_BLOCK); }

    public static Object DIRT() { return getOrCreate(net.minecraft.world.level.block.Blocks.DIRT); }
    public static Object field_150346_d() { return getOrCreate(net.minecraft.world.level.block.Blocks.DIRT); }

    public static Object COBBLESTONE() { return getOrCreate(net.minecraft.world.level.block.Blocks.COBBLESTONE); }
    public static Object field_150347_e() { return getOrCreate(net.minecraft.world.level.block.Blocks.COBBLESTONE); }

    public static Object PLANKS() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_PLANKS); }
    public static Object field_150344_f() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_PLANKS); }

    public static Object SAPLING() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_SAPLING); }
    public static Object field_150345_g() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_SAPLING); }

    public static Object BEDROCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.BEDROCK); }
    public static Object field_150357_h() { return getOrCreate(net.minecraft.world.level.block.Blocks.BEDROCK); }

    public static Object FLOWING_WATER() { return getOrCreate(net.minecraft.world.level.block.Blocks.WATER); }
    public static Object field_150358_i() { return getOrCreate(net.minecraft.world.level.block.Blocks.WATER); }

    public static Object WATER() { return getOrCreate(net.minecraft.world.level.block.Blocks.WATER); }
    public static Object field_150355_j() { return getOrCreate(net.minecraft.world.level.block.Blocks.WATER); }

    public static Object FLOWING_LAVA() { return getOrCreate(net.minecraft.world.level.block.Blocks.LAVA); }
    public static Object field_150356_k() { return getOrCreate(net.minecraft.world.level.block.Blocks.LAVA); }

    public static Object LAVA() { return getOrCreate(net.minecraft.world.level.block.Blocks.LAVA); }
    public static Object field_150353_l() { return getOrCreate(net.minecraft.world.level.block.Blocks.LAVA); }

    public static Object SAND() { return getOrCreate(net.minecraft.world.level.block.Blocks.SAND); }
    public static Object field_150354_m() { return getOrCreate(net.minecraft.world.level.block.Blocks.SAND); }

    public static Object GRAVEL() { return getOrCreate(net.minecraft.world.level.block.Blocks.GRAVEL); }
    public static Object field_150351_n() { return getOrCreate(net.minecraft.world.level.block.Blocks.GRAVEL); }

    public static Object GOLD_ORE() { return getOrCreate(net.minecraft.world.level.block.Blocks.GOLD_ORE); }
    public static Object field_150352_o() { return getOrCreate(net.minecraft.world.level.block.Blocks.GOLD_ORE); }

    public static Object IRON_ORE() { return getOrCreate(net.minecraft.world.level.block.Blocks.IRON_ORE); }
    public static Object field_150366_p() { return getOrCreate(net.minecraft.world.level.block.Blocks.IRON_ORE); }

    public static Object COAL_ORE() { return getOrCreate(net.minecraft.world.level.block.Blocks.COAL_ORE); }
    public static Object field_150365_q() { return getOrCreate(net.minecraft.world.level.block.Blocks.COAL_ORE); }

    public static Object LOG() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_LOG); }
    public static Object field_150364_r() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_LOG); }

    public static Object LOG2() { return getOrCreate(net.minecraft.world.level.block.Blocks.ACACIA_LOG); }
    public static Object field_150363_s() { return getOrCreate(net.minecraft.world.level.block.Blocks.ACACIA_LOG); }

    public static Object LEAVES() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_LEAVES); }
    public static Object field_150362_t() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_LEAVES); }

    public static Object LEAVES2() { return getOrCreate(net.minecraft.world.level.block.Blocks.ACACIA_LEAVES); }
    public static Object field_150361_u() { return getOrCreate(net.minecraft.world.level.block.Blocks.ACACIA_LEAVES); }

    public static Object SPONGE() { return getOrCreate(net.minecraft.world.level.block.Blocks.SPONGE); }
    public static Object field_150360_v() { return getOrCreate(net.minecraft.world.level.block.Blocks.SPONGE); }

    public static Object GLASS() { return getOrCreate(net.minecraft.world.level.block.Blocks.GLASS); }
    public static Object field_150359_w() { return getOrCreate(net.minecraft.world.level.block.Blocks.GLASS); }

    public static Object LAPIS_ORE() { return getOrCreate(net.minecraft.world.level.block.Blocks.LAPIS_ORE); }
    public static Object field_150369_x() { return getOrCreate(net.minecraft.world.level.block.Blocks.LAPIS_ORE); }

    public static Object LAPIS_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.LAPIS_BLOCK); }
    public static Object field_150368_y() { return getOrCreate(net.minecraft.world.level.block.Blocks.LAPIS_BLOCK); }

    public static Object DISPENSER() { return getOrCreate(net.minecraft.world.level.block.Blocks.DISPENSER); }
    public static Object field_150367_z() { return getOrCreate(net.minecraft.world.level.block.Blocks.DISPENSER); }

    public static Object SANDSTONE() { return getOrCreate(net.minecraft.world.level.block.Blocks.SANDSTONE); }
    public static Object field_150370_A() { return getOrCreate(net.minecraft.world.level.block.Blocks.SANDSTONE); }

    public static Object NOTEBLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.NOTE_BLOCK); }
    public static Object field_150371_B() { return getOrCreate(net.minecraft.world.level.block.Blocks.NOTE_BLOCK); }

    public static Object BED() { return getOrCreate(net.minecraft.world.level.block.Blocks.RED_BED); }
    public static Object field_150372_C() { return getOrCreate(net.minecraft.world.level.block.Blocks.RED_BED); }

    public static Object GOLDEN_RAIL() { return getOrCreate(net.minecraft.world.level.block.Blocks.POWERED_RAIL); }
    public static Object field_150373_D() { return getOrCreate(net.minecraft.world.level.block.Blocks.POWERED_RAIL); }

    public static Object DETECTOR_RAIL() { return getOrCreate(net.minecraft.world.level.block.Blocks.DETECTOR_RAIL); }
    public static Object field_150374_E() { return getOrCreate(net.minecraft.world.level.block.Blocks.DETECTOR_RAIL); }

    public static Object STICKY_PISTON() { return getOrCreate(net.minecraft.world.level.block.Blocks.STICKY_PISTON); }
    public static Object field_150375_F() { return getOrCreate(net.minecraft.world.level.block.Blocks.STICKY_PISTON); }

    public static Object WEB() { return getOrCreate(net.minecraft.world.level.block.Blocks.COBWEB); }
    public static Object field_150376_G() { return getOrCreate(net.minecraft.world.level.block.Blocks.COBWEB); }

    public static Object TALLGRASS() { return getOrCreate(net.minecraft.world.level.block.Blocks.TALL_GRASS); }
    public static Object field_150377_H() { return getOrCreate(net.minecraft.world.level.block.Blocks.TALL_GRASS); }

    public static Object DEADBUSH() { return getOrCreate(net.minecraft.world.level.block.Blocks.DEAD_BUSH); }
    public static Object field_150378_I() { return getOrCreate(net.minecraft.world.level.block.Blocks.DEAD_BUSH); }

    public static Object PISTON() { return getOrCreate(net.minecraft.world.level.block.Blocks.PISTON); }
    public static Object field_150331_J() { return getOrCreate(net.minecraft.world.level.block.Blocks.PISTON); }

    public static Object PISTON_HEAD() { return getOrCreate(net.minecraft.world.level.block.Blocks.PISTON_HEAD); }
    public static Object field_150332_K() { return getOrCreate(net.minecraft.world.level.block.Blocks.PISTON_HEAD); }

    public static Object WOOL() { return getOrCreate(net.minecraft.world.level.block.Blocks.WHITE_WOOL); }
    public static Object field_150325_L() { return getOrCreate(net.minecraft.world.level.block.Blocks.WHITE_WOOL); }

    public static Object PISTON_EXTENSION() { return getOrCreate(net.minecraft.world.level.block.Blocks.MOVING_PISTON); }
    public static Object field_150326_M() { return getOrCreate(net.minecraft.world.level.block.Blocks.MOVING_PISTON); }

    public static Object YELLOW_FLOWER() { return getOrCreate(net.minecraft.world.level.block.Blocks.DANDELION); }
    public static Object field_150327_N() { return getOrCreate(net.minecraft.world.level.block.Blocks.DANDELION); }

    public static Object RED_FLOWER() { return getOrCreate(net.minecraft.world.level.block.Blocks.POPPY); }
    public static Object field_150328_O() { return getOrCreate(net.minecraft.world.level.block.Blocks.POPPY); }

    public static Object BROWN_MUSHROOM() { return getOrCreate(net.minecraft.world.level.block.Blocks.BROWN_MUSHROOM); }
    public static Object field_150337_P() { return getOrCreate(net.minecraft.world.level.block.Blocks.BROWN_MUSHROOM); }

    public static Object RED_MUSHROOM() { return getOrCreate(net.minecraft.world.level.block.Blocks.RED_MUSHROOM); }
    public static Object field_150338_Q() { return getOrCreate(net.minecraft.world.level.block.Blocks.RED_MUSHROOM); }

    public static Object GOLD_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.GOLD_BLOCK); }
    public static Object field_150339_R() { return getOrCreate(net.minecraft.world.level.block.Blocks.GOLD_BLOCK); }

    public static Object IRON_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.IRON_BLOCK); }
    public static Object field_150335_S() { return getOrCreate(net.minecraft.world.level.block.Blocks.IRON_BLOCK); }

    public static Object DOUBLE_STONE_SLAB() { return getOrCreate(net.minecraft.world.level.block.Blocks.SMOOTH_STONE_SLAB); }
    public static Object field_150336_T() { return getOrCreate(net.minecraft.world.level.block.Blocks.SMOOTH_STONE_SLAB); }

    public static Object STONE_SLAB() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_SLAB); }
    public static Object field_150333_U() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_SLAB); }

    public static Object BRICK_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.BRICKS); }
    public static Object field_150334_V() { return getOrCreate(net.minecraft.world.level.block.Blocks.BRICKS); }

    public static Object TNT() { return getOrCreate(net.minecraft.world.level.block.Blocks.TNT); }
    public static Object field_150330_W() { return getOrCreate(net.minecraft.world.level.block.Blocks.TNT); }

    public static Object BOOKSHELF() { return getOrCreate(net.minecraft.world.level.block.Blocks.BOOKSHELF); }
    public static Object field_150324_X() { return getOrCreate(net.minecraft.world.level.block.Blocks.BOOKSHELF); }

    public static Object MOSSY_COBBLESTONE() { return getOrCreate(net.minecraft.world.level.block.Blocks.MOSSY_COBBLESTONE); }
    public static Object field_150341_Y() { return getOrCreate(net.minecraft.world.level.block.Blocks.MOSSY_COBBLESTONE); }

    public static Object OBSIDIAN() { return getOrCreate(net.minecraft.world.level.block.Blocks.OBSIDIAN); }
    public static Object field_150343_Z() { return getOrCreate(net.minecraft.world.level.block.Blocks.OBSIDIAN); }

    public static Object TORCH() { return getOrCreate(net.minecraft.world.level.block.Blocks.TORCH); }
    public static Object field_150478_aa() { return getOrCreate(net.minecraft.world.level.block.Blocks.TORCH); }

    public static Object FIRE() { return getOrCreate(net.minecraft.world.level.block.Blocks.FIRE); }
    public static Object field_150480_ab() { return getOrCreate(net.minecraft.world.level.block.Blocks.FIRE); }

    public static Object MOB_SPAWNER() { return getOrCreate(net.minecraft.world.level.block.Blocks.SPAWNER); }
    public static Object field_150474_ac() { return getOrCreate(net.minecraft.world.level.block.Blocks.SPAWNER); }

    public static Object OAK_STAIRS() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_STAIRS); }
    public static Object field_150476_ad() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_STAIRS); }

    public static Object CHEST() { return getOrCreate(net.minecraft.world.level.block.Blocks.CHEST); }
    public static Object field_150486_ae() { return getOrCreate(net.minecraft.world.level.block.Blocks.CHEST); }

    public static Object REDSTONE_WIRE() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_WIRE); }
    public static Object field_150488_af() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_WIRE); }

    public static Object DIAMOND_ORE() { return getOrCreate(net.minecraft.world.level.block.Blocks.DIAMOND_ORE); }
    public static Object field_150482_ag() { return getOrCreate(net.minecraft.world.level.block.Blocks.DIAMOND_ORE); }

    public static Object DIAMOND_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.DIAMOND_BLOCK); }
    public static Object field_150484_ah() { return getOrCreate(net.minecraft.world.level.block.Blocks.DIAMOND_BLOCK); }

    public static Object CRAFTING_TABLE() { return getOrCreate(net.minecraft.world.level.block.Blocks.CRAFTING_TABLE); }
    public static Object field_150462_ai() { return getOrCreate(net.minecraft.world.level.block.Blocks.CRAFTING_TABLE); }

    public static Object WHEAT() { return getOrCreate(net.minecraft.world.level.block.Blocks.WHEAT); }
    public static Object field_150464_aj() { return getOrCreate(net.minecraft.world.level.block.Blocks.WHEAT); }

    public static Object FARMLAND() { return getOrCreate(net.minecraft.world.level.block.Blocks.FARMLAND); }
    public static Object field_150460_ak() { return getOrCreate(net.minecraft.world.level.block.Blocks.FARMLAND); }

    public static Object FURNACE() { return getOrCreate(net.minecraft.world.level.block.Blocks.FURNACE); }
    public static Object field_150461_al() { return getOrCreate(net.minecraft.world.level.block.Blocks.FURNACE); }

    public static Object LIT_FURNACE() { return getOrCreate(net.minecraft.world.level.block.Blocks.FURNACE); }
    public static Object field_150470_am() { return getOrCreate(net.minecraft.world.level.block.Blocks.FURNACE); }

    public static Object STANDING_SIGN() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_SIGN); }
    public static Object field_150472_an() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_SIGN); }

    public static Object OAK_DOOR() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_DOOR); }
    public static Object field_150466_ao() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_DOOR); }

    public static Object LADDER() { return getOrCreate(net.minecraft.world.level.block.Blocks.LADDER); }
    public static Object field_150468_ap() { return getOrCreate(net.minecraft.world.level.block.Blocks.LADDER); }

    public static Object RAIL() { return getOrCreate(net.minecraft.world.level.block.Blocks.RAIL); }
    public static Object field_150409_aq() { return getOrCreate(net.minecraft.world.level.block.Blocks.RAIL); }

    public static Object STONE_STAIRS() { return getOrCreate(net.minecraft.world.level.block.Blocks.COBBLESTONE_STAIRS); }
    public static Object field_150411_ar() { return getOrCreate(net.minecraft.world.level.block.Blocks.COBBLESTONE_STAIRS); }

    public static Object WALL_SIGN() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_WALL_SIGN); }
    public static Object field_150444_as() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_WALL_SIGN); }

    public static Object LEVER() { return getOrCreate(net.minecraft.world.level.block.Blocks.LEVER); }
    public static Object field_150442_at() { return getOrCreate(net.minecraft.world.level.block.Blocks.LEVER); }

    public static Object STONE_PRESSURE_PLATE() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_PRESSURE_PLATE); }
    public static Object field_150443_au() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_PRESSURE_PLATE); }

    public static Object IRON_DOOR() { return getOrCreate(net.minecraft.world.level.block.Blocks.IRON_DOOR); }
    public static Object field_150440_av() { return getOrCreate(net.minecraft.world.level.block.Blocks.IRON_DOOR); }

    public static Object WOODEN_PRESSURE_PLATE() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_PRESSURE_PLATE); }
    public static Object field_150441_aw() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_PRESSURE_PLATE); }

    public static Object REDSTONE_ORE() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_ORE); }
    public static Object field_150450_ax() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_ORE); }

    public static Object LIT_REDSTONE_ORE() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_ORE); }
    public static Object field_150449_ay() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_ORE); }

    public static Object UNLIT_REDSTONE_TORCH() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_WALL_TORCH); }
    public static Object field_150447_az() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_WALL_TORCH); }

    public static Object REDSTONE_TORCH() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_TORCH); }
    public static Object field_150448_A() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_TORCH); }

    public static Object STONE_BUTTON() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_BUTTON); }
    public static Object field_150445_B() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_BUTTON); }

    public static Object SNOW_LAYER() { return getOrCreate(net.minecraft.world.level.block.Blocks.SNOW); }
    public static Object field_150446_C() { return getOrCreate(net.minecraft.world.level.block.Blocks.SNOW); }

    public static Object ICE() { return getOrCreate(net.minecraft.world.level.block.Blocks.ICE); }
    public static Object field_150432_D() { return getOrCreate(net.minecraft.world.level.block.Blocks.ICE); }

    public static Object SNOW() { return getOrCreate(net.minecraft.world.level.block.Blocks.SNOW_BLOCK); }
    public static Object field_150433_E() { return getOrCreate(net.minecraft.world.level.block.Blocks.SNOW_BLOCK); }

    public static Object CACTUS() { return getOrCreate(net.minecraft.world.level.block.Blocks.CACTUS); }
    public static Object field_150434_F() { return getOrCreate(net.minecraft.world.level.block.Blocks.CACTUS); }

    public static Object CLAY() { return getOrCreate(net.minecraft.world.level.block.Blocks.CLAY); }
    public static Object field_150435_G() { return getOrCreate(net.minecraft.world.level.block.Blocks.CLAY); }

    public static Object REEDS() { return getOrCreate(net.minecraft.world.level.block.Blocks.SUGAR_CANE); }
    public static Object field_150436_H() { return getOrCreate(net.minecraft.world.level.block.Blocks.SUGAR_CANE); }

    public static Object JUKEBOX() { return getOrCreate(net.minecraft.world.level.block.Blocks.JUKEBOX); }
    public static Object field_150437_I() { return getOrCreate(net.minecraft.world.level.block.Blocks.JUKEBOX); }

    public static Object OAK_FENCE() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_FENCE); }
    public static Object field_150422_J() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_FENCE); }

    public static Object PUMPKIN() { return getOrCreate(net.minecraft.world.level.block.Blocks.PUMPKIN); }
    public static Object field_150423_K() { return getOrCreate(net.minecraft.world.level.block.Blocks.PUMPKIN); }

    public static Object NETHERRACK() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHERRACK); }
    public static Object field_150424_L() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHERRACK); }

    public static Object SOUL_SAND() { return getOrCreate(net.minecraft.world.level.block.Blocks.SOUL_SAND); }
    public static Object field_150425_M() { return getOrCreate(net.minecraft.world.level.block.Blocks.SOUL_SAND); }

    public static Object GLOWSTONE() { return getOrCreate(net.minecraft.world.level.block.Blocks.GLOWSTONE); }
    public static Object field_150426_N() { return getOrCreate(net.minecraft.world.level.block.Blocks.GLOWSTONE); }

    public static Object PORTAL() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_PORTAL); }
    public static Object field_150427_O() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_PORTAL); }

    public static Object LIT_PUMPKIN() { return getOrCreate(net.minecraft.world.level.block.Blocks.JACK_O_LANTERN); }
    public static Object field_150428_P() { return getOrCreate(net.minecraft.world.level.block.Blocks.JACK_O_LANTERN); }

    public static Object CAKE() { return getOrCreate(net.minecraft.world.level.block.Blocks.CAKE); }
    public static Object field_150421_Q() { return getOrCreate(net.minecraft.world.level.block.Blocks.CAKE); }

    public static Object UNPOWERED_REPEATER() { return getOrCreate(net.minecraft.world.level.block.Blocks.REPEATER); }
    public static Object field_150413_R() { return getOrCreate(net.minecraft.world.level.block.Blocks.REPEATER); }

    public static Object POWERED_REPEATER() { return getOrCreate(net.minecraft.world.level.block.Blocks.REPEATER); }
    public static Object field_150412_S() { return getOrCreate(net.minecraft.world.level.block.Blocks.REPEATER); }

    public static Object TRAPDOOR() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_TRAPDOOR); }
    public static Object field_150415_T() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_TRAPDOOR); }

    public static Object MONSTER_EGG() { return getOrCreate(net.minecraft.world.level.block.Blocks.INFESTED_STONE); }
    public static Object field_150414_U() { return getOrCreate(net.minecraft.world.level.block.Blocks.INFESTED_STONE); }

    public static Object STONEBRICK() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_BRICKS); }
    public static Object field_150417_V() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_BRICKS); }

    public static Object BROWN_MUSHROOM_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.BROWN_MUSHROOM_BLOCK); }
    public static Object field_150416_W() { return getOrCreate(net.minecraft.world.level.block.Blocks.BROWN_MUSHROOM_BLOCK); }

    public static Object RED_MUSHROOM_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.RED_MUSHROOM_BLOCK); }
    public static Object field_150419_X() { return getOrCreate(net.minecraft.world.level.block.Blocks.RED_MUSHROOM_BLOCK); }

    public static Object IRON_BARS() { return getOrCreate(net.minecraft.world.level.block.Blocks.IRON_BARS); }
    public static Object field_150418_Y() { return getOrCreate(net.minecraft.world.level.block.Blocks.IRON_BARS); }

    public static Object GLASS_PANE() { return getOrCreate(net.minecraft.world.level.block.Blocks.GLASS_PANE); }
    public static Object field_150420_Z() { return getOrCreate(net.minecraft.world.level.block.Blocks.GLASS_PANE); }

    public static Object MELON_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.MELON); }
    public static Object field_150394_aa() { return getOrCreate(net.minecraft.world.level.block.Blocks.MELON); }

    public static Object PUMPKIN_STEM() { return getOrCreate(net.minecraft.world.level.block.Blocks.PUMPKIN_STEM); }
    public static Object field_150393_ab() { return getOrCreate(net.minecraft.world.level.block.Blocks.PUMPKIN_STEM); }

    public static Object MELON_STEM() { return getOrCreate(net.minecraft.world.level.block.Blocks.MELON_STEM); }
    public static Object field_150396_ac() { return getOrCreate(net.minecraft.world.level.block.Blocks.MELON_STEM); }

    public static Object VINE() { return getOrCreate(net.minecraft.world.level.block.Blocks.VINE); }
    public static Object field_150395_ad() { return getOrCreate(net.minecraft.world.level.block.Blocks.VINE); }

    public static Object FENCE_GATE() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_FENCE_GATE); }
    public static Object field_150398_ae() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_FENCE_GATE); }

    public static Object BRICK_STAIRS() { return getOrCreate(net.minecraft.world.level.block.Blocks.BRICK_STAIRS); }
    public static Object field_150397_af() { return getOrCreate(net.minecraft.world.level.block.Blocks.BRICK_STAIRS); }

    public static Object STONE_BRICK_STAIRS() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_BRICK_STAIRS); }
    public static Object field_150399_ag() { return getOrCreate(net.minecraft.world.level.block.Blocks.STONE_BRICK_STAIRS); }

    public static Object MYCELIUM() { return getOrCreate(net.minecraft.world.level.block.Blocks.MYCELIUM); }
    public static Object field_150391_ah() { return getOrCreate(net.minecraft.world.level.block.Blocks.MYCELIUM); }

    public static Object WATERLILY() { return getOrCreate(net.minecraft.world.level.block.Blocks.LILY_PAD); }
    public static Object field_150392_ai() { return getOrCreate(net.minecraft.world.level.block.Blocks.LILY_PAD); }

    public static Object NETHER_BRICK() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_BRICKS); }
    public static Object field_150385_aj() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_BRICKS); }

    public static Object NETHER_BRICK_FENCE() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_BRICK_FENCE); }
    public static Object field_150386_ak() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_BRICK_FENCE); }

    public static Object NETHER_BRICK_STAIRS() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_BRICK_STAIRS); }
    public static Object field_150387_al() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_BRICK_STAIRS); }

    public static Object NETHER_WART() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_WART); }
    public static Object field_150388_am() { return getOrCreate(net.minecraft.world.level.block.Blocks.NETHER_WART); }

    public static Object ENCHANTING_TABLE() { return getOrCreate(net.minecraft.world.level.block.Blocks.ENCHANTING_TABLE); }
    public static Object field_150381_an() { return getOrCreate(net.minecraft.world.level.block.Blocks.ENCHANTING_TABLE); }

    public static Object BREWING_STAND() { return getOrCreate(net.minecraft.world.level.block.Blocks.BREWING_STAND); }
    public static Object field_150382_ao() { return getOrCreate(net.minecraft.world.level.block.Blocks.BREWING_STAND); }

    public static Object CAULDRON() { return getOrCreate(net.minecraft.world.level.block.Blocks.CAULDRON); }
    public static Object field_150383_ap() { return getOrCreate(net.minecraft.world.level.block.Blocks.CAULDRON); }

    public static Object END_PORTAL() { return getOrCreate(net.minecraft.world.level.block.Blocks.END_PORTAL); }
    public static Object field_150384_aq() { return getOrCreate(net.minecraft.world.level.block.Blocks.END_PORTAL); }

    public static Object END_PORTAL_FRAME() { return getOrCreate(net.minecraft.world.level.block.Blocks.END_PORTAL_FRAME); }
    public static Object field_150379_ar() { return getOrCreate(net.minecraft.world.level.block.Blocks.END_PORTAL_FRAME); }

    public static Object END_STONE() { return getOrCreate(net.minecraft.world.level.block.Blocks.END_STONE); }
    public static Object field_150380_as() { return getOrCreate(net.minecraft.world.level.block.Blocks.END_STONE); }

    public static Object DRAGON_EGG() { return getOrCreate(net.minecraft.world.level.block.Blocks.DRAGON_EGG); }
    public static Object field_150404_at() { return getOrCreate(net.minecraft.world.level.block.Blocks.DRAGON_EGG); }

    public static Object REDSTONE_LAMP() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_LAMP); }
    public static Object field_150401_au() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_LAMP); }

    public static Object LIT_REDSTONE_LAMP() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_LAMP); }
    public static Object field_150402_av() { return getOrCreate(net.minecraft.world.level.block.Blocks.REDSTONE_LAMP); }

    public static Object DOUBLE_WOODEN_SLAB() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_SLAB); }
    public static Object field_150403_aw() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_SLAB); }

    public static Object WOODEN_SLAB() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_SLAB); }
    public static Object field_150400_ax() { return getOrCreate(net.minecraft.world.level.block.Blocks.OAK_SLAB); }

    public static Object COCOA() { return getOrCreate(net.minecraft.world.level.block.Blocks.COCOA); }
    public static Object field_150407_ay() { return getOrCreate(net.minecraft.world.level.block.Blocks.COCOA); }

    public static Object SANDSTONE_STAIRS() { return getOrCreate(net.minecraft.world.level.block.Blocks.SANDSTONE_STAIRS); }
    public static Object field_150408_az() { return getOrCreate(net.minecraft.world.level.block.Blocks.SANDSTONE_STAIRS); }

    public static Object EMERALD_ORE() { return getOrCreate(net.minecraft.world.level.block.Blocks.EMERALD_ORE); }
    public static Object field_150405_aA() { return getOrCreate(net.minecraft.world.level.block.Blocks.EMERALD_ORE); }

    public static Object ENDER_CHEST() { return getOrCreate(net.minecraft.world.level.block.Blocks.ENDER_CHEST); }
    public static Object field_150406_aB() { return getOrCreate(net.minecraft.world.level.block.Blocks.ENDER_CHEST); }

    public static Object TRIPWIRE_HOOK() { return getOrCreate(net.minecraft.world.level.block.Blocks.TRIPWIRE_HOOK); }
    public static Object field_150511_aC() { return getOrCreate(net.minecraft.world.level.block.Blocks.TRIPWIRE_HOOK); }

    public static Object TRIPWIRE() { return getOrCreate(net.minecraft.world.level.block.Blocks.TRIPWIRE); }
    public static Object field_150512_aD() { return getOrCreate(net.minecraft.world.level.block.Blocks.TRIPWIRE); }

    public static Object EMERALD_BLOCK() { return getOrCreate(net.minecraft.world.level.block.Blocks.EMERALD_BLOCK); }
    public static Object field_150513_aE() { return getOrCreate(net.minecraft.world.level.block.Blocks.EMERALD_BLOCK); }

    public static Object SPRUCE_STAIRS() { return getOrCreate(net.minecraft.world.level.block.Blocks.SPRUCE_STAIRS); }
    public static Object field_150509_aF() { return getOrCreate(net.minecraft.world.level.block.Blocks.SPRUCE_STAIRS); }
}