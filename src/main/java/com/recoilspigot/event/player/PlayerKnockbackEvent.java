package com.recoilspigot.event.player;

import com.recoilspigot.knockback.KnockbackProfile;
import com.recoilspigot.knockback.KnockbackType;
import org.apache.commons.lang.Validate;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.bukkit.util.Vector;

/**
 * Called when a player is about to receive knockback, after the profile's algorithm computed it and before it
 * is applied and sent to the client (in the same tick as the hit).
 * <p>
 * Cancelling it leaves the player's velocity untouched and sends nothing. The velocity can be replaced.
 * {@link org.bukkit.event.player.PlayerVelocityEvent} is still called afterwards with the final velocity.
 */
public class PlayerKnockbackEvent extends PlayerEvent implements Cancellable {
    private static final HandlerList handlers = new HandlerList();

    private final Entity attacker;
    private final Entity source;
    private final KnockbackType type;
    private final KnockbackProfile profile;
    private final Vector originalVelocity;
    private Vector velocity;
    private boolean cancelled;

    public PlayerKnockbackEvent(Player victim, Entity attacker, Entity source, KnockbackType type, KnockbackProfile profile, Vector originalVelocity, Vector velocity) {
        super(victim);
        this.attacker = attacker;
        this.source = source;
        this.type = type;
        this.profile = profile;
        this.originalVelocity = originalVelocity.clone();
        this.velocity = velocity.clone();
    }

    /**
     * @return who caused the hit: the attacker for melee, the shooter for projectiles
     */
    public Entity getAttacker() {
        return this.attacker;
    }

    /**
     * @return the entity that hit the player: the attacker for melee, the projectile otherwise
     */
    public Entity getSource() {
        return this.source;
    }

    public KnockbackType getKnockbackType() {
        return this.type;
    }

    /**
     * @return the profile the knockback was computed with
     */
    public KnockbackProfile getProfile() {
        return this.profile;
    }

    /**
     * @return the player's velocity before the knockback
     */
    public Vector getOriginalVelocity() {
        return this.originalVelocity.clone();
    }

    /**
     * @return the velocity the player will have after the knockback
     */
    public Vector getVelocity() {
        return this.velocity.clone();
    }

    /**
     * @param velocity the velocity the player will have after the knockback
     */
    public void setVelocity(Vector velocity) {
        Validate.notNull(velocity, "Velocity cannot be null");
        Validate.isTrue(isFinite(velocity.getX()) && isFinite(velocity.getY()) && isFinite(velocity.getZ()), "Velocity must be finite");
        this.velocity = velocity.clone();
    }

    private static boolean isFinite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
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
