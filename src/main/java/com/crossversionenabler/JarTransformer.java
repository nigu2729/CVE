package com.crossversionenabler;

import net.fabricmc.mappingio.tree.MemoryMappingTree;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;

import java.io.*;
import java.nio.file.*;
import java.util.jar.*;

public class JarTransformer {

    public static void main(String[] args) {
        // 引数からパスを受け取る (build.gradleから渡される)
        Path modsDir = Paths.get(args.length > 0 ? args[0] : "mods_source");
        Path outputDir = Paths.get(args.length > 1 ? args[1] : "mods");
        Path mappingFile = Paths.get(args.length > 2 ? args[2] : "client.txt");

        // ⭕ 修正: フォルダが存在しない場合は自動作成し、初回はここで終了する
        if (!Files.exists(modsDir)) {
            System.out.println("================================================");
            System.out.println("[CrossVersionEnabler] 情報: 変換元フォルダ '" + modsDir.toAbsolutePath() + "' が見つかりません。");
            try {
                Files.createDirectories(modsDir); // 自動作成
                System.out.println("フォルダを自動作成しました。");
                System.out.println("このフォルダに変換したいModのjarを入れて、再度 runClient を実行してください。");
            } catch (IOException e) {
                System.err.println("エラー: フォルダの作成に失敗しました。: " + e.getMessage());
            }
            System.out.println("================================================");
            return; // 初回は変換対象がないのでここで正常終了
        }

        try {
            System.out.println("================================================");
            System.out.println("[CrossVersionEnabler] マッピングを読み込み中...");
            MemoryMappingTree tree = MappingLoader.load(new FileReader(mappingFile.toFile()));
            TreeBackedRemapper remapper = new TreeBackedRemapper(tree, "source", "target");
            System.out.println("[CrossVersionEnabler] マッピング準備完了。");

            // 出力先フォルダを作成（既存があれば上書きするために一度削除して作り直すか、そのまま使う）
            Files.createDirectories(outputDir);

            System.out.println("[CrossVersionEnabler] Modフォルダを走査中...");
            processDirectory(modsDir, outputDir, remapper);

            System.out.println("[CrossVersionEnabler] すべての処理が完了しました！");
            System.out.println("出力先: " + outputDir.toAbsolutePath());
            System.out.println("================================================");

        } catch (Exception e) {
            System.err.println("[CrossVersionEnabler] エラーが発生しました:");
            e.printStackTrace();
        }
    }

    // processDirectory と transformJar, transformClass は前回と同じ
    private static void processDirectory(Path currentDir, Path outputBase, TreeBackedRemapper remapper) throws IOException {
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(currentDir)) {
            for (Path entry : stream) {
                if (Files.isDirectory(entry)) {
                    processDirectory(entry, outputBase, remapper);
                } else if (entry.toString().endsWith(".jar")) {
                    transformJar(entry, outputBase.resolve(entry.getFileName()), remapper);
                }
            }
        }
    }

    private static void transformJar(Path inputJar, Path outputJar, TreeBackedRemapper remapper) {
        System.out.println("  変換中: " + inputJar.getFileName());

        // 1. mcmod.info から modid を抽出する試み
        String extractedModId = null;
        String extractedName = inputJar.getFileName().toString().replace(".jar", "");

        try (JarFile jarFile = new JarFile(inputJar.toFile())) {
            var mcmodEntry = jarFile.getEntry("mcmod.info");
            if (mcmodEntry != null) {
                try (var is = jarFile.getInputStream(mcmodEntry)) {
                    String jsonContent = new String(is.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                    java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\"modid\"\\s*:\\s*\"([^\"]+)\"");
                    java.util.regex.Matcher matcher = pattern.matcher(jsonContent);
                    if (matcher.find()) {
                        extractedModId = matcher.group(1);
                        System.out.println("    -> mcmod.info から modid を検出: " + extractedModId);
                    }

                    java.util.regex.Pattern namePattern = java.util.regex.Pattern.compile("\"name\"\\s*:\\s*\"([^\"]+)\"");
                    java.util.regex.Matcher nameMatcher = namePattern.matcher(jsonContent);
                    if (nameMatcher.find()) {
                        extractedName = nameMatcher.group(1);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("    mcmod.info の読み込み中にエラー: " + e.getMessage());
        }

        if (extractedModId == null || extractedModId.isEmpty()) {
            extractedModId = inputJar.getFileName().toString().replace(".jar", "").toLowerCase().replaceAll("[^a-z0-9_]", "");
            System.out.println("    -> mcmod.info が見つからないため、ファイル名から modid を生成: " + extractedModId);
        }

        // 2. 1.20.1用の mods.toml を動的に生成
        final String finalModId = extractedModId;
        final String finalName = extractedName;
        String modsTomlContent = String.format("""
                modLoader="javafml"
                loaderVersion="[47,)"
                license="Ported via CrossVersionEnabler"
                
                [[mods]]
                modId="%s"
                version="1.0.0"
                displayName="%s (Ported)"
                description='''
                Ported from an older version using CrossVersionEnabler.
                '''
                """, finalModId, finalName);

        // 3. jarを書き出す
        try (JarFile jarFile = new JarFile(inputJar.toFile());
             JarOutputStream jos = new JarOutputStream(new FileOutputStream(outputJar.toFile()))) {

            boolean[] modsTomlExists = {false};

            jarFile.stream().forEach(entry -> {
                try {
                    if (entry.getName().endsWith(".class")) {
                        byte[] originalBytes = readAllBytes(jarFile.getInputStream(entry));
                        byte[] transformedBytes = transformClass(originalBytes, remapper);
                        jos.putNextEntry(new JarEntry(entry.getName()));
                        jos.write(transformedBytes);
                        jos.closeEntry();

                    } else if (entry.getName().equals("META-INF/mods.toml")) {
                        jos.putNextEntry(new JarEntry(entry.getName()));
                        jos.write(modsTomlContent.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                        jos.closeEntry();
                        modsTomlExists[0] = true;
                        System.out.println("    -> 既存の mods.toml を 1.20.1用 に書き換えました");

                    } else if (entry.getName().equals("mcmod.info")) {
                        System.out.println("    -> 古い mcmod.info を除外しました");

                    } else {
                        jos.putNextEntry(new JarEntry(entry.getName()));
                        jarFile.getInputStream(entry).transferTo(jos);
                        jos.closeEntry();
                    }
                } catch (Exception e) {
                    System.err.println("    エントリ処理エラー: " + entry.getName() + " (" + e.getMessage() + ")");
                }
            });

            // もしjar内に mods.toml が存在しなかった場合、新規追加する
            if (!modsTomlExists[0]) {
                jos.putNextEntry(new JarEntry("META-INF/mods.toml"));
                jos.write(modsTomlContent.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                jos.closeEntry();
                System.out.println("    -> mods.toml が存在しなかったため、1.20.1用を新規追加しました");
            }

            // ⭕【移動箇所】pack.mcmeta の書き込み処理を try のブロック内に移動しました
            String packMcmetaContent = """
            {
              "pack": {
                "description": "%s resources",
                "pack_format": 15
              }
            }
            """.formatted(finalName);

            jos.putNextEntry(new JarEntry("pack.mcmeta"));
            jos.write(packMcmetaContent.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            jos.closeEntry();
            System.out.println("    -> pack.mcmeta を 1.20.1用 に自動生成しました");

            System.out.println("  -> 完了: " + outputJar.getFileName());

        } catch (IOException e) {
            System.err.println("  Jar処理エラー: " + inputJar.getFileName());
            e.printStackTrace();
        } // ⭕ ここで try ブロックが閉じ、jos の役目が終わります
    }

    private static byte[] transformClass(byte[] classBytes, TreeBackedRemapper remapper) {
        ClassReader cr = new ClassReader(classBytes);

        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS | ClassWriter.COMPUTE_FRAMES) {
            @Override
            protected String getCommonSuperClass(String type1, String type2) {
                return "java/lang/Object";
            }
        };

        // 1. アノテーションの引数を1.20.1仕様に適合させるカスタムClassVisitor
        org.objectweb.asm.ClassVisitor annotationFixer = new org.objectweb.asm.ClassVisitor(org.objectweb.asm.Opcodes.ASM9, cw) {
            @Override
            public org.objectweb.asm.AnnotationVisitor visitAnnotation(String descriptor, boolean visible) {
                org.objectweb.asm.AnnotationVisitor av = super.visitAnnotation(descriptor, visible);
                if ("Lnet/minecraftforge/fml/common/Mod;".equals(descriptor)) {
                    return new org.objectweb.asm.AnnotationVisitor(org.objectweb.asm.Opcodes.ASM9, av) {
                        @Override
                        public void visit(String name, Object value) {
                            if ("modid".equals(name)) {
                                super.visit("value", value);
                            }
                        }
                    };
                }
                return av;
            }
        };

        // 2. 古いイベントハンドラを無効化するカスタムClassVisitor
        org.objectweb.asm.ClassVisitor methodNopper = new org.objectweb.asm.ClassVisitor(org.objectweb.asm.Opcodes.ASM9, annotationFixer) {
            @Override
            public org.objectweb.asm.MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                org.objectweb.asm.MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
                return new org.objectweb.asm.MethodVisitor(org.objectweb.asm.Opcodes.ASM9, mv) {
                    @Override
                    public org.objectweb.asm.AnnotationVisitor visitAnnotation(String annotationDesc, boolean visible) {
                        // 1.12.2の @EventHandler や @SubscribeEvent を 1.20.1 の @SubscribeEvent に変換
                        if ("Lnet/minecraftforge/fml/common/Mod$EventHandler;".equals(annotationDesc) ||
                                "Lcpw/mods/fml/common/Mod$EventHandler;".equals(annotationDesc)) {
                            // 強制的に1.20.1のSubscribeEventに書き換え
                            return super.visitAnnotation("Lnet/minecraftforge/eventbus/api/SubscribeEvent;", visible);
                        }
                        return super.visitAnnotation(annotationDesc, visible);
                    }

                    @Override
                    public void visitMethodInsn(int opcode, String owner, String methodName, String methodDescriptor, boolean isInterface) {
                        // (既存のItemやBlockの<init>すり替え処理)
                        if (opcode == org.objectweb.asm.Opcodes.INVOKESPECIAL && methodName.equals("<init>")) {
                            if (owner.equals("net/minecraft/item/Item")) {
                                owner = "com/crossversionenabler/compat/adapter/LegacyItem";
                            } else if (owner.equals("net/minecraft/block/Block")) {
                                owner = "com/crossversionenabler/compat/adapter/CompatBlock";
                            } else if (owner.equals("net/minecraft/tileentity/TileEntity")) {
                                owner = "com/crossversionenabler/compat/adapter/LegacyTileEntity";
                            }
                        }
                        super.visitMethodInsn(opcode, owner, methodName, methodDescriptor, isInterface);
                    }
                };
            }
        };

        ClassRemapper cv = new ClassRemapper(methodNopper, remapper);
        // ⭕ ここから preAdapter の修正版
        org.objectweb.asm.ClassVisitor preAdapter = new org.objectweb.asm.ClassVisitor(org.objectweb.asm.Opcodes.ASM9, cv) {
            @Override
            public void visit(int version, int access, String name, String signature, String superName, String[] interfaces) {
                // Modのクラスが古いItemやBlockを継承しようとしたら、Legacyアダプターに向ける
                if ("net/minecraft/item/Item".equals(superName)) {
                    superName = "com/crossversionenabler/compat/adapter/LegacyItem";
                } else if ("net/minecraft/block/Block".equals(superName)) {
                    superName = "com/crossversionenabler/compat/adapter/CompatBlock";
                } else if ("net/minecraft/tileentity/TileEntity".equals(superName)) {
                    superName = "com/crossversionenabler/compat/adapter/LegacyTileEntity";
                }
                super.visit(version, access, name, signature, superName, interfaces);
            }

            @Override
            public org.objectweb.asm.MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                org.objectweb.asm.MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
                return new org.objectweb.asm.MethodVisitor(org.objectweb.asm.Opcodes.ASM9, mv) {

                    @Override
                    public void visitMethodInsn(int opcode, String owner, String methodName, String methodDescriptor, boolean isInterface) {
                        // Modが「new Item()」や「new Block()」を実行しようとしたら、Legacyアダプターに向ける
                        if (opcode == org.objectweb.asm.Opcodes.INVOKESPECIAL && methodName.equals("<init>")) {
                            if (owner.equals("net/minecraft/item/Item")) {
                                owner = "com/crossversionenabler/compat/adapter/LegacyItem";
                            } else if (owner.equals("net/minecraft/block/Block")) {
                                owner = "com/crossversionenabler/compat/adapter/CompatBlock";
                            } else if (owner.equals("net/minecraft/tileentity/TileEntity")) {
                                owner = "com/crossversionenabler/compat/adapter/LegacyTileEntity";
                            }
                        }
                        super.visitMethodInsn(opcode, owner, methodName, methodDescriptor, isInterface);
                    }

                    // ⭕ ここにフィールドアクセスの差し替えとキャストの挿入を定義する！
                    @Override
                    public void visitFieldInsn(int opcode, String owner, String fieldName, String fieldDescriptor) {
                        // Remapされる前の、純粋な1.12.2のBlocks/Itemsへの静的フィールドアクセスを捕まえる
                        if (opcode == org.objectweb.asm.Opcodes.GETSTATIC) {
                            if (owner.equals("net/minecraft/init/Blocks")) {
                                String targetMethodDesc = "()Ljava/lang/Object;";
                                super.visitMethodInsn(org.objectweb.asm.Opcodes.INVOKESTATIC, owner, fieldName, targetMethodDesc, false);

                                super.visitTypeInsn(org.objectweb.asm.Opcodes.CHECKCAST, "com/crossversionenabler/compat/adapter/CompatBlock");
                                return;
                            }

                            if (owner.equals("net/minecraft/init/Items")) {
                                String targetMethodDesc = "()Ljava/lang/Object;";
                                super.visitMethodInsn(org.objectweb.asm.Opcodes.INVOKESTATIC, owner, fieldName, targetMethodDesc, false);
                                super.visitTypeInsn(org.objectweb.asm.Opcodes.CHECKCAST, "com/crossversionenabler/compat/adapter/LegacyItem");
                                return;
                            }
                        }
                        super.visitFieldInsn(opcode, owner, fieldName, fieldDescriptor);
                    }
                };
            }
        };

        try {
            // ⭕ cr に preAdapter を渡すことで、変換の「一番最初」にすり替え処理が走る
            cr.accept(preAdapter, 0);
            return cw.toByteArray();
        } catch (Exception e) {
            System.err.println("    変換スキップ (エラー): " + e.getMessage());
            return classBytes;
        }
    }

    private static byte[] readAllBytes(InputStream is) throws IOException {
        return is.readAllBytes();
    }
}