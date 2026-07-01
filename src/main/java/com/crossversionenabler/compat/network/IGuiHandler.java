package com.crossversionenabler.compat.network;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public interface IGuiHandler {
    Object getServerGuiElement(int ID, Player player, Level world, int x, int y, int z);
    Object getClientGuiElement(int ID, Player player, Level world, int x, int y, int z);
}