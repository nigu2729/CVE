package com.crossversionenabler.compat.render;

import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.BufferUploader;

public class LegacyTessellator {
    private static final LegacyTessellator INSTANCE = new LegacyTessellator();

    private final Tesselator tessellator = Tesselator.getInstance();
    private LegacyBufferBuilder cachedWrapper;

    public static LegacyTessellator getInstance() {
        return INSTANCE;
    }

    public LegacyBufferBuilder getBuffer() {
        if (cachedWrapper == null) {
            cachedWrapper = new LegacyBufferBuilder(tessellator.getBuilder());
        }
        return cachedWrapper;
    }

    public void draw() {
        BufferUploader.drawWithShader(tessellator.getBuilder().end());
    }
}