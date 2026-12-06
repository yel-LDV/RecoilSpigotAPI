package org.bukkit.event.player;

import org.bukkit.entity.Arrow;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;

/**
 * Called when a player is about to pick up an arrow stuck in the ground (RecoilSpigot backport of the Bukkit 1.12
 * event, same name and package).
 * <p>
 * It is a {@link PlayerPickupItemEvent}, like the event CraftBukkit 1.8 already called for arrows, so listeners of
 * that event keep receiving it; listen to this one to handle only arrows. Cancelling it leaves the arrow where it is.
 */
public class PlayerPickupArrowEvent extends PlayerPickupItemEvent {
    private final Arrow arrow;

    public PlayerPickupArrowEvent(Player player, Item item, Arrow arrow) {
        super(player, item, 0);
        this.arrow = arrow;
    }

    /**
     * @return the arrow being picked up; {@link #getItem()} is a temporary item that stands for it
     */
    public Arrow getArrow() {
        return this.arrow;
    }
}
