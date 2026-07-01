package com.crossversionenabler.compat.event;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.Event;

public class LegacyFOVUpdateEvent extends Event {
    public final Player entity;
    public final float fov;
    public float newfov; // 旧Modがここに書き込んでFOVを変更する

    public LegacyFOVUpdateEvent(Player entity, float fov) {
        this.entity = entity;
        this.fov = fov;
        this.newfov = fov;
    }
}