package org.bukkit.event.inventory;

import org.bukkit.event.HandlerList;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

/**
 * Called when the result slot of an anvil is updated, after the server computed the repair, rename or enchantment
 * combination (RecoilSpigot backport of the Bukkit 1.9 event, same name and package). The result can be replaced,
 * e.g. to block some combinations ({@code null} leaves the slot empty) or to create custom ones.
 * <p>
 * The experience cost shown to the player is the vanilla one for the items in the anvil.
 */
public class PrepareAnvilEvent extends InventoryEvent {
    private static final HandlerList handlers = new HandlerList();
    private ItemStack result;

    public PrepareAnvilEvent(InventoryView inventory, ItemStack result) {
        super(inventory);
        this.result = result;
    }

    @Override
    public AnvilInventory getInventory() {
        return (AnvilInventory) super.getInventory();
    }

    /**
     * @return the item the result slot will show, or null if empty
     */
    public ItemStack getResult() {
        return this.result;
    }

    /**
     * @param result the item the result slot will show, or null to leave it empty
     */
    public void setResult(ItemStack result) {
        this.result = result;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
