package com.recoilspigot.event.pearls;

import org.bukkit.Location;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;

/**
 * Called when an ender pearl that has no safe landing can be resolved to a nearby spot the thrower could have
 * reached, instead of being refunded: see {@link PearlResolveContext}. Fired with {@code pearls.gapResolution}
 * (context {@link PearlResolveContext#GAP}) or, when that finds nothing, with {@code pearls.leniency} (open fence
 * gates). The destination is always at the same height as the unsafe landing (no vertical movement).
 * <p>
 * By default the pearl is resolved ({@link PearlResolveAction#RESOLVE}). Cancelling it, or setting the action to
 * {@link PearlResolveAction#REFUND}, refunds the pearl instead: {@link PlayerPearlRefundEvent} is then fired.
 */
public class PlayerEnderPearlResolveEvent extends PlayerEvent implements Cancellable {
    private static final HandlerList handlers = new HandlerList();

    private final EnderPearl pearl;
    private final PearlResolveContext context;
    private final Location landingLocation;
    private final Location destination;
    private final double distance;
    private final int ticks;
    private boolean cancelled;

    public PlayerEnderPearlResolveEvent(Player player, EnderPearl pearl, PearlResolveContext context,
            Location landingLocation, Location destination, double distance, int ticks) {
        super(player);
        this.pearl = pearl;
        this.context = context;
        this.landingLocation = landingLocation;
        this.destination = destination;
        this.distance = distance;
        this.ticks = ticks;
    }

    /**
     * @return the pearl being resolved
     */
    public EnderPearl getPearl() {
        return this.pearl;
    }

    /**
     * @return why the pearl can be resolved
     */
    public PearlResolveContext getContext() {
        return this.context;
    }

    /**
     * @return where the pearl would have landed without the resolution (inside a block)
     */
    public Location getLandingLocation() {
        return this.landingLocation;
    }

    /**
     * @return the spot the thrower is teleported to if the pearl is resolved
     */
    public Location getDestination() {
        return this.destination;
    }

    /**
     * @return how far the pearl travelled from the launch location, in blocks
     */
    public double getDistance() {
        return this.distance;
    }

    /**
     * @return how many ticks passed between the launch and the resolution
     */
    public int getTicks() {
        return this.ticks;
    }

    /**
     * @return what will happen with the pearl
     */
    public PearlResolveAction getAction() {
        return this.cancelled ? PearlResolveAction.REFUND : PearlResolveAction.RESOLVE;
    }

    /**
     * Sets what will happen with the pearl.
     *
     * @param action {@link PearlResolveAction#RESOLVE} to teleport the thrower to the resolved spot, or
     *               {@link PearlResolveAction#REFUND} to refund the pearl
     */
    public void setAction(PearlResolveAction action) {
        this.cancelled = action == PearlResolveAction.REFUND;
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

    /**
     * Cancelling it refunds the pearl instead of resolving it.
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
