package com.recoilspigot.knockback;

import org.bukkit.util.Vector;

/**
 * Turns a hit into the victim's new velocity.
 * <p>
 * Register custom algorithms with {@link KnockbackManager#registerAlgorithm(KnockbackAlgorithm)} and select
 * them in a profile with {@link KnockbackProfile#setAlgorithm(String)}. Algorithms run on the main thread,
 * once per hit, and must not modify the victim themselves: the server applies the returned velocity, calls
 * the {@link com.recoilspigot.event.player.PlayerKnockbackEvent} and sends it to the client.
 *
 * @see com.recoilspigot.knockback.algorithm.VanillaKnockbackAlgorithm
 * @see com.recoilspigot.knockback.algorithm.StandardKnockbackAlgorithm
 * @see com.recoilspigot.knockback.algorithm.AdvancedKnockbackAlgorithm
 */
public interface KnockbackAlgorithm {

    /**
     * @return unique, case-insensitive name used in profiles
     */
    String getName();

    /**
     * @param context the hit
     * @return the victim's velocity after the knockback (a new vector; {@link KnockbackContext#getVelocity()}
     * may be modified and returned)
     */
    Vector calculate(KnockbackContext context);
}
