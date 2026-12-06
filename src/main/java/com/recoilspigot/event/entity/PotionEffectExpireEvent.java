package com.recoilspigot.event.entity;

import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;
import org.bukkit.potion.PotionEffect;

/**
 * Called when an effect of a living entity runs out, right after it was removed. To keep the entity under the
 * effect, add it again from the listener ({@link LivingEntity#addPotionEffect}).
 * <p>
 * Effects removed before running out (milk, plugins, commands) call {@link PotionEffectRemoveEvent} instead.
 */
public class PotionEffectExpireEvent extends PotionEffectEvent {
    private static final HandlerList handlers = new HandlerList();

    public PotionEffectExpireEvent(LivingEntity entity, PotionEffect effect) {
        super(entity, effect);
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
