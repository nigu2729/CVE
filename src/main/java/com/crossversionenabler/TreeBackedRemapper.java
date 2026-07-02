package com.crossversionenabler;

import net.fabricmc.mappingio.tree.MappingTreeView;
import net.fabricmc.mappingio.tree.MemoryMappingTree;
import org.objectweb.asm.commons.Remapper;

import java.util.HashMap;
import java.util.Map;

public class TreeBackedRemapper extends Remapper {

    private final MemoryMappingTree tree;
    private final int srcNamespaceIndex;
    private final int dstNamespaceIndex;

    public TreeBackedRemapper(MemoryMappingTree tree, String srcNamespace, String dstNamespace) {
        this.tree = tree;
        int srcIdx = tree.getNamespaceId(srcNamespace);
        this.srcNamespaceIndex = (srcIdx == MappingTreeView.NULL_NAMESPACE_ID) ? MappingTreeView.SRC_NAMESPACE_ID : srcIdx;
        int dstIdx = tree.getNamespaceId(dstNamespace);
        if (dstIdx == MappingTreeView.NULL_NAMESPACE_ID) {
            int listIdx = tree.getDstNamespaces().indexOf(dstNamespace);
            dstIdx = listIdx >= 0 ? listIdx + 1 : 1;
        }
        this.dstNamespaceIndex = dstIdx;
    }

    // ⭕【フェーズ2】大量のクラス変換を一括管理する静的辞書
    private static final Map<String, String> CLASS_MAPPINGS = new HashMap<>();

    static {
        // ==========================================
        // ユーティリティ・基盤系
        // ==========================================
        CLASS_MAPPINGS.put("net/minecraft/util/EnumHand", "net/minecraft/world/InteractionHand");
        CLASS_MAPPINGS.put("net/minecraft/util/EnumActionResult", "net/minecraft/world/InteractionResult");
        CLASS_MAPPINGS.put("net/minecraft/util/EnumFacing", "net/minecraft/core/Direction");
        CLASS_MAPPINGS.put("net/minecraft/util/ResourceLocation", "net/minecraft/resources/ResourceLocation");
        CLASS_MAPPINGS.put("net/minecraft/util/math/BlockPos", "net/minecraft/core/BlockPos");
        CLASS_MAPPINGS.put("net/minecraft/util/math/Vec3d", "net/minecraft/world/phys/Vec3");
        CLASS_MAPPINGS.put("net/minecraft/util/math/AxisAlignedBB", "net/minecraft/world/phys/AABB");
        CLASS_MAPPINGS.put("net/minecraft/util/math/MathHelper", "net/minecraft/util/Mth");

        // ==========================================
        // Forgeイベント・レジストリ系
        // ==========================================
        CLASS_MAPPINGS.put("net/minecraftforge/common/MinecraftForge", "com/crossversionenabler/compat/common/LegacyMinecraftForge");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/eventhandler/EventBus", "com/crossversionenabler/compat/common/LegacyEventBus");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/eventhandler/Event", "net/minecraftforge/eventbus/api/Event");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/eventhandler/SubscribeEvent", "net/minecraftforge/eventbus/api/SubscribeEvent");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/eventhandler/Cancelable", "net/minecraftforge/eventbus/api/Cancelable");
        CLASS_MAPPINGS.put("net/minecraftforge/client/event/GuiScreenEvent$ActionPerformedEvent$Pre", "com/crossversionenabler/compat/event/LegacyActionPerformedEvent$Pre");
        CLASS_MAPPINGS.put("net/minecraftforge/client/event/GuiScreenEvent$ActionPerformedEvent$Post", "com/crossversionenabler/compat/event/LegacyActionPerformedEvent$Post");
        CLASS_MAPPINGS.put("net/minecraftforge/registries/IForgeRegistryEntry", "com/crossversionenabler/compat/wrapper/IForgeRegistryEntryWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/IWorldGenerator", "com/crossversionenabler/compat/IWorldGeneratorWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/registry/GameRegistry", "com/crossversionenabler/compat/registry/GameRegistry");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/network/NetworkRegistry", "com/crossversionenabler/compat/network/NetworkRegistryWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/network/simpleimpl/SimpleNetworkWrapper", "com/crossversionenabler/compat/network/LegacySimpleNetworkWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/network/simpleimpl/IMessageHandler", "com/crossversionenabler/compat/network/LegacyIMessageHandler");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/network/simpleimpl/IMessage", "com/crossversionenabler/compat/network/LegacyIMessage");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/relauncher/Side", "com/crossversionenabler/compat/util/LegacySide");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/registry/VillagerRegistry", "com/crossversionenabler/compat/registry/LegacyVillagerRegistry");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/network/IGuiHandler", "com/crossversionenabler/compat/network/IGuiHandler");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/event/FMLInterModComms", "com/crossversionenabler/compat/FMLInterModCommsWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/registries/IForgeRegistry", "com/crossversionenabler/compat/registry/IForgeRegistryWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/event/entity/player/PlayerEvent", "net/minecraftforge/event/entity/player/PlayerEvent");
        CLASS_MAPPINGS.put("net/minecraftforge/event/entity/player/PlayerInteractEvent$RightClickBlock", "net/minecraftforge/event/entity/player/PlayerInteractEvent$RightClickBlock");
        CLASS_MAPPINGS.put("net/minecraftforge/client/event/GuiScreenEvent$InitGuiEvent$Post", "com/crossversionenabler/compat/event/GuiScreenEvent$InitGuiEvent$Post");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/registry/VillagerRegistry$IVillageCreationHandler", "com/crossversionenabler/compat/IVillageCreationHandlerWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/event/FMLInitializationEvent", "com/crossversionenabler/compat/FMLInitializationEventWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/event/FMLPreInitializationEvent", "com/crossversionenabler/compat/FMLInitializationEventWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/common/event/FMLPostInitializationEvent", "com/crossversionenabler/compat/FMLInitializationEventWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/event/RegistryEvent$Register", "com/crossversionenabler/compat/event/RegistryEventWrapper$Register");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/client/event/ConfigChangedEvent$OnConfigChangedEvent", "com/crossversionenabler/compat/ConfigChangedEventWrapper$OnConfigChangedEvent");
        CLASS_MAPPINGS.put("net/minecraftforge/fml/client/event/ConfigChangedEvent", "com/crossversionenabler/compat/ConfigChangedEventWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/client/event/ModelRegistryEvent", "com/crossversionenabler/compat/ModelRegistryEventWrapper");

        // ==========================================
        // GUI・レンダリング系
        // ==========================================
        CLASS_MAPPINGS.put("net/minecraft/client/gui/GuiScreen", "net/minecraft/client/gui/screens/Screen");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/GuiButton", "com/crossversionenabler/compat/gui/LegacyGuiButton");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/FontRenderer", "com/crossversionenabler/compat/gui/LegacyFontRenderer");
        // 前回作成した LegacyTessellator / LegacyBufferBuilder に統一しました
        CLASS_MAPPINGS.put("net/minecraft/client/renderer/Tessellator", "com/crossversionenabler/compat/render/LegacyTessellator");
        CLASS_MAPPINGS.put("net/minecraft/client/renderer/BufferBuilder", "com/crossversionenabler/compat/render/LegacyBufferBuilder");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/GuiTextField", "net/minecraft/client/gui/components/EditBox");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/inventory/GuiContainer", "net/minecraft/client/gui/screens/inventory/AbstractContainerScreen");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/GuiYesNoCallback", "com/crossversionenabler/compat/gui/LegacyGuiYesNoCallback");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/GuiYesNo", "net/minecraft/client/gui/screens/ConfirmScreen");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/GuiErrorScreen", "net/minecraft/client/gui/screens/ErrorScreen");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/GuiProgress", "net/minecraft/client/gui/screens/ProgressScreen");
        CLASS_MAPPINGS.put("net/minecraft/client/gui/GuiSlot", "net/minecraft/client/gui/components/ObjectSelectionList");
        CLASS_MAPPINGS.put("net/minecraft/client/renderer/tileentity/TileEntitySpecialRenderer", "net/minecraft/client/renderer/blockentity/BlockEntityRenderer");
        CLASS_MAPPINGS.put("net/minecraft/client/renderer/vertex/DefaultVertexFormats", "com/mojang/blaze3d/vertex/DefaultVertexFormat");
        CLASS_MAPPINGS.put("net/minecraft/client/renderer/GlStateManager", "com/mojang/blaze3d/systems/RenderSystem");

        // ==========================================
        // ワールド・ブロック・エンティティ・アイテム系
        // ==========================================
        CLASS_MAPPINGS.put("net/minecraft/world/World", "net/minecraft/world/level/Level");
        CLASS_MAPPINGS.put("net/minecraft/world/IBlockAccess", "net/minecraft/world/level/BlockGetter");
        CLASS_MAPPINGS.put("net/minecraft/entity/Entity", "net/minecraft/world/entity/Entity");
        CLASS_MAPPINGS.put("net/minecraft/entity/EntityLivingBase", "net/minecraft/world/entity/LivingEntity");
        CLASS_MAPPINGS.put("net/minecraft/entity/player/EntityPlayer", "net/minecraft/world/entity/player/Player");
        CLASS_MAPPINGS.put("net/minecraft/world/entity/player/EntityPlayer", "net/minecraft/world/entity/player/Player"); // || で結ばれていた分を展開
        CLASS_MAPPINGS.put("net/minecraft/item/ItemStack", "net/minecraft/world/item/ItemStack");
        CLASS_MAPPINGS.put("net/minecraft/creativetab/CreativeTabs", "com/crossversionenabler/compat/wrapper/CreativeTabsWrapper");
        CLASS_MAPPINGS.put("net/minecraft/init/Blocks", "com/crossversionenabler/compat/wrapper/BlocksWrapper");
        CLASS_MAPPINGS.put("net/minecraft/init/Items", "com/crossversionenabler/compat/wrapper/ItemsWrapper");
        CLASS_MAPPINGS.put("net/minecraft/tileentity/TileEntity", "net/minecraft/world/level/block/entity/BlockEntity");
        CLASS_MAPPINGS.put("net/minecraft/util/IThreadListener", "com/crossversionenabler/compat/util/IThreadListenerWrapper");
        CLASS_MAPPINGS.put("net/minecraft/world/gen/structure/StructureVillagePieces$Village", "com/crossversionenabler/compat/world/LegacyVillagePiece");
        CLASS_MAPPINGS.put("net/minecraft/world/gen/structure/MapGenStructureIO", "com/crossversionenabler/compat/world/LegacyMapGenStructureIO");

        // BlockProperties系 (|| で結ばれていた分をすべて展開)
        CLASS_MAPPINGS.put("net/minecraft/block/properties/IProperty", "net/minecraft/world/level/block/state/properties/Property");
        CLASS_MAPPINGS.put("net/minecraft/world/level/block/properties/IProperty", "net/minecraft/world/level/block/state/properties/Property");
        CLASS_MAPPINGS.put("net/minecraft/block/properties/PropertyBool", "net/minecraft/world/level/block/state/properties/BooleanProperty");
        CLASS_MAPPINGS.put("net/minecraft/world/level/block/properties/PropertyBool", "net/minecraft/world/level/block/state/properties/BooleanProperty");
        CLASS_MAPPINGS.put("net/minecraft/block/properties/PropertyInteger", "net/minecraft/world/level/block/state/properties/IntegerProperty");
        CLASS_MAPPINGS.put("net/minecraft/world/level/block/properties/PropertyInteger", "net/minecraft/world/level/block/state/properties/IntegerProperty");
        CLASS_MAPPINGS.put("net/minecraft/block/properties/PropertyDirection", "net/minecraft/world/level/block/state/properties/DirectionProperty");
        CLASS_MAPPINGS.put("net/minecraft/world/level/block/properties/PropertyDirection", "net/minecraft/world/level/block/state/properties/DirectionProperty");
        CLASS_MAPPINGS.put("net/minecraft/block/properties/PropertyEnum", "net/minecraft/world/level/block/state/properties/EnumProperty");
        CLASS_MAPPINGS.put("net/minecraft/world/level/block/properties/PropertyEnum", "net/minecraft/world/level/block/state/properties/EnumProperty");

        CLASS_MAPPINGS.put("net/minecraft/entity/player/EntityPlayerMP", "net/minecraft/server/level/ServerPlayer");
        CLASS_MAPPINGS.put("net/minecraft/world/entity/player/EntityPlayerMP", "net/minecraft/server/level/ServerPlayer");
        CLASS_MAPPINGS.put("net/minecraft/entity/player/InventoryPlayer", "net/minecraft/world/entity/player/Inventory");
        CLASS_MAPPINGS.put("net/minecraft/network/PacketBuffer", "net/minecraft/network/FriendlyByteBuf");
        CLASS_MAPPINGS.put("net/minecraft/util/text/ITextComponent", "net/minecraft/network/chat/Component");
        CLASS_MAPPINGS.put("net/minecraft/client/entity/EntityPlayerSP", "net/minecraft/client/player/LocalPlayer");
        CLASS_MAPPINGS.put("net/minecraft/client/entity/EntityOtherPlayerMP", "net/minecraft/client/player/RemotePlayer");
        CLASS_MAPPINGS.put("net/minecraft/client/multiplayer/WorldClient", "net/minecraft/client/multiplayer/ClientLevel");
        CLASS_MAPPINGS.put("net/minecraft/client/network/NetHandlerPlayClient", "net/minecraft/client/multiplayer/ClientPacketListener");
        CLASS_MAPPINGS.put("net/minecraft/network/NetHandlerPlayServer", "net/minecraft/server/network/ServerGamePacketListenerImpl");
        CLASS_MAPPINGS.put("net/minecraft/inventory/Container", "net/minecraft/world/inventory/AbstractContainerMenu");
        CLASS_MAPPINGS.put("net/minecraft/inventory/Slot", "net/minecraft/world/inventory/Slot");
        CLASS_MAPPINGS.put("net/minecraft/inventory/IInventory", "net/minecraft/world/Container");
        CLASS_MAPPINGS.put("net/minecraft/world/IInteractionObject", "net/minecraft/world/MenuProvider");

        // ==========================================
        // オーディオ・サウンド系
        // ==========================================
        CLASS_MAPPINGS.put("net/minecraft/client/audio/ISound", "net/minecraft/client/resources/sounds/SoundInstance");
        CLASS_MAPPINGS.put("net/minecraft/util/SoundEvent", "net/minecraft/sounds/SoundEvent");
        CLASS_MAPPINGS.put("net/minecraft/client/audio/PositionedSoundRecord", "net/minecraft/client/resources/sounds/SimpleSoundInstance");
        CLASS_MAPPINGS.put("net/minecraft/client/audio/SoundHandler", "net/minecraft/client/sounds/SoundManager");
        CLASS_MAPPINGS.put("net/minecraft/util/SoundCategory", "net/minecraft/sounds/SoundCategory");
        CLASS_MAPPINGS.put("net/minecraftforge/client/event/FOVUpdateEvent", "com/crossversionenabler/compat/event/LegacyFOVUpdateEvent");
        CLASS_MAPPINGS.put("net/minecraft/item/Item", "com/crossversionenabler/compat/item/LegacyItem");
        CLASS_MAPPINGS.put("net/minecraft/block/Block", "com/crossversionenabler/compat/block/LegacyBlock");
        CLASS_MAPPINGS.put("net/minecraftforge/event/entity/player/PlayerInteractEvent", "com/crossversionenabler/compat/event/PlayerInteractEventWrapper");
        CLASS_MAPPINGS.put("net/minecraftforge/event/entity/player/PlayerInteractEvent$RightClickBlock", "com/crossversionenabler/compat/event/PlayerInteractEventWrapper$RightClickBlock");
        CLASS_MAPPINGS.put("net/minecraftforge/event/entity/living/LivingDeathEvent", "com/crossversionenabler/compat/event/LivingDeathEventWrapper");
    }

    @Override
    public String map(String internalName) {
        if (CLASS_MAPPINGS.containsKey(internalName)) {
            return CLASS_MAPPINGS.get(internalName);
        }

        int dollarIndex = internalName.indexOf('$');
        if (dollarIndex >= 0) {
            String outerClass = internalName.substring(0, dollarIndex);
            if (CLASS_MAPPINGS.containsKey(outerClass)) {
                String innerSuffix = internalName.substring(dollarIndex);
                return CLASS_MAPPINGS.get(outerClass) + innerSuffix;
            }
        }

        if (internalName.startsWith("cpw/mods/fml/")) {
            return internalName.replace("cpw/mods/fml/", "net/minecraftforge/fml/");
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

        // 4. 既存の client.txt に基づく変換ロジック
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
            return "Lcom/crossversionenabler/compat/block/LegacyBlock;";
        }
        if (descriptor.equals("Lnet/minecraft/item/Item;")) {
            return "Lcom/crossversionenabler/compat/item/LegacyItem;";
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