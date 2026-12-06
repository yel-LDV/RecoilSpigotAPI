package com.recoilspigot.movement;

import org.bukkit.plugin.Plugin;

/**
 * Registers {@link MovementHandler}s. Get it with {@link com.recoilspigot.RecoilSpigot#getMovementManager()}.
 * <p>
 * Handlers are called in registration order and unregistered automatically when their plugin is disabled.
 * Registering and unregistering is only allowed on the main thread.
 */
public interface MovementManager {

    /**
     * Registers a handler.
     *
     * @param plugin  the plugin that owns the handler
     * @param handler the handler
     */
    void registerHandler(Plugin plugin, MovementHandler handler);

    /**
     * Unregisters a handler.
     *
     * @param handler the handler
     */
    void unregisterHandler(MovementHandler handler);

    /**
     * Unregisters every handler of a plugin.
     *
     * @param plugin the plugin
     */
    void unregisterHandlers(Plugin plugin);
}
