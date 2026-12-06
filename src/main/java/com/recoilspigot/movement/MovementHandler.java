package com.recoilspigot.movement;

import org.bukkit.entity.Player;

/**
 * Lightweight movement callbacks, for plugins that follow every step of their players (anti-cheats, combat tags,
 * regions, parkour...). Register it with {@link MovementManager}.
 * <p>
 * Unlike {@link org.bukkit.event.player.PlayerMoveEvent}, no event or {@link org.bukkit.Location} objects are
 * created, there is no minimum distance (every movement packet the server accepts is reported) and movement and
 * rotation are reported separately. Handlers are called on the main thread, once the server has accepted and applied
 * the movement (not for movements it rejected, e.g. "moved too quickly"), so the player is already at the new
 * position. They can't cancel it: use PlayerMoveEvent for that, or teleport the player.
 * <p>
 * Both methods do nothing by default, so implement only the ones you need. Keep them fast: they run for every
 * movement packet of every player, up to 20 times per second each.
 */
public interface MovementHandler {

    /**
     * The player's position changed.
     *
     * @param player   the player
     * @param fromX    previous x
     * @param fromY    previous y
     * @param fromZ    previous z
     * @param toX      new x
     * @param toY      new y
     * @param toZ      new z
     * @param onGround whether the client says the player is on the ground
     */
    default void onMove(Player player, double fromX, double fromY, double fromZ, double toX, double toY, double toZ, boolean onGround) {
    }

    /**
     * The player's rotation (where they look) changed.
     *
     * @param player    the player
     * @param fromYaw   previous yaw
     * @param fromPitch previous pitch
     * @param toYaw     new yaw
     * @param toPitch   new pitch
     */
    default void onRotate(Player player, float fromYaw, float fromPitch, float toYaw, float toPitch) {
    }
}
