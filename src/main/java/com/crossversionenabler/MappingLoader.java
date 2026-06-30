package com.crossversionenabler;

import net.fabricmc.mappingio.MappingReader;
import net.fabricmc.mappingio.format.MappingFormat;
import net.fabricmc.mappingio.tree.MemoryMappingTree;

import java.io.Reader;

public class MappingLoader {

    public static MemoryMappingTree load(Reader reader) throws Exception {
        MemoryMappingTree tree = new MemoryMappingTree();

        // 修正: PROGUARD_FILE を使用
        MappingReader.read(reader, MappingFormat.PROGUARD_FILE, tree);

        return tree;
    }
}