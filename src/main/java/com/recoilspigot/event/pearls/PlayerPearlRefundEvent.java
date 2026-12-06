package com.recoilspigot.event.pearls;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.bukkit.util.Vector;

/**
 * Called when an ender pearl cannot be used: before a consumed pearl is given back to its thrower (or dropped on
 * the ground if their inventory is full), or before a rejected launch is reported when the pearl was never consumed.
 * See {@link PearlRefundReason}.
 * <p>
 * Cancelling it prevents an already-consumed pearl from being given back. A pearl rejected at launch was never
 * consumed, so cancelling that event only suppresses its message and never adds a second pearl. Setting the message
 * to {@code null} suppresses only the notice; it does not cancel an otherwise valid refund.
 */
public class PlayerPearlRefundEvent extends PlayerEvent implements Cancellable {
    private static final HandlerList handlers = new HandlerList();

    private final EnderPearl pearl;
    private final PearlRefundReason reason;
    private final Block offendingBlock;
    private final Location launchLocation;
    private final Vector direction;
    private final double distance;
    private final int ticks;
    private boolean cancelled;
    private String message;

    public PlayerPearlRefundEvent(Player player, EnderPearl pearl, PearlRefundReason reason, Block offendingBlock,
            Location launchLocation, Vector direction, double distance, int ticks, String message) {
        super(player);
        this.pearl = pearl;
        this.reason = reason;
        this.offendingBlock = offendingBlock;
        this.launchLocation = launchLocation;
        this.direction = direction;
        this.distance = distance;
        this.ticks = ticks;
        this.message = message;
    }

    /**
     * @return the pearl involved in the refund; for {@link PearlRefundReason#UNSAFE_LAUNCH} it is the pearl that
     *         was about to be thrown, which never reached the world
     */
    public EnderPearl getPearl() {
        return this.pearl;
    }

    /**
     * @return why the pearl is being given back
     */
    public PearlRefundReason getReason() {
        return this.reason;
    }

    /**
     * @return the block the refund is about: where the pearl would have spawned for an unsafe launch, or what it
     *         hit for an unsafe landing or a too-close impact; null when there isn't one (a cancelled teleport, or
     *         an entity hit)
     */
    public Block getOffendingBlock() {
        return this.offendingBlock;
    }

    /**
     * @return where the pearl was launched from, or null when the throw was cancelled before it happened
     */
    public Location getLaunchLocation() {
        return this.launchLocation;
    }

    /**
     * @return the direction the pearl was launched in, or null when there was no pearl
     */
    public Vector getDirection() {
        return this.direction == null ? null : this.direction.clone();
    }

    /**
     * @return how far the pearl travelled from the launch location, in blocks (0 when it never flew)
     */
    public double getDistance() {
        return this.distance;
    }

    /**
     * @return how many ticks passed between the launch and the refund (0 when it never flew)
     */
    public int getTicks() {
        return this.ticks;
    }

    /**
     * @return the message the player will be told, or null/empty when they will be told nothing
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * Replaces the message the player is told, already coloured with '&amp;' codes. This does not cancel the refund.
     *
     * @param message the message, or {@code null} / an empty string to tell the player nothing
     */
    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    /**
     * Cancelling it stops a consumed pearl from being returned or dropped. A pearl rejected before launch was never
     * consumed, so cancellation does not remove it or add another one.
     */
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
