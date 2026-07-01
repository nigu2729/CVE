package com.crossversionenabler.compat.render;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexFormat;

public class LegacyBufferBuilder {
    private final BufferBuilder builder;

    public LegacyBufferBuilder(BufferBuilder builder) {
        this.builder = builder;
    }

    public void begin(int glMode, VertexFormat format) {
        // 1.20.1の仕様に合わせてbeginする（モードのマッピングが別途必要です）
        // builder.begin(VertexFormat.Mode.QUADS, format);
    }

    public LegacyBufferBuilder pos(double x, double y, double z) {
        builder.vertex(x, y, z);
        return this;
    }

    public LegacyBufferBuilder tex(double u, double v) {
        builder.uv((float)u, (float)v);
        return this;
    }

    public LegacyBufferBuilder color(int r, int g, int b, int a) {
        builder.color(r, g, b, a);
        return this;
    }

    public void endVertex() {
        builder.endVertex();
    }
}