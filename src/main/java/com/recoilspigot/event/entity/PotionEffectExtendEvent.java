package com.recoilspigot.event.entity;

import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.potion.PotionEffect;

/**
 * Called when a living entity gets an effect of a type it already has. Vanilla then keeps the stronger one: the new
 * effect if its amplifier is higher, or the longer one if the amplifiers are equal (see {@link #getOldEffect()} and
 * {@link #getEffect()}).
 * <p>
 * Cancelling it leaves the current effect untouched.
 */
public class PotionEffectExtendEvent extends PotionEffectEvent implements Cancellable {
    private static final HandlerList handlers = new HandlerList();
    private final PotionEffect oldEffect;
    private boolean cancelled;

    public PotionEffectExtendEvent(LivingEntity entity, PotionEffect effect, PotionEffect oldEffect) {
        super(entity, effect);
        this.oldEffect = oldEffect;
    }

    /**
     * @return the effect the entity has now, before the new one is applied
     */
    public PotionEffect getOldEffect() {
        return this.oldEffect;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
