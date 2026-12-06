package com.recoilspigot.knockback;

import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.Collection;

/**
 * Knockback profiles and algorithms. Obtain it with {@link com.recoilspigot.RecoilSpigot#getKnockbackManager()}.
 * <p>
 * The profile applied to a hit is the victim's: the one assigned to the player
 * ({@link Player.Recoil#setKnockbackProfile(KnockbackProfile)}), else the one of their world, else the default
 * profile. Profile names are case-insensitive.
 */
public interface KnockbackManager {

    /**
     * @return whether the knockback system is enabled in recoilspigot.yml. When disabled, knockback follows
     * the PandaSpigot per-world settings instead.
     */
    boolean isEnabled();

    Collection<KnockbackProfile> getProfiles();

    /**
     * @return the profile with that name, or null
     */
    KnockbackProfile getProfile(String name);

    /**
     * Creates a profile with vanilla values and saves it.
     *
     * @throws IllegalArgumentException if the name is invalid (only letters, digits, '-' and '_') or taken
     */
    KnockbackProfile createProfile(String name);

    /**
     * Creates a profile with the values of another one and saves it.
     *
     * @throws IllegalArgumentException if the name is invalid or taken
     */
    KnockbackProfile createProfile(String name, KnockbackProfile copyFrom);

    /**
     * Deletes a profile and its file. Players and worlds using it fall back to the next profile in line.
     *
     * @return false if there is no such profile
     * @throws IllegalArgumentException when trying to delete the default profile
     */
    boolean deleteProfile(String name);

    KnockbackProfile getDefaultProfile();

    /**
     * Changes the default profile until the next reload. Set {@code knockback.defaultProfile} in
     * recoilspigot.yml to make it permanent.
     */
    void setDefaultProfile(KnockbackProfile profile);

    /**
     * @return the profile assigned to the world, or null if it uses the default profile
     */
    KnockbackProfile getWorldProfile(World world);

    /**
     * Changes the profile of a world until the next reload; null restores the one from recoilspigot.yml.
     * Set {@code worlds.<name>.knockbackProfile} in recoilspigot.yml to make it permanent.
     */
    void setWorldProfile(World world, KnockbackProfile profile);

    /**
     * @return the profile that applies to hits received by the player
     */
    KnockbackProfile getEffectiveProfile(Player player);

    /**
     * @throws IllegalArgumentException if an algorithm with the same name is already registered
     */
    void registerAlgorithm(KnockbackAlgorithm algorithm);

    /**
     * Unregisters a custom algorithm. Profiles using it fall back to the vanilla algorithm.
     *
     * @return false if there is no such algorithm
     * @throws IllegalArgumentException for the built-in algorithms
     */
    boolean unregisterAlgorithm(String name);

    /**
     * @return the algorithm with that name, or null
     */
    KnockbackAlgorithm getAlgorithm(String name);

    Collection<KnockbackAlgorithm> getAlgorithms();

    /**
     * Reloads every profile from its file. Existing profile objects are updated in place.
     */
    void reload();
}
