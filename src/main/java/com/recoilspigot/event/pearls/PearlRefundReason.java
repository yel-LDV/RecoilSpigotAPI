package com.recoilspigot.event.pearls;

/**
 * Why an ender pearl was given back to its thrower.
 */
public enum PearlRefundReason {
    /**
     * The pearl was cancelled before it was created (the thrower was standing inside a block and the
     * server refunded the pearl instead of launching it).
     */
    UNSAFE_LAUNCH,
    /**
     * The pearl landed somewhere the thrower wouldn't fit (inside a block, in the void, outside the
     * world border...).
     */
    UNSAFE_LANDING,
    /**
     * The pearl hit a block right next to the thrower, so it would only teleport them in place (or a
     * fraction of a block), wasting the pearl.
     */
    TOO_CLOSE,
    /**
     * A plugin cancelled the teleport the pearl would have caused.
     */
    CANCELLED_TELEPORT,
    /**
     * The pearl was thrown straight down at the ground beneath the thrower's feet, so it would only
     * teleport them in place, wasting the pearl.
     */
    THROWN_AT_GROUND
}
