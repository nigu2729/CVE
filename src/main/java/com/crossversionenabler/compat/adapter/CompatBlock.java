package com.crossversionenabler.compat.adapter;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class CompatBlock extends net.minecraft.world.level.block.Block {

    private ResourceLocation registryName;
    private String unlocalizedName;

    /**
     * 1. 拡張用デフォルトコンストラクタ
     * 古いModが `public class MyBlock extends Block` を行っている場合、
     * リマップによってこのコンストラクタが呼び出されます。
     */
    public CompatBlock() {
        super(BlockBehaviour.Properties.of());
    }

    /**
     * 2. 1.12.2等の `Block(Material)` コンストラクタ互換用
     * 1.20.1ではMaterialクラスが削除されているため、Object型で受けてクラッシュを防ぎます。
     */
    public CompatBlock(Object material) {
        super(BlockBehaviour.Properties.of());
    }

    // =========================================================================
    // 1.12.2 旧型メソッド互換レイヤー (流れるようなAPI群)
    // =========================================================================

    public CompatBlock setRegistryName(ResourceLocation name) {
        this.registryName = name;
        return this;
    }

    public CompatBlock setRegistryName(String name) {
        if (!name.contains(":")) {
            this.registryName = new ResourceLocation("minecraft", name);
        } else {
            this.registryName = new ResourceLocation(name);
        }
        return this;
    }

    public CompatBlock setRegistryName(String modId, String name) {
        this.registryName = new ResourceLocation(modId, name);
        return this;
    }

    public ResourceLocation getRegistryName() {
        if (this.registryName != null) {
            return this.registryName;
        }
        // 自身がバニラのレジストリに登録されている場合はそこから解決を試みる
        ResourceLocation loc = BuiltInRegistries.BLOCK.getKey(this);
        if (loc != BuiltInRegistries.BLOCK.getDefaultKey()) {
            return loc;
        }
        return null;
    }

    public CompatBlock setUnlocalizedName(String name) {
        this.unlocalizedName = name;
        return this;
    }

    public String getUnlocalizedName() {
        if (this.unlocalizedName != null) {
            return "tile." + this.unlocalizedName;
        }
        return this.getDescriptionId();
    }

    public String getLocalizedName() {
        return this.getUnlocalizedName();
    }

    /**
     * リマップ漏れ（リフレクション等）の際の保険用ブリッジメソッド
     * 通常の呼び出しはリマッパー側で defaultBlockState() に変換されます。
     */
    public BlockState getDefaultState() {
        return this.defaultBlockState();
    }

    public CompatBlock setHardness(float hardness) {
        // 1.20.1ではProperties(不変)で制御するため、古いModからの動的変更要求はそのまま受け流します
        return this;
    }

    public CompatBlock setResistance(float resistance) {
        return this;
    }

    public CompatBlock setLightLevel(float value) {
        return this;
    }

    public CompatBlock setLightOpacity(int opacity) {
        return this;
    }

    public CompatBlock setCreativeTab(Object tab) {
        return this;
    }
}