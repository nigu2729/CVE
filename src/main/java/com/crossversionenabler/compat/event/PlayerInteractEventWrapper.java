package com.crossversionenabler.compat.event;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.Event;

public class PlayerInteractEventWrapper extends Event {
    public final Player entityPlayer;
    public final InteractionHand hand;

    public PlayerInteractEventWrapper(Player player, InteractionHand hand) {
        this.entityPlayer = player;
        this.hand = hand;
    }

    public static class RightClickBlock extends PlayerInteractEventWrapper {
        public final BlockPos pos;
        public final Direction face;

        public RightClickBlock(Player player, InteractionHand hand, BlockPos pos, Direction face) {
            super(player, hand);
            this.pos = pos;
            this.face = face;
        }
    }
}
