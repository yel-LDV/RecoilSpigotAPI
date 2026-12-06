package com.recoilspigot.knockback;

/**
 * What caused a knockback.
 */
public enum KnockbackType {
    /**
     * A melee hit from a player or a mob.
     */
    MELEE,
    /**
     * A fishing rod hook hitting the player.
     */
    FISHING_ROD,
    /**
     * An arrow. Punch levels are applied as extra knockback.
     */
    ARROW,
    /**
     * A thrown snowball.
     */
    SNOWBALL,
    /**
     * A thrown egg.
     */
    EGG,
    /**
     * Anything else that deals knockback through damage (explosions, thorns, other projectiles).
     * Uses the melee base values.
     */
    OTHER
}
