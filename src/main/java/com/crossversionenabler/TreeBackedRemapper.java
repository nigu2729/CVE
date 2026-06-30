package com.crossversionenabler;

import net.fabricmc.mappingio.tree.MappingTreeView;
import net.fabricmc.mappingio.tree.MemoryMappingTree;
import org.objectweb.asm.commons.Remapper;

public class TreeBackedRemapper extends Remapper {

    private final MemoryMappingTree tree;
    private final int srcNamespaceIndex;
    private final int dstNamespaceIndex;

    public TreeBackedRemapper(MemoryMappingTree tree, String srcNamespace, String dstNamespace) {
        this.tree = tree;

        // 1. ソース名前空間のインデックス解決
        int srcIdx = tree.getNamespaceId(srcNamespace);
        if (srcIdx == MappingTreeView.NULL_NAMESPACE_ID) {
            // 見つからない場合は、デフォルトのソース名前空間ID (通常0) を使用
            srcIdx = MappingTreeView.SRC_NAMESPACE_ID;
        }
        this.srcNamespaceIndex = srcIdx; // final変数への代入は一度だけ

        // 2. ターゲット名前空間のインデックス解決
        int dstIdx = tree.getNamespaceId(dstNamespace);
        if (dstIdx == MappingTreeView.NULL_NAMESPACE_ID) {
            // 見つからない場合は、dstNamespacesリストから検索し、インデックスを計算
            // (mapping-ioでは 0がsrc, 1以降がdstになるため、リストの0番目は全体で1になる)
            int listIdx = tree.getDstNamespaces().indexOf(dstNamespace);
            dstIdx = listIdx >= 0 ? listIdx + 1 : 1;
        }
        this.dstNamespaceIndex = dstIdx; // final変数への代入は一度だけ
    }

    @Override
    public String map(String internalName) {
        if ("net/minecraftforge/common/MinecraftForge".equals(internalName)) {
            return "com/crossversionenabler/compat/common/LegacyMinecraftForge";
        }
        if (internalName.startsWith("cpw/mods/fml/")) {
            return internalName.replace("cpw/mods/fml/", "net/minecraftforge/fml/");
        }
        if ("net/minecraft/creativetab/CreativeTabs".equals(internalName)) {
            return "com/crossversionenabler/compat/CreativeTabsWrapper";
        }
        if ("net/minecraftforge/registries/IForgeRegistryEntry".equals(internalName)) {
            return "com/crossversionenabler/compat/IForgeRegistryEntryWrapper";
        }
        if ("net/minecraftforge/fml/common/IWorldGenerator".equals(internalName)) {
            return "com/crossversionenabler/compat/IWorldGeneratorWrapper";
        }
        if ("net/minecraft/init/Blocks".equals(internalName)) {
            return "com/crossversionenabler/compat/BlocksWrapper";
        }
        if ("net/minecraft/init/Items".equals(internalName)) {
            return "com/crossversionenabler/compat/ItemsWrapper";
        }
        if ("net/minecraftforge/fml/common/event/FMLInterModComms".equals(internalName)) {
            return "com/crossversionenabler/compat/FMLInterModCommsWrapper";
        }
        if ("net/minecraft/tileentity/TileEntity".equals(internalName)) {
            return "net/minecraft/world/level/block/entity/BlockEntity";
        }
        if ("net/minecraft/util/ResourceLocation".equals(internalName)) {
            return "net/minecraft/resources/ResourceLocation";
        }
        if ("net/minecraftforge/fml/common/registry/GameRegistry".equals(internalName)) {
            return "com/crossversionenabler/compat/registry/GameRegistry";
        }
        if ("net/minecraft/util/IThreadListener".equals(internalName)) {
            return "com/crossversionenabler/compat/util/IThreadListenerWrapper";
        }
        if ("net/minecraftforge/fml/common/network/NetworkRegistry".equals(internalName)) {
            return "com/crossversionenabler/compat/network/NetworkRegistryWrapper";
        }
        if ("net/minecraftforge/fml/common/network/simpleimpl/SimpleNetworkWrapper".equals(internalName)) {
            return "com/crossversionenabler/compat/network/LegacySimpleNetworkWrapper";
        }
        if ("net/minecraftforge/fml/common/network/simpleimpl/IMessageHandler".equals(internalName)) {
            return "com/crossversionenabler/compat/network/LegacyIMessageHandler";
        }
        if ("net/minecraftforge/fml/common/network/simpleimpl/IMessage".equals(internalName)) {
            return "com/crossversionenabler/compat/network/LegacyIMessage";
        }
        if ("net/minecraftforge/fml/relauncher/Side".equals(internalName)) {
            return "com/crossversionenabler/compat/util/LegacySide";
        }
        if ("net/minecraftforge/fml/common/registry/VillagerRegistry".equals(internalName)) {
            return "com/crossversionenabler/compat/registry/LegacyVillagerRegistry";
        }
        if ("net/minecraft/world/gen/structure/StructureVillagePieces$Village".equals(internalName)) {
            return "com/crossversionenabler/compat/world/LegacyVillagePiece";
        }
        if ("net/minecraft/world/gen/structure/MapGenStructureIO".equals(internalName)) {
            return "com/crossversionenabler/compat/world/LegacyMapGenStructureIO";
        }
        if ("net/minecraft/world/IBlockAccess".equals(internalName)) {
            return "net/minecraft/world/level/BlockGetter";
        }
        if ("net/minecraft/block/properties/IProperty".equals(internalName) ||
                "net/minecraft/world/level/block/properties/IProperty".equals(internalName)) {
            return "net/minecraft/world/level/block/state/properties/Property";
        }
        if ("net/minecraft/block/properties/PropertyBool".equals(internalName) ||
                "net/minecraft/world/level/block/properties/PropertyBool".equals(internalName)) {
            return "net/minecraft/world/level/block/state/properties/BooleanProperty";
        }
        if ("net/minecraft/block/properties/PropertyInteger".equals(internalName) ||
                "net/minecraft/world/level/block/properties/PropertyInteger".equals(internalName)) {
            return "net/minecraft/world/level/block/state/properties/IntegerProperty";
        }
        if ("net/minecraft/block/properties/PropertyDirection".equals(internalName) ||
                "net/minecraft/world/level/block/properties/PropertyDirection".equals(internalName)) {
            return "net/minecraft/world/level/block/state/properties/DirectionProperty";
        }
        if ("net/minecraft/block/properties/PropertyEnum".equals(internalName) ||
                "net/minecraft/world/level/block/properties/PropertyEnum".equals(internalName)) {
            return "net/minecraft/world/level/block/state/properties/EnumProperty";
        }
        if ("net/minecraft/entity/player/EntityPlayer".equals(internalName) ||
                "net/minecraft/world/entity/player/EntityPlayer".equals(internalName)) {
            return "net/minecraft/world/entity/player/Player";
        }
        if ("net/minecraft/entity/player/EntityPlayerMP".equals(internalName) ||
                "net/minecraft/world/entity/player/EntityPlayerMP".equals(internalName)) {
            return "net/minecraft/server/level/ServerPlayer";
        }
        if ("net/minecraft/entity/player/InventoryPlayer".equals(internalName)) {
            return "net/minecraft/world/entity/player/Inventory";
        }
        if ("net/minecraft/network/PacketBuffer".equals(internalName)) {
            return "net/minecraft/network/FriendlyByteBuf";
        }
        if ("net/minecraft/util/text/ITextComponent".equals(internalName)) {
            return "net/minecraft/network/chat/Component";
        }
        if ("net/minecraft/util/math/BlockPos".equals(internalName)) {
            return "net/minecraft/core/BlockPos";
        }
        if ("net/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer".equals(internalName)) {
            return "net/minecraft/client/renderer/blockentity/BlockEntityRenderer";
        }
        if ("net/minecraft/client/renderer/BufferBuilder".equals(internalName)) {
            return "com/mojang/blaze3d/vertex/BufferBuilder";
        }
        if ("net/minecraft/client/renderer/Tessellator".equals(internalName)) {
            return "com/mojang/blaze3d/vertex/Tessellator";
        }
        if ("net/minecraft/client/renderer/vertex/DefaultVertexFormats".equals(internalName)) {
            return "com/mojang/blaze3d/vertex/DefaultVertexFormat";
        }
        if ("net/minecraft/client/renderer/GlStateManager".equals(internalName)) {
            return "com/mojang/blaze3d/systems/RenderSystem";
        }
        if ("net/minecraft/client/entity/EntityPlayerSP".equals(internalName)) {
            return "net/minecraft/client/player/LocalPlayer";
        }
        if ("net/minecraft/client/entity/EntityOtherPlayerMP".equals(internalName)) {
            return "net/minecraft/client/player/RemotePlayer";
        }
        if ("net/minecraft/client/multiplayer/WorldClient".equals(internalName)) {
            return "net/minecraft/client/multiplayer/ClientLevel";
        }
        if ("net/minecraft/client/network/NetHandlerPlayClient".equals(internalName)) {
            return "net/minecraft/client/multiplayer/ClientPacketListener";
        }
        if ("net/minecraft/network/NetHandlerPlayServer".equals(internalName)) {
            return "net/minecraft/server/network/ServerGamePacketListenerImpl";
        }
        if ("net/minecraft/client/audio/ISound".equals(internalName)) {
            return "net/minecraft/client/resources/sounds/SoundInstance";
        }
        if ("net/minecraft/util/SoundEvent".equals(internalName)) {
            return "net/minecraft/sounds/SoundEvent";
        }
        if ("net/minecraft/client/audio/PositionedSoundRecord".equals(internalName)) {
            return "net/minecraft/client/resources/sounds/SimpleSoundInstance";
        }
        if ("net/minecraft/client/audio/SoundHandler".equals(internalName)) {
            return "net/minecraft/client/sounds/SoundManager";
        }
        if ("net/minecraft/util/SoundCategory".equals(internalName)) {
            return "net/minecraft/sounds/SoundCategory";
        }
        if ("net/minecraft/client/gui/GuiScreen".equals(internalName)) {
            return "net/minecraft/client/gui/screens/Screen";
        }
        if ("net/minecraft/client/gui/GuiButton".equals(internalName)) {
            return "net/minecraft/client/gui/components/Button";
        }
        if ("net/minecraft/client/gui/GuiTextField".equals(internalName)) {
            return "net/minecraft/client/gui/components/EditBox";
        }
        if ("net/minecraft/client/gui/inventory/GuiContainer".equals(internalName)) {
            return "net/minecraft/client/gui/screens/inventory/AbstractContainerScreen";
        }
        if ("net/minecraft/inventory/Container".equals(internalName)) {
            return "net/minecraft/world/inventory/AbstractContainerMenu";
        }
        if ("net/minecraft/client/gui/FontRenderer".equals(internalName)) {
            return "net/minecraft/client/gui/Font";
        }
        if ("net/minecraft/client/gui/GuiYesNoCallback".equals(internalName)) {
            return "com/crossversionenabler/compat/gui/LegacyGuiYesNoCallback";
        }
        if ("net/minecraft/inventory/Slot".equals(internalName)) {
            return "net/minecraft/world/inventory/Slot";
        }
        if ("net/minecraft/inventory/IInventory".equals(internalName)) {
            return "net/minecraft/world/Container";
        }
        if ("net/minecraft/world/IInteractionObject".equals(internalName)) {
            return "net/minecraft/world/MenuProvider";
        }
        if ("net/minecraft/client/gui/GuiYesNo".equals(internalName)) {
            return "net/minecraft/client/gui/screens/ConfirmScreen";
        }
        if ("net/minecraft/client/gui/GuiErrorScreen".equals(internalName)) {
            return "net/minecraft/client/gui/screens/ErrorScreen";
        }
        if ("net/minecraft/client/gui/GuiProgress".equals(internalName)) {
            return "net/minecraft/client/gui/screens/ProgressScreen";
        }
        if ("net/minecraft/client/gui/GuiSlot".equals(internalName)) {
            return "net/minecraft/client/gui/components/ObjectSelectionList";
        }
        if ("net/minecraftforge/fml/common/eventhandler/Event".equals(internalName)) {
            return "net/minecraftforge/eventbus/api/Event";
        }
        if ("net/minecraftforge/event/entity/player/PlayerEvent".equals(internalName)) {
            return "net/minecraftforge/event/entity/player/PlayerEvent";
        }
        if ("net/minecraftforge/event/entity/player/PlayerInteractEvent$RightClickBlock".equals(internalName)) {
            return "net/minecraftforge/event/entity/player/PlayerInteractEvent$RightClickBlock";
        }
        if ("net/minecraftforge/fml/common/eventhandler/Cancelable".equals(internalName)) {
            return "net/minecraftforge/eventbus/api/Cancelable";
        }
        if ("net/minecraftforge/fml/common/eventhandler/EventBus".equals(internalName)) {
            return "com/crossversionenabler/compat/common/LegacyEventBus";
        }
        if ("net/minecraftforge/client/event/GuiScreenEvent$InitGuiEvent$Post".equals(internalName)) {
            return "com/crossversionenabler/compat/event/GuiScreenEvent$InitGuiEvent$Post";
        }



        if (internalName.startsWith("net/minecraft/block/")) {
            return internalName.replace("net/minecraft/block/", "net/minecraft/world/level/block/");
        }
        if (internalName.startsWith("net/minecraft/item/")) {
            return internalName.replace("net/minecraft/item/", "net/minecraft/world/item/");
        }
        if (internalName.startsWith("net/minecraft/entity/")) {
            return internalName.replace("net/minecraft/entity/", "net/minecraft/world/entity/");
        }
        if (internalName.startsWith("net/minecraft/world/World")) {
            return "net/minecraft/world/level/Level";
        }
        if (internalName.startsWith("net/minecraft/world/Chunk")) {
            return "net/minecraft/world/level/chunk/LevelChunk";
        }
        if (internalName.startsWith("net/minecraft/tileentity/")) {
            return internalName.replace("net/minecraft/tileentity/", "net/minecraft/world/level/block/entity/");
        }
        if (internalName.equals("net/minecraftforge/fml/common/registry/VillagerRegistry$IVillageCreationHandler")) {
            return "com/crossversionenabler/compat/IVillageCreationHandlerWrapper";
        }
        if (internalName.equals("net/minecraftforge/fml/common/event/FMLInitializationEvent") ||
                internalName.equals("net/minecraftforge/fml/common/event/FMLPreInitializationEvent") ||
                internalName.equals("net/minecraftforge/fml/common/event/FMLPostInitializationEvent")) {
            return "com/crossversionenabler/compat/FMLInitializationEventWrapper";
        }
        if (internalName.equals("net/minecraftforge/event/RegistryEvent$Register")) {
            return "com/crossversionenabler/compat/RegistryEventWrapper$Register";
        }
        if (internalName.equals("net/minecraftforge/registries/IForgeRegistry")) {
            return "com/crossversionenabler/compat/IForgeRegistryWrapper";
        }
        if (internalName.equals("net/minecraftforge/fml/client/event/ConfigChangedEvent$OnConfigChangedEvent")) {
            return "com/crossversionenabler/compat/ConfigChangedEventWrapper$OnConfigChangedEvent";
        }
        if (internalName.equals("net/minecraftforge/fml/client/event/ConfigChangedEvent")) {
            return "com/crossversionenabler/compat/ConfigChangedEventWrapper";
        }
        if (internalName.equals("net/minecraftforge/client/event/ModelRegistryEvent")) {
            return "com/crossversionenabler/compat/ModelRegistryEventWrapper";
        }


        // 既存の client.txt に基づく変換ロジック
        MappingTreeView.ClassMappingView classView = tree.getClass(internalName);
        if (classView != null) {
            String dstName = classView.getDstName(dstNamespaceIndex);
            if (dstName != null) {
                return dstName;
            }
        }
        return super.map(internalName);
    }

    @Override
    public String mapDesc(String descriptor) {
        // 1.12.2の主要なクラスを1.20.1のクラスに強制的に変換
        if (descriptor.equals("Lnet/minecraft/block/Block;")) {
            return "Lnet/minecraft/world/level/block/Block;";
        }
        if (descriptor.equals("Lnet/minecraft/item/Item;")) {
            return "Lnet/minecraft/world/item/Item;";
        }
        if (descriptor.equals("Lnet/minecraft/world/World;")) {
            return "Lnet/minecraft/world/level/Level;";
        }
        if (descriptor.equals("Lnet/minecraft/entity/Entity;")) {
            return "Lnet/minecraft/world/entity/Entity;";
        }
        if (descriptor.equals("Lnet/minecraft/block/BlockState;")) {
            return "Lnet/minecraft/world/level/block/state/BlockState;";
        }
        if (descriptor.equals("Lnet/minecraft/item/ItemStack;")) {
            return "Lnet/minecraft/world/item/ItemStack;";
        }
        if (descriptor.equals("Lnet/minecraftforge/fml/common/eventhandler/SubscribeEvent;")) {
            return "Lnet/minecraftforge/eventbus/api/SubscribeEvent;";
        }
        if (descriptor.equals("Lnet/minecraft/tileentity/TileEntity;")) {
            return "Lnet/minecraft/world/level/block/entity/BlockEntity;";
        }
        if (descriptor.equals("Lnet/minecraft/util/ResourceLocation;")) {
            return "Lnet/minecraft/resources/ResourceLocation;";
        }
        if (descriptor.equals("Lnet/minecraftforge/fml/common/network/simpleimpl/SimpleNetworkWrapper;")) {
            return "Lcom/crossversionenabler/compat/network/LegacySimpleNetworkWrapper;";
        }
        if (descriptor.equals("Lnet/minecraftforge/fml/common/network/simpleimpl/IMessageHandler;")) {
            return "Lcom/crossversionenabler/compat/network/LegacyIMessageHandler;";
        }
        if (descriptor.equals("Lnet/minecraftforge/fml/common/network/simpleimpl/IMessage;")) {
            return "Lcom/crossversionenabler/compat/network/LegacyIMessage;";
        }
        if (descriptor.equals("Lnet/minecraftforge/fml/relauncher/Side;")) {
            return "Lcom/crossversionenabler/compat/util/LegacySide;";
        }
        if (descriptor.equals("Lnet/minecraftforge/fml/common/registry/VillagerRegistry;")) {
            return "Lcom/crossversionenabler/compat/registry/LegacyVillagerRegistry;";
        }
        if (descriptor.equals("Lnet/minecraft/world/gen/structure/StructureVillagePieces$Village;")) {
            return "Lcom/crossversionenabler/compat/world/LegacyVillagePiece;";
        }
        if (descriptor.equals("Lnet/minecraft/world/gen/structure/MapGenStructureIO;")) {
            return "Lcom/crossversionenabler/compat/world/LegacyMapGenStructureIO;";
        }
        if (descriptor.equals("Lnet/minecraft/world/IBlockAccess;")) {
            return "Lnet/minecraft/world/level/BlockGetter;";
        }
        if (descriptor.equals("Lnet/minecraft/block/properties/IProperty;") ||
                descriptor.equals("Lnet/minecraft/world/level/block/properties/IProperty;")) {
            return "Lnet/minecraft/world/level/block/state/properties/Property;";
        }
        if (descriptor.equals("Lnet/minecraft/block/properties/PropertyBool;") ||
                descriptor.equals("Lnet/minecraft/world/level/block/properties/PropertyBool;")) {
            return "Lnet/minecraft/world/level/block/state/properties/BooleanProperty;";
        }
        if (descriptor.equals("Lnet/minecraft/block/properties/PropertyInteger;") ||
                descriptor.equals("Lnet/minecraft/world/level/block/properties/PropertyInteger;")) {
            return "Lnet/minecraft/world/level/block/state/properties/IntegerProperty;";
        }
        if (descriptor.equals("Lnet/minecraft/block/properties/PropertyDirection;") ||
                descriptor.equals("Lnet/minecraft/world/level/block/properties/PropertyDirection;")) {
            return "Lnet/minecraft/world/level/block/state/properties/DirectionProperty;";
        }
        if (descriptor.equals("Lnet/minecraft/block/properties/PropertyEnum;") ||
                descriptor.equals("Lnet/minecraft/world/level/block/properties/PropertyEnum;")) {
            return "Lnet/minecraft/world/level/block/state/properties/EnumProperty;";
        }
        if (descriptor.equals("Lnet/minecraft/entity/player/EntityPlayer;") ||
                descriptor.equals("Lnet/minecraft/world/entity/player/EntityPlayer;")) {
            return "Lnet/minecraft/world/entity/player/Player;";
        }
        if (descriptor.equals("Lnet/minecraft/entity/player/EntityPlayerMP;") ||
                descriptor.equals("Lnet/minecraft/world/entity/player/EntityPlayerMP;")) {
            return "Lnet/minecraft/server/level/ServerPlayer;";
        }
        if (descriptor.equals("Lnet/minecraft/entity/player/InventoryPlayer;")) {
            return "Lnet/minecraft/world/entity/player/Inventory;";
        }
        if (descriptor.equals("Lnet/minecraft/network/PacketBuffer;")) {
            return "Lnet/minecraft/network/FriendlyByteBuf;";
        }
        if (descriptor.equals("Lnet/minecraft/util/text/ITextComponent;")) {
            return "Lnet/minecraft/network/chat/Component;";
        }
        if (descriptor.equals("Lnet/minecraft/util/math/BlockPos;")) {
            return "Lnet/minecraft/core/BlockPos;";
        }
        if (descriptor.equals("Lnet/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer;")) {
            return "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderer;";
        }
        if (descriptor.equals("Lnet/minecraft/client/renderer/BufferBuilder;")) {
            return "Lcom/mojang/blaze3d/vertex/BufferBuilder;";
        }
        if (descriptor.equals("Lnet/minecraft/client/renderer/Tessellator;")) {
            return "Lcom/mojang/blaze3d/vertex/Tessellator;";
        }
        if (descriptor.equals("Lnet/minecraft/client/renderer/vertex/DefaultVertexFormats;")) {
            return "Lcom/mojang/blaze3d/vertex/DefaultVertexFormat;";
        }
        if (descriptor.equals("Lnet/minecraft/client/renderer/GlStateManager;")) {
            return "Lcom/mojang/blaze3d/systems/RenderSystem;";
        }
        if (descriptor.equals("Lnet/minecraft/client/entity/EntityPlayerSP;")) {
            return "Lnet/minecraft/client/player/LocalPlayer;";
        }
        if (descriptor.equals("Lnet/minecraft/client/entity/EntityOtherPlayerMP;")) {
            return "Lnet/minecraft/client/player/RemotePlayer;";
        }
        if (descriptor.equals("Lnet/minecraft/client/multiplayer/WorldClient;")) {
            return "Lnet/minecraft/client/multiplayer/ClientLevel;";
        }
        if (descriptor.equals("Lnet/minecraft/client/network/NetHandlerPlayClient;")) {
            return "Lnet/minecraft/client/multiplayer/ClientPacketListener;";
        }
        if (descriptor.equals("Lnet/minecraft/network/NetHandlerPlayServer;")) {
            return "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;";
        }
        if (descriptor.equals("Lnet/minecraft/client/audio/ISound;")) {
            return "Lnet/minecraft/client/resources/sounds/SoundInstance;";
        }
        if (descriptor.equals("Lnet/minecraft/util/SoundEvent;")) {
            return "Lnet/minecraft/sounds/SoundEvent;";
        }
        if (descriptor.equals("Lnet/minecraft/client/audio/PositionedSoundRecord;")) {
            return "Lnet/minecraft/client/resources/sounds/SimpleSoundInstance;";
        }
        if (descriptor.equals("Lnet/minecraft/client/audio/SoundHandler;")) {
            return "Lnet/minecraft/client/sounds/SoundManager;";
        }
        if (descriptor.equals("Lnet/minecraft/util/SoundCategory;")) {
            return "Lnet/minecraft/sounds/SoundCategory;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/GuiScreen;")) {
            return "Lnet/minecraft/client/gui/screens/Screen;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/GuiButton;")) {
            return "Lnet/minecraft/client/gui/components/Button;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/GuiTextField;")) {
            return "Lnet/minecraft/client/gui/components/EditBox;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/inventory/GuiContainer;")) {
            return "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;";
        }
        if (descriptor.equals("Lnet/minecraft/inventory/Container;")) {
            return "Lnet/minecraft/world/inventory/AbstractContainerMenu;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/FontRenderer;")) {
            return "Lnet/minecraft/client/gui/Font;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/GuiYesNoCallback;")) {
            return "Lcom/crossversionenabler/compat/gui/LegacyGuiYesNoCallback;";
        }
        if (descriptor.equals("Lnet/minecraft/inventory/Slot;")) {
            return "Lnet/minecraft/world/inventory/Slot;";
        }
        if (descriptor.equals("Lnet/minecraft/inventory/IInventory;")) {
            return "Lnet/minecraft/world/Container;";
        }
        if (descriptor.equals("Lnet/minecraft/world/IInteractionObject;")) {
            return "Lnet/minecraft/world/MenuProvider;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/GuiYesNo;")) {
            return "Lnet/minecraft/client/gui/screens/ConfirmScreen;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/GuiErrorScreen;")) {
            return "Lnet/minecraft/client/gui/screens/ErrorScreen;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/GuiProgress;")) {
            return "Lnet/minecraft/client/gui/screens/ProgressScreen;";
        }
        if (descriptor.equals("Lnet/minecraft/client/gui/GuiSlot;")) {
            return "Lnet/minecraft/client/gui/components/ObjectSelectionList;";
        }
        if (descriptor.equals("Lnet/minecraftforge/fml/common/eventhandler/Event;")) {
            return "Lnet/minecraftforge/eventbus/api/Event;";
        }
        if (descriptor.equals("Lnet/minecraftforge/fml/common/eventhandler/Cancelable;")) {
            return "Lnet/minecraftforge/eventbus/api/Cancelable;";
        }


        return super.mapDesc(descriptor);
    }

    @Override
    public String mapMethodName(String owner, String name, String descriptor) {
        MappingTreeView.ClassMappingView classView = tree.getClass(owner);
        if (classView != null) {
            // メソッドの検索
            MappingTreeView.MethodMappingView methodView = classView.getMethod(name, descriptor);
            if (methodView != null) {
                String dstName = methodView.getDstName(dstNamespaceIndex);
                if (dstName != null) {
                    return dstName;
                }
            }
        }
        return super.mapMethodName(owner, name, descriptor);
    }

    @Override
    public String mapFieldName(String owner, String name, String descriptor) {
        if (("net/minecraftforge/common/MinecraftForge".equals(owner) ||
                "com/crossversionenabler/compat/common/LegacyMinecraftForge".equals(owner))
                && "EVENT_BUS".equals(name)) {
            return "EVENT_BUS"; // 名前はそのまま EVENT_BUS を維持
        }

        MappingTreeView.ClassMappingView classView = tree.getClass(owner);
        if (classView != null) {
            // フィールドの検索
            MappingTreeView.FieldMappingView fieldView = classView.getField(name, descriptor);
            if (fieldView != null) {
                String dstName = fieldView.getDstName(dstNamespaceIndex);
                if (dstName != null) {
                    return dstName;
                }
            }
        }
        return super.mapFieldName(owner, name, descriptor);
    }
}