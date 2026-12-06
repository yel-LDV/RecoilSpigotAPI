package com.recoilspigot.event.entity;

import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityEvent;
import org.bukkit.potion.PotionEffect;

/**
 * Base of the events about the potion effects of a living entity: {@link PotionEffectAddEvent},
 * {@link PotionEffectExtendEvent}, {@link PotionEffectExpireEvent} and {@link PotionEffectRemoveEvent}.
 * <p>
 * They are called for every source of effects: potions, beacons, golden apples, commands, plugins
 * ({@link LivingEntity#addPotionEffect}), mobs...
 */
public abstract class PotionEffectEvent extends EntityEvent {
    private final PotionEffect effect;

    protected PotionEffectEvent(LivingEntity entity, PotionEffect effect) {
        super(entity);
        this.effect = effect;
    }

    @Override
    public LivingEntity getEntity() {
        return (LivingEntity) this.entity;
    }

    /**
     * @return the effect this event is about
     */
    public PotionEffect getEffect() {
        return this.effect;
    }
}
