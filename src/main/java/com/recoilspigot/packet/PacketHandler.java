package com.recoilspigot.packet;

/**
 * Receives the play packets exchanged with players, to inspect, modify or cancel them without touching Netty or
 * using ProtocolLib. Register it with {@link PacketManager}, for every player or for a single one.
 * <p>
 * <b>Threads:</b> handlers are called on the thread that handles the packet, not on the main thread:
 * {@link #onReceive} on the player's network thread, before the server processes the packet (which then usually
 * happens on the main thread), and {@link #onSend} on the thread that sends it (usually the main thread, but also
 * network threads, the entity tracker threads when {@code performance.entityTracker.parallel} is enabled, or plugin
 * threads). Handlers must be thread-safe and fast; don't call the Bukkit API from them unless it's documented as
 * thread-safe, schedule a task instead.
 * <p>
 * Both methods do nothing by default, so implement only the ones you need.
 *
 * <pre>{@code
 * RecoilSpigot.getPacketManager().registerHandler(plugin, new PacketHandler() {
 *     public void onSend(PacketEvent event) {
 *         if (event.getType() == PacketType.OUT_NAMED_SOUND_EFFECT
 *                 && "random.orb".equals(event.read(String.class, 0))) {
 *             event.setCancelled(true); // no experience orb sounds
 *         }
 *     }
 * });
 * }</pre>
 */
public interface PacketHandler {

    /**
     * Called for each play packet a player sends, before the server handles it. Cancelling the event drops the
     * packet: the server never sees it.
     *
     * @param event the packet and its sender
     */
    default void onReceive(PacketEvent event) {
    }

    /**
     * Called for each play packet sent to a player, before it's written to the connection. Cancelling the event
     * drops the packet: the client never gets it.
     *
     * @param event the packet and its receiver
     */
    default void onSend(PacketEvent event) {
    }
}
