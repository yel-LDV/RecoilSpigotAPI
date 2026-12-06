package com.recoilspigot.packet;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/**
 * Registers {@link PacketHandler}s. Get it with {@link com.recoilspigot.RecoilSpigot#getPacketManager()}.
 * <p>
 * Handlers are called in registration order, those of every player first and then those of the player. They are
 * unregistered automatically when their plugin is disabled, and per-player handlers also when that player quits.
 * Only play packets reach handlers (not the handshake, status or login ones).
 */
public interface PacketManager {

    /**
     * Registers a handler for the packets of every player.
     *
     * @param plugin  the plugin that owns the handler
     * @param handler the handler
     */
    void registerHandler(Plugin plugin, PacketHandler handler);

    /**
     * Registers a handler for the packets of one player, until they quit or the plugin is disabled.
     *
     * @param plugin  the plugin that owns the handler
     * @param player  the player whose packets the handler receives
     * @param handler the handler
     */
    void registerHandler(Plugin plugin, Player player, PacketHandler handler);

    /**
     * Unregisters a handler, for every player it was registered for.
     *
     * @param handler the handler
     */
    void unregisterHandler(PacketHandler handler);

    /**
     * Unregisters every handler of a plugin.
     *
     * @param plugin the plugin
     */
    void unregisterHandlers(Plugin plugin);
}
