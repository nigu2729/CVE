package com.crossversionenabler.compat.wrapper;

import com.crossversionenabler.compat.adapter.LegacyItem;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ItemsWrapper {

    private static final Map<net.minecraft.world.item.Item, LegacyItem> CACHE = new ConcurrentHashMap<>();

    private static LegacyItem getOrCreate(net.minecraft.world.item.Item vanillaItem) {
        return CACHE.computeIfAbsent(vanillaItem, b -> new LegacyItem());
    }

    public static Object AIR() { return getOrCreate(net.minecraft.world.item.Items.AIR); }
    public static Object field_190931_a() { return getOrCreate(net.minecraft.world.item.Items.AIR); }

    public static Object IRON_SHOVEL() { return getOrCreate(net.minecraft.world.item.Items.IRON_SHOVEL); }
    public static Object field_151036_c() { return getOrCreate(net.minecraft.world.item.Items.IRON_SHOVEL); }

    public static Object IRON_PICKAXE() { return getOrCreate(net.minecraft.world.item.Items.IRON_PICKAXE); }
    public static Object field_151035_d() { return getOrCreate(net.minecraft.world.item.Items.IRON_PICKAXE); }

    public static Object IRON_AXE() { return getOrCreate(net.minecraft.world.item.Items.IRON_AXE); }
    public static Object field_151039_o() { return getOrCreate(net.minecraft.world.item.Items.IRON_AXE); }

    public static Object FLINT_AND_STEEL() { return getOrCreate(net.minecraft.world.item.Items.FLINT_AND_STEEL); }
    public static Object field_151033_f() { return getOrCreate(net.minecraft.world.item.Items.FLINT_AND_STEEL); }

    public static Object APPLE() { return getOrCreate(net.minecraft.world.item.Items.APPLE); }
    public static Object field_151034_g() { return getOrCreate(net.minecraft.world.item.Items.APPLE); }

    public static Object BOW() { return getOrCreate(net.minecraft.world.item.Items.BOW); }
    public static Object field_151031_f() { return getOrCreate(net.minecraft.world.item.Items.BOW); }

    public static Object ARROW() { return getOrCreate(net.minecraft.world.item.Items.ARROW); }
    public static Object field_151032_g() { return getOrCreate(net.minecraft.world.item.Items.ARROW); }

    public static Object COAL() { return getOrCreate(net.minecraft.world.item.Items.COAL); }
    public static Object field_151044_h() { return getOrCreate(net.minecraft.world.item.Items.COAL); }

    public static Object DIAMOND() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND); }
    public static Object field_151045_i() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND); }

    public static Object IRON_INGOT() { return getOrCreate(net.minecraft.world.item.Items.IRON_INGOT); }
    public static Object field_151042_j() { return getOrCreate(net.minecraft.world.item.Items.IRON_INGOT); }

    public static Object GOLD_INGOT() { return getOrCreate(net.minecraft.world.item.Items.GOLD_INGOT); }
    public static Object field_151043_k() { return getOrCreate(net.minecraft.world.item.Items.GOLD_INGOT); }

    public static Object IRON_SWORD() { return getOrCreate(net.minecraft.world.item.Items.IRON_SWORD); }
    public static Object field_151040_l() { return getOrCreate(net.minecraft.world.item.Items.IRON_SWORD); }

    public static Object WOODEN_SWORD() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_SWORD); }
    public static Object field_151041_m() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_SWORD); }

    public static Object WOODEN_SHOVEL() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_SHOVEL); }
    public static Object field_151049_n() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_SHOVEL); }

    public static Object WOODEN_PICKAXE() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_PICKAXE); }
    public static Object field_151048_o() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_PICKAXE); }

    public static Object WOODEN_AXE() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_AXE); }
    public static Object field_151053_p() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_AXE); }

    public static Object STONE_SWORD() { return getOrCreate(net.minecraft.world.item.Items.STONE_SWORD); }
    public static Object field_151052_q() { return getOrCreate(net.minecraft.world.item.Items.STONE_SWORD); }

    public static Object STONE_SHOVEL() { return getOrCreate(net.minecraft.world.item.Items.STONE_SHOVEL); }
    public static Object field_151051_r() { return getOrCreate(net.minecraft.world.item.Items.STONE_SHOVEL); }

    public static Object STONE_PICKAXE() { return getOrCreate(net.minecraft.world.item.Items.STONE_PICKAXE); }
    public static Object field_151050_s() { return getOrCreate(net.minecraft.world.item.Items.STONE_PICKAXE); }

    public static Object STONE_AXE() { return getOrCreate(net.minecraft.world.item.Items.STONE_AXE); }
    public static Object field_151057_t() { return getOrCreate(net.minecraft.world.item.Items.STONE_AXE); }

    public static Object DIAMOND_SWORD() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_SWORD); }
    public static Object field_151056_u() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_SWORD); }

    public static Object DIAMOND_SHOVEL() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_SHOVEL); }
    public static Object field_151055_v() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_SHOVEL); }

    public static Object DIAMOND_PICKAXE() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_PICKAXE); }
    public static Object field_151054_w() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_PICKAXE); }

    public static Object DIAMOND_AXE() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_AXE); }
    public static Object field_151061_x() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_AXE); }

    public static Object STICK() { return getOrCreate(net.minecraft.world.item.Items.STICK); }
    public static Object field_151055_y() { return getOrCreate(net.minecraft.world.item.Items.STICK); }

    public static Object BOWL() { return getOrCreate(net.minecraft.world.item.Items.BOWL); }
    public static Object field_151054_z() { return getOrCreate(net.minecraft.world.item.Items.BOWL); }

    public static Object MUSHROOM_STEW() { return getOrCreate(net.minecraft.world.item.Items.MUSHROOM_STEW); }
    public static Object field_151060_A() { return getOrCreate(net.minecraft.world.item.Items.MUSHROOM_STEW); }

    public static Object GOLDEN_SWORD() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_SWORD); }
    public static Object field_151059_B() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_SWORD); }

    public static Object GOLDEN_SHOVEL() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_SHOVEL); }
    public static Object field_151058_C() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_SHOVEL); }

    public static Object GOLDEN_PICKAXE() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_PICKAXE); }
    public static Object field_151065_D() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_PICKAXE); }

    public static Object GOLDEN_AXE() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_AXE); }
    public static Object field_151064_E() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_AXE); }

    public static Object STRING() { return getOrCreate(net.minecraft.world.item.Items.STRING); }
    public static Object field_151063_F() { return getOrCreate(net.minecraft.world.item.Items.STRING); }

    public static Object FEATHER() { return getOrCreate(net.minecraft.world.item.Items.FEATHER); }
    public static Object field_151062_G() { return getOrCreate(net.minecraft.world.item.Items.FEATHER); }

    public static Object GUNPOWDER() { return getOrCreate(net.minecraft.world.item.Items.GUNPOWDER); }
    public static Object field_151069_H() { return getOrCreate(net.minecraft.world.item.Items.GUNPOWDER); }

    public static Object WOODEN_HOE() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_HOE); }
    public static Object field_151068_I() { return getOrCreate(net.minecraft.world.item.Items.WOODEN_HOE); }

    public static Object STONE_HOE() { return getOrCreate(net.minecraft.world.item.Items.STONE_HOE); }
    public static Object field_151067_J() { return getOrCreate(net.minecraft.world.item.Items.STONE_HOE); }

    public static Object IRON_HOE() { return getOrCreate(net.minecraft.world.item.Items.IRON_HOE); }
    public static Object field_151066_K() { return getOrCreate(net.minecraft.world.item.Items.IRON_HOE); }

    public static Object DIAMOND_HOE() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_HOE); }
    public static Object field_151073_L() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_HOE); }

    public static Object GOLDEN_HOE() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_HOE); }
    public static Object field_151072_M() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_HOE); }

    public static Object WHEAT_SEEDS() { return getOrCreate(net.minecraft.world.item.Items.WHEAT_SEEDS); }
    public static Object field_151071_N() { return getOrCreate(net.minecraft.world.item.Items.WHEAT_SEEDS); }

    public static Object WHEAT() { return getOrCreate(net.minecraft.world.item.Items.WHEAT); }
    public static Object field_151014_N() { return getOrCreate(net.minecraft.world.item.Items.WHEAT); }

    public static Object BREAD() { return getOrCreate(net.minecraft.world.item.Items.BREAD); }
    public static Object field_151025_g() { return getOrCreate(net.minecraft.world.item.Items.BREAD); }

    public static Object LEATHER_HELMET() { return getOrCreate(net.minecraft.world.item.Items.LEATHER_HELMET); }
    public static Object field_151024_h() { return getOrCreate(net.minecraft.world.item.Items.LEATHER_HELMET); }

    public static Object LEATHER_CHESTPLATE() { return getOrCreate(net.minecraft.world.item.Items.LEATHER_CHESTPLATE); }
    public static Object field_151027_i() { return getOrCreate(net.minecraft.world.item.Items.LEATHER_CHESTPLATE); }

    public static Object LEATHER_LEGGINGS() { return getOrCreate(net.minecraft.world.item.Items.LEATHER_LEGGINGS); }
    public static Object field_151026_j() { return getOrCreate(net.minecraft.world.item.Items.LEATHER_LEGGINGS); }

    public static Object LEATHER_BOOTS() { return getOrCreate(net.minecraft.world.item.Items.LEATHER_BOOTS); }
    public static Object field_151021_k() { return getOrCreate(net.minecraft.world.item.Items.LEATHER_BOOTS); }

    public static Object CHAINMAIL_HELMET() { return getOrCreate(net.minecraft.world.item.Items.CHAINMAIL_HELMET); }
    public static Object field_151020_l() { return getOrCreate(net.minecraft.world.item.Items.CHAINMAIL_HELMET); }

    public static Object CHAINMAIL_CHESTPLATE() { return getOrCreate(net.minecraft.world.item.Items.CHAINMAIL_CHESTPLATE); }
    public static Object field_151023_m() { return getOrCreate(net.minecraft.world.item.Items.CHAINMAIL_CHESTPLATE); }

    public static Object CHAINMAIL_LEGGINGS() { return getOrCreate(net.minecraft.world.item.Items.CHAINMAIL_LEGGINGS); }
    public static Object field_151022_n() { return getOrCreate(net.minecraft.world.item.Items.CHAINMAIL_LEGGINGS); }

    public static Object CHAINMAIL_BOOTS() { return getOrCreate(net.minecraft.world.item.Items.CHAINMAIL_BOOTS); }
    public static Object field_151017_o() { return getOrCreate(net.minecraft.world.item.Items.CHAINMAIL_BOOTS); }

    public static Object IRON_HELMET() { return getOrCreate(net.minecraft.world.item.Items.IRON_HELMET); }
    public static Object field_151016_p() { return getOrCreate(net.minecraft.world.item.Items.IRON_HELMET); }

    public static Object IRON_CHESTPLATE() { return getOrCreate(net.minecraft.world.item.Items.IRON_CHESTPLATE); }
    public static Object field_151019_q() { return getOrCreate(net.minecraft.world.item.Items.IRON_CHESTPLATE); }

    public static Object IRON_LEGGINGS() { return getOrCreate(net.minecraft.world.item.Items.IRON_LEGGINGS); }
    public static Object field_151018_r() { return getOrCreate(net.minecraft.world.item.Items.IRON_LEGGINGS); }

    public static Object IRON_BOOTS() { return getOrCreate(net.minecraft.world.item.Items.IRON_BOOTS); }
    public static Object field_151013_s() { return getOrCreate(net.minecraft.world.item.Items.IRON_BOOTS); }

    public static Object DIAMOND_HELMET() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_HELMET); }
    public static Object field_151012_t() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_HELMET); }

    public static Object DIAMOND_CHESTPLATE() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_CHESTPLATE); }
    public static Object field_151015_u() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_CHESTPLATE); }

    public static Object DIAMOND_LEGGINGS() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_LEGGINGS); }
    public static Object field_151011_v() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_LEGGINGS); }

    public static Object DIAMOND_BOOTS() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_BOOTS); }
    public static Object field_151010_w() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_BOOTS); }

    public static Object GOLDEN_HELMET() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_HELMET); }
    public static Object field_151005_x() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_HELMET); }

    public static Object GOLDEN_CHESTPLATE() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_CHESTPLATE); }
    public static Object field_151006_y() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_CHESTPLATE); }

    public static Object GOLDEN_LEGGINGS() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_LEGGINGS); }
    public static Object field_151003_z() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_LEGGINGS); }

    public static Object GOLDEN_BOOTS() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_BOOTS); }
    public static Object field_151004_A() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_BOOTS); }

    public static Object FLINT() { return getOrCreate(net.minecraft.world.item.Items.FLINT); }
    public static Object field_151002_B() { return getOrCreate(net.minecraft.world.item.Items.FLINT); }

    public static Object PORKCHOP() { return getOrCreate(net.minecraft.world.item.Items.PORKCHOP); }
    public static Object field_151001_C() { return getOrCreate(net.minecraft.world.item.Items.PORKCHOP); }

    public static Object COOKED_PORKCHOP() { return getOrCreate(net.minecraft.world.item.Items.COOKED_PORKCHOP); }
    public static Object field_151000_D() { return getOrCreate(net.minecraft.world.item.Items.COOKED_PORKCHOP); }

    public static Object PAINTING() { return getOrCreate(net.minecraft.world.item.Items.PAINTING); }
    public static Object field_151009_E() { return getOrCreate(net.minecraft.world.item.Items.PAINTING); }

    public static Object GOLDEN_APPLE() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_APPLE); }
    public static Object field_151008_F() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_APPLE); }

    public static Object SIGN() { return getOrCreate(net.minecraft.world.item.Items.OAK_SIGN); }
    public static Object field_151007_G() { return getOrCreate(net.minecraft.world.item.Items.OAK_SIGN); }

    public static Object OAK_DOOR() { return getOrCreate(net.minecraft.world.item.Items.OAK_DOOR); }
    public static Object field_151135_H() { return getOrCreate(net.minecraft.world.item.Items.OAK_DOOR); }

    public static Object BUCKET() { return getOrCreate(net.minecraft.world.item.Items.BUCKET); }
    public static Object field_151133_I() { return getOrCreate(net.minecraft.world.item.Items.BUCKET); }

    public static Object WATER_BUCKET() { return getOrCreate(net.minecraft.world.item.Items.WATER_BUCKET); }
    public static Object field_151132_J() { return getOrCreate(net.minecraft.world.item.Items.WATER_BUCKET); }

    public static Object LAVA_BUCKET() { return getOrCreate(net.minecraft.world.item.Items.LAVA_BUCKET); }
    public static Object field_151131_K() { return getOrCreate(net.minecraft.world.item.Items.LAVA_BUCKET); }

    public static Object MINECART() { return getOrCreate(net.minecraft.world.item.Items.MINECART); }
    public static Object field_151134_L() { return getOrCreate(net.minecraft.world.item.Items.MINECART); }

    public static Object SADDLE() { return getOrCreate(net.minecraft.world.item.Items.SADDLE); }
    public static Object field_151139_M() { return getOrCreate(net.minecraft.world.item.Items.SADDLE); }

    public static Object IRON_DOOR() { return getOrCreate(net.minecraft.world.item.Items.IRON_DOOR); }
    public static Object field_151138_N() { return getOrCreate(net.minecraft.world.item.Items.IRON_DOOR); }

    public static Object REDSTONE() { return getOrCreate(net.minecraft.world.item.Items.REDSTONE); }
    public static Object field_151137_O() { return getOrCreate(net.minecraft.world.item.Items.REDSTONE); }

    public static Object SNOWBALL() { return getOrCreate(net.minecraft.world.item.Items.SNOWBALL); }
    public static Object field_151136_P() { return getOrCreate(net.minecraft.world.item.Items.SNOWBALL); }

    public static Object BOAT() { return getOrCreate(net.minecraft.world.item.Items.OAK_BOAT); }
    public static Object field_151143_Q() { return getOrCreate(net.minecraft.world.item.Items.OAK_BOAT); }

    public static Object LEATHER() { return getOrCreate(net.minecraft.world.item.Items.LEATHER); }
    public static Object field_151142_R() { return getOrCreate(net.minecraft.world.item.Items.LEATHER); }

    public static Object MILK_BUCKET() { return getOrCreate(net.minecraft.world.item.Items.MILK_BUCKET); }
    public static Object field_151141_S() { return getOrCreate(net.minecraft.world.item.Items.MILK_BUCKET); }

    public static Object BRICK() { return getOrCreate(net.minecraft.world.item.Items.BRICK); }
    public static Object field_151140_T() { return getOrCreate(net.minecraft.world.item.Items.BRICK); }

    public static Object CLAY_BALL() { return getOrCreate(net.minecraft.world.item.Items.CLAY_BALL); }
    public static Object field_151147_U() { return getOrCreate(net.minecraft.world.item.Items.CLAY_BALL); }

    public static Object REEDS() { return getOrCreate(net.minecraft.world.item.Items.SUGAR_CANE); }
    public static Object field_151146_V() { return getOrCreate(net.minecraft.world.item.Items.SUGAR_CANE); }

    public static Object PAPER() { return getOrCreate(net.minecraft.world.item.Items.PAPER); }
    public static Object field_151145_W() { return getOrCreate(net.minecraft.world.item.Items.PAPER); }

    public static Object BOOK() { return getOrCreate(net.minecraft.world.item.Items.BOOK); }
    public static Object field_151121_aF() { return getOrCreate(net.minecraft.world.item.Items.BOOK); }

    public static Object SLIME_BALL() { return getOrCreate(net.minecraft.world.item.Items.SLIME_BALL); }
    public static Object field_151123_aG() { return getOrCreate(net.minecraft.world.item.Items.SLIME_BALL); }

    public static Object CHEST_MINECART() { return getOrCreate(net.minecraft.world.item.Items.CHEST_MINECART); }
    public static Object field_151122_aH() { return getOrCreate(net.minecraft.world.item.Items.CHEST_MINECART); }

    public static Object FURNACE_MINECART() { return getOrCreate(net.minecraft.world.item.Items.FURNACE_MINECART); }
    public static Object field_151125_aI() { return getOrCreate(net.minecraft.world.item.Items.FURNACE_MINECART); }

    public static Object EGG() { return getOrCreate(net.minecraft.world.item.Items.EGG); }
    public static Object field_151124_aJ() { return getOrCreate(net.minecraft.world.item.Items.EGG); }

    public static Object COMPASS() { return getOrCreate(net.minecraft.world.item.Items.COMPASS); }
    public static Object field_151111_aK() { return getOrCreate(net.minecraft.world.item.Items.COMPASS); }

    public static Object FISHING_ROD() { return getOrCreate(net.minecraft.world.item.Items.FISHING_ROD); }
    public static Object field_151112_aL() { return getOrCreate(net.minecraft.world.item.Items.FISHING_ROD); }

    public static Object CLOCK() { return getOrCreate(net.minecraft.world.item.Items.CLOCK); }
    public static Object field_151113_aM() { return getOrCreate(net.minecraft.world.item.Items.CLOCK); }

    public static Object GLOWSTONE_DUST() { return getOrCreate(net.minecraft.world.item.Items.GLOWSTONE_DUST); }
    public static Object field_151114_aN() { return getOrCreate(net.minecraft.world.item.Items.GLOWSTONE_DUST); }

    public static Object FISH() { return getOrCreate(net.minecraft.world.item.Items.COD); }
    public static Object field_151115_aO() { return getOrCreate(net.minecraft.world.item.Items.COD); }

    public static Object COOKED_FISH() { return getOrCreate(net.minecraft.world.item.Items.COOKED_COD); }
    public static Object field_151116_aP() { return getOrCreate(net.minecraft.world.item.Items.COOKED_COD); }

    public static Object DYE() { return getOrCreate(net.minecraft.world.item.Items.INK_SAC); }
    public static Object field_151100_aQ() { return getOrCreate(net.minecraft.world.item.Items.INK_SAC); }

    public static Object BONE() { return getOrCreate(net.minecraft.world.item.Items.BONE); }
    public static Object field_151101_aR() { return getOrCreate(net.minecraft.world.item.Items.BONE); }

    public static Object SUGAR() { return getOrCreate(net.minecraft.world.item.Items.SUGAR); }
    public static Object field_151102_aS() { return getOrCreate(net.minecraft.world.item.Items.SUGAR); }

    public static Object CAKE() { return getOrCreate(net.minecraft.world.item.Items.CAKE); }
    public static Object field_151103_aT() { return getOrCreate(net.minecraft.world.item.Items.CAKE); }

    public static Object BED() { return getOrCreate(net.minecraft.world.item.Items.RED_BED); }
    public static Object field_151104_aU() { return getOrCreate(net.minecraft.world.item.Items.RED_BED); }

    public static Object REPEATER() { return getOrCreate(net.minecraft.world.item.Items.REPEATER); }
    public static Object field_151105_aV() { return getOrCreate(net.minecraft.world.item.Items.REPEATER); }

    public static Object COOKIE() { return getOrCreate(net.minecraft.world.item.Items.COOKIE); }
    public static Object field_151106_aW() { return getOrCreate(net.minecraft.world.item.Items.COOKIE); }

    public static Object FILLED_MAP() { return getOrCreate(net.minecraft.world.item.Items.FILLED_MAP); }
    public static Object field_151107_aX() { return getOrCreate(net.minecraft.world.item.Items.FILLED_MAP); }

    public static Object SHEARS() { return getOrCreate(net.minecraft.world.item.Items.SHEARS); }
    public static Object field_151099_aY() { return getOrCreate(net.minecraft.world.item.Items.SHEARS); }

    public static Object MELON() { return getOrCreate(net.minecraft.world.item.Items.MELON_SLICE); }
    public static Object field_151098_aZ() { return getOrCreate(net.minecraft.world.item.Items.MELON_SLICE); }

    public static Object PUMPKIN_SEEDS() { return getOrCreate(net.minecraft.world.item.Items.PUMPKIN_SEEDS); }
    public static Object field_151108_ba() { return getOrCreate(net.minecraft.world.item.Items.PUMPKIN_SEEDS); }

    public static Object MELON_SEEDS() { return getOrCreate(net.minecraft.world.item.Items.MELON_SEEDS); }
    public static Object field_151109_bb() { return getOrCreate(net.minecraft.world.item.Items.MELON_SEEDS); }

    public static Object BEEF() { return getOrCreate(net.minecraft.world.item.Items.BEEF); }
    public static Object field_151110_bc() { return getOrCreate(net.minecraft.world.item.Items.BEEF); }

    public static Object COOKED_BEEF() { return getOrCreate(net.minecraft.world.item.Items.COOKED_BEEF); }
    public static Object field_151117_bd() { return getOrCreate(net.minecraft.world.item.Items.COOKED_BEEF); }

    public static Object CHICKEN() { return getOrCreate(net.minecraft.world.item.Items.CHICKEN); }
    public static Object field_151118_be() { return getOrCreate(net.minecraft.world.item.Items.CHICKEN); }

    public static Object COOKED_CHICKEN() { return getOrCreate(net.minecraft.world.item.Items.COOKED_CHICKEN); }
    public static Object field_151119_bf() { return getOrCreate(net.minecraft.world.item.Items.COOKED_CHICKEN); }

    public static Object Rotten_FLESH() { return getOrCreate(net.minecraft.world.item.Items.ROTTEN_FLESH); }
    public static Object field_151120_bg() { return getOrCreate(net.minecraft.world.item.Items.ROTTEN_FLESH); }

    public static Object ENDER_PEARL() { return getOrCreate(net.minecraft.world.item.Items.ENDER_PEARL); }
    public static Object field_151126_bh() { return getOrCreate(net.minecraft.world.item.Items.ENDER_PEARL); }

    public static Object BLAZE_ROD() { return getOrCreate(net.minecraft.world.item.Items.BLAZE_ROD); }
    public static Object field_151127_bi() { return getOrCreate(net.minecraft.world.item.Items.BLAZE_ROD); }

    public static Object GHAST_TEAR() { return getOrCreate(net.minecraft.world.item.Items.GHAST_TEAR); }
    public static Object field_151128_bj() { return getOrCreate(net.minecraft.world.item.Items.GHAST_TEAR); }

    public static Object GOLD_NUGGET() { return getOrCreate(net.minecraft.world.item.Items.GOLD_NUGGET); }
    public static Object field_151129_bk() { return getOrCreate(net.minecraft.world.item.Items.GOLD_NUGGET); }

    public static Object NETHER_WART() { return getOrCreate(net.minecraft.world.item.Items.NETHER_WART); }
    public static Object field_151130_bl() { return getOrCreate(net.minecraft.world.item.Items.NETHER_WART); }

    public static Object POTION() { return getOrCreate(net.minecraft.world.item.Items.POTION); }
    public static Object field_151068_bm() { return getOrCreate(net.minecraft.world.item.Items.POTION); }

    public static Object GLASS_BOTTLE() { return getOrCreate(net.minecraft.world.item.Items.GLASS_BOTTLE); }
    public static Object field_151069_bn() { return getOrCreate(net.minecraft.world.item.Items.GLASS_BOTTLE); }

    public static Object SPIDER_EYE() { return getOrCreate(net.minecraft.world.item.Items.SPIDER_EYE); }
    public static Object field_151070_bo() { return getOrCreate(net.minecraft.world.item.Items.SPIDER_EYE); }

    public static Object FERMENTED_SPIDER_EYE() { return getOrCreate(net.minecraft.world.item.Items.FERMENTED_SPIDER_EYE); }
    public static Object field_151071_bp() { return getOrCreate(net.minecraft.world.item.Items.FERMENTED_SPIDER_EYE); }

    public static Object BLAZE_POWDER() { return getOrCreate(net.minecraft.world.item.Items.BLAZE_POWDER); }
    public static Object field_151072_bq() { return getOrCreate(net.minecraft.world.item.Items.BLAZE_POWDER); }

    public static Object MAGMA_CREAM() { return getOrCreate(net.minecraft.world.item.Items.MAGMA_CREAM); }
    public static Object field_151073_br() { return getOrCreate(net.minecraft.world.item.Items.MAGMA_CREAM); }

    public static Object BREWING_STAND() { return getOrCreate(net.minecraft.world.item.Items.BREWING_STAND); }
    public static Object field_151074_bs() { return getOrCreate(net.minecraft.world.item.Items.BREWING_STAND); }

    public static Object CAULDRON() { return getOrCreate(net.minecraft.world.item.Items.CAULDRON); }
    public static Object field_151075_bt() { return getOrCreate(net.minecraft.world.item.Items.CAULDRON); }

    public static Object ENDER_EYE() { return getOrCreate(net.minecraft.world.item.Items.ENDER_EYE); }
    public static Object field_151076_bu() { return getOrCreate(net.minecraft.world.item.Items.ENDER_EYE); }

    public static Object SPECKLED_MELON() { return getOrCreate(net.minecraft.world.item.Items.GLISTERING_MELON_SLICE); }
    public static Object field_151077_bv() { return getOrCreate(net.minecraft.world.item.Items.GLISTERING_MELON_SLICE); }

    public static Object SPAWN_EGG() { return getOrCreate(net.minecraft.world.item.Items.PIG_SPAWN_EGG); }
    public static Object field_151061_bw() { return getOrCreate(net.minecraft.world.item.Items.PIG_SPAWN_EGG); }

    public static Object EXPERIENCE_BOTTLE() { return getOrCreate(net.minecraft.world.item.Items.EXPERIENCE_BOTTLE); }
    public static Object field_151062_bx() { return getOrCreate(net.minecraft.world.item.Items.EXPERIENCE_BOTTLE); }

    public static Object FIRE_CHARGE() { return getOrCreate(net.minecraft.world.item.Items.FIRE_CHARGE); }
    public static Object field_151063_by() { return getOrCreate(net.minecraft.world.item.Items.FIRE_CHARGE); }

    public static Object WRITABLE_BOOK() { return getOrCreate(net.minecraft.world.item.Items.WRITABLE_BOOK); }
    public static Object field_151064_bz() { return getOrCreate(net.minecraft.world.item.Items.WRITABLE_BOOK); }

    public static Object WRITTEN_BOOK() { return getOrCreate(net.minecraft.world.item.Items.WRITTEN_BOOK); }
    public static Object field_151164_bO() { return getOrCreate(net.minecraft.world.item.Items.WRITTEN_BOOK); }

    public static Object EMERALD() { return getOrCreate(net.minecraft.world.item.Items.EMERALD); }
    public static Object field_151165_bP() { return getOrCreate(net.minecraft.world.item.Items.EMERALD); }

    public static Object ITEM_FRAME() { return getOrCreate(net.minecraft.world.item.Items.ITEM_FRAME); }
    public static Object field_151166_bQ() { return getOrCreate(net.minecraft.world.item.Items.ITEM_FRAME); }

    public static Object FLOWER_POT() { return getOrCreate(net.minecraft.world.item.Items.FLOWER_POT); }
    public static Object field_151167_bR() { return getOrCreate(net.minecraft.world.item.Items.FLOWER_POT); }

    public static Object CARROT() { return getOrCreate(net.minecraft.world.item.Items.CARROT); }
    public static Object field_151168_bS() { return getOrCreate(net.minecraft.world.item.Items.CARROT); }

    public static Object POTATO() { return getOrCreate(net.minecraft.world.item.Items.POTATO); }
    public static Object field_151169_bT() { return getOrCreate(net.minecraft.world.item.Items.POTATO); }

    public static Object BAKED_POTATO() { return getOrCreate(net.minecraft.world.item.Items.BAKED_POTATO); }
    public static Object field_151170_bU() { return getOrCreate(net.minecraft.world.item.Items.BAKED_POTATO); }

    public static Object POISONOUS_POTATO() { return getOrCreate(net.minecraft.world.item.Items.POISONOUS_POTATO); }
    public static Object field_151171_bV() { return getOrCreate(net.minecraft.world.item.Items.POISONOUS_POTATO); }

    public static Object MAP() { return getOrCreate(net.minecraft.world.item.Items.MAP); }
    public static Object field_151172_bW() { return getOrCreate(net.minecraft.world.item.Items.MAP); }

    public static Object GOLDEN_CARROT() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_CARROT); }
    public static Object field_151173_bX() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_CARROT); }

    public static Object NETHER_STAR() { return getOrCreate(net.minecraft.world.item.Items.NETHER_STAR); }
    public static Object field_151174_bY() { return getOrCreate(net.minecraft.world.item.Items.NETHER_STAR); }

    public static Object NETHERBRICK() { return getOrCreate(net.minecraft.world.item.Items.NETHER_BRICK); }
    public static Object field_151175_bZ() { return getOrCreate(net.minecraft.world.item.Items.NETHER_BRICK); }

    public static Object QUARTZ() { return getOrCreate(net.minecraft.world.item.Items.QUARTZ); }
    public static Object field_151176_ca() { return getOrCreate(net.minecraft.world.item.Items.QUARTZ); }

    public static Object TNT_MINECART() { return getOrCreate(net.minecraft.world.item.Items.TNT_MINECART); }
    public static Object field_151177_cb() { return getOrCreate(net.minecraft.world.item.Items.TNT_MINECART); }

    public static Object HOPPER_MINECART() { return getOrCreate(net.minecraft.world.item.Items.HOPPER_MINECART); }
    public static Object field_151178_cc() { return getOrCreate(net.minecraft.world.item.Items.HOPPER_MINECART); }

    public static Object ARMOR_STAND() { return getOrCreate(net.minecraft.world.item.Items.ARMOR_STAND); }
    public static Object field_179565_cj() { return getOrCreate(net.minecraft.world.item.Items.ARMOR_STAND); }

    public static Object IRON_HORSE_ARMOR() { return getOrCreate(net.minecraft.world.item.Items.IRON_HORSE_ARMOR); }
    public static Object field_151179_cd() { return getOrCreate(net.minecraft.world.item.Items.IRON_HORSE_ARMOR); }

    public static Object GOLDEN_HORSE_ARMOR() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_HORSE_ARMOR); }
    public static Object field_151180_ce() { return getOrCreate(net.minecraft.world.item.Items.GOLDEN_HORSE_ARMOR); }

    public static Object DIAMOND_HORSE_ARMOR() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_HORSE_ARMOR); }
    public static Object field_151181_cf() { return getOrCreate(net.minecraft.world.item.Items.DIAMOND_HORSE_ARMOR); }

    public static Object LEAD() { return getOrCreate(net.minecraft.world.item.Items.LEAD); }
    public static Object field_151182_cg() { return getOrCreate(net.minecraft.world.item.Items.LEAD); }

    public static Object NAME_TAG() { return getOrCreate(net.minecraft.world.item.Items.NAME_TAG); }
    public static Object field_151183_ch() { return getOrCreate(net.minecraft.world.item.Items.NAME_TAG); }

    public static Object COMMAND_BLOCK_MINECART() { return getOrCreate(net.minecraft.world.item.Items.COMMAND_BLOCK_MINECART); }
    public static Object field_151184_ci() { return getOrCreate(net.minecraft.world.item.Items.COMMAND_BLOCK_MINECART); }

    public static Object MUTTON() { return getOrCreate(net.minecraft.world.item.Items.MUTTON); }
    public static Object field_179566_ck() { return getOrCreate(net.minecraft.world.item.Items.MUTTON); }

    public static Object COOKED_MUTTON() { return getOrCreate(net.minecraft.world.item.Items.COOKED_MUTTON); }
    public static Object field_179567_cl() { return getOrCreate(net.minecraft.world.item.Items.COOKED_MUTTON); }

    public static Object END_CRYSTAL() { return getOrCreate(net.minecraft.world.item.Items.END_CRYSTAL); }
    public static Object field_185158_cP() { return getOrCreate(net.minecraft.world.item.Items.END_CRYSTAL); }

    public static Object CHORUS_FRUIT() { return getOrCreate(net.minecraft.world.item.Items.CHORUS_FRUIT); }
    public static Object field_185159_cQ() { return getOrCreate(net.minecraft.world.item.Items.CHORUS_FRUIT); }

    public static Object CHORUS_FRUIT_POPPED() { return getOrCreate(net.minecraft.world.item.Items.POPPED_CHORUS_FRUIT); }
    public static Object field_185160_cR() { return getOrCreate(net.minecraft.world.item.Items.POPPED_CHORUS_FRUIT); }

    public static Object BEETROOT() { return getOrCreate(net.minecraft.world.item.Items.BEETROOT); }
    public static Object field_185161_cS() { return getOrCreate(net.minecraft.world.item.Items.BEETROOT); }

    public static Object BEETROOT_SEEDS() { return getOrCreate(net.minecraft.world.item.Items.BEETROOT_SEEDS); }
    public static Object field_185162_cT() { return getOrCreate(net.minecraft.world.item.Items.BEETROOT_SEEDS); }

    public static Object BEETROOT_SOUP() { return getOrCreate(net.minecraft.world.item.Items.BEETROOT_SOUP); }
    public static Object field_185163_cU() { return getOrCreate(net.minecraft.world.item.Items.BEETROOT_SOUP); }

    public static Object TOTEM_OF_UNDYING() { return getOrCreate(net.minecraft.world.item.Items.TOTEM_OF_UNDYING); }
    public static Object field_190929_cY() { return getOrCreate(net.minecraft.world.item.Items.TOTEM_OF_UNDYING); }

    public static Object SHULKER_SHELL() { return getOrCreate(net.minecraft.world.item.Items.SHULKER_SHELL); }
    public static Object field_190930_cZ() { return getOrCreate(net.minecraft.world.item.Items.SHULKER_SHELL); }

    public static Object IRON_NUGGET() { return getOrCreate(net.minecraft.world.item.Items.IRON_NUGGET); }
    public static Object field_190920_da() { return getOrCreate(net.minecraft.world.item.Items.IRON_NUGGET); }
}