package com.crossversionenabler.compat.event;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.eventbus.api.Event;

public class LivingDeathEventWrapper extends Event {
    public final LivingEntity entityLiving;
    public final DamageSource source;

    public LivingDeathEventWrapper(LivingEntity entity, DamageSource source) {
        this.entityLiving = entity;
        this.source = source;
    }
}