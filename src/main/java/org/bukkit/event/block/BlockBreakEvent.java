package org.bukkit.event.block;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

/**
 * Called when a block is broken by a player.
 * <p>
 * If you wish to have the block drop experience, you must set the experience
 * value above 0. By default, experience will be set in the event if:
 * <ol>
 * <li>The player is not in creative or adventure mode
 * <li>The player can loot the block (ie: does not destroy it completely, by
 *     using the correct tool)
 * <li>The player does not have silk touch
 * <li>The block drops experience in vanilla Minecraft
 * </ol>
 * <p>
 * Note:
 * Plugins wanting to simulate a traditional block drop should set the block
 * to air and utilize their own methods for determining what the default drop
 * for the block being broken is and what to do about it, if anything.
 * <p>
 * If a Block Break event is cancelled, the block will not break and
 * experience will not drop.
 */
public class BlockBreakEvent extends BlockExpEvent implements Cancellable {
    private final Player player;
    private boolean cancel;
    private boolean dropItems = true; // RecoilSpigot - BlockBreakEvent item drops toggle

    public BlockBreakEvent(final Block theBlock, final Player player) {
        super(theBlock, 0);

        this.player = player;
    }

    /**
     * Gets the Player that is breaking the block involved in this event.
     *
     * @return The Player that is breaking the block involved in this event
     */
    public Player getPlayer() {
        return player;
    }

    public boolean isCancelled() {
        return cancel;
    }

    // RecoilSpigot start - BlockBreakEvent item drops toggle
    /**
     * Sets whether the block drops the items it normally drops when broken (same method as in Bukkit 1.12). The
     * contents of containers (chests, furnaces...) are dropped either way; the experience is controlled by
     * {@link #setExpToDrop(int)}.
     *
     * @param dropItems whether the block drops its items
     */
    public void setDropItems(boolean dropItems) {
        this.dropItems = dropItems;
    }

    /**
     * @return whether the block drops the items it normally drops (true unless changed)
     */
    public boolean isDropItems() {
        return this.dropItems;
    }
    // RecoilSpigot end

    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}
