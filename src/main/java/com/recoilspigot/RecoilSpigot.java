package com.recoilspigot;

import com.recoilspigot.knockback.KnockbackManager;
import com.recoilspigot.movement.MovementManager;
import com.recoilspigot.packet.PacketManager;
import com.recoilspigot.settings.SettingsManager;

/**
 * Entry point to the RecoilSpigot API.
 */
public final class RecoilSpigot {
    private static KnockbackManager knockbackManager;
    private static PacketManager packetManager;
    private static MovementManager movementManager;
    private static SettingsManager settingsManager;

    private RecoilSpigot() {
    }

    /**
     * @return the knockback manager; available from plugin loading onwards
     */
    public static KnockbackManager getKnockbackManager() {
        return knockbackManager;
    }

    /**
     * @return the packet manager, to intercept packets sent to and by players; available from plugin loading onwards
     */
    public static PacketManager getPacketManager() {
        return packetManager;
    }

    /**
     * @return the movement manager, for lightweight movement callbacks; available from plugin loading onwards
     */
    public static MovementManager getMovementManager() {
        return movementManager;
    }

    /**
     * @return the settings manager, to read and change any option of recoilspigot.yml; available from plugin loading
     *         onwards
     */
    public static SettingsManager getSettingsManager() {
        return settingsManager;
    }

    /**
     * Only for use by the server implementation.
     *
     * @param manager the knockback manager
     * @throws UnsupportedOperationException if already set
     */
    public static void setKnockbackManager(KnockbackManager manager) {
        if (knockbackManager != null) {
            throw new UnsupportedOperationException("Cannot redefine singleton KnockbackManager");
        }
        knockbackManager = manager;
    }

    /**
     * Only for use by the server implementation.
     *
     * @param manager the packet manager
     * @throws UnsupportedOperationException if already set
     */
    public static void setPacketManager(PacketManager manager) {
        if (packetManager != null) {
            throw new UnsupportedOperationException("Cannot redefine singleton PacketManager");
        }
        packetManager = manager;
    }

    /**
     * Only for use by the server implementation.
     *
     * @param manager the movement manager
     * @throws UnsupportedOperationException if already set
     */
    public static void setMovementManager(MovementManager manager) {
        if (movementManager != null) {
            throw new UnsupportedOperationException("Cannot redefine singleton MovementManager");
        }
        movementManager = manager;
    }

    /**
     * Only for use by the server implementation.
     *
     * @param manager the settings manager
     * @throws UnsupportedOperationException if already set
     */
    public static void setSettingsManager(SettingsManager manager) {
        if (settingsManager != null) {
            throw new UnsupportedOperationException("Cannot redefine singleton SettingsManager");
        }
        settingsManager = manager;
    }
}
