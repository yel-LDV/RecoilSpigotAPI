package com.recoilspigot.knockback;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

/**
 * Everything a {@link KnockbackAlgorithm} knows about one hit. Vectors returned are copies.
 */
public interface KnockbackContext {

    /**
     * @return the player receiving the knockback
     */
    Player getVictim();

    /**
     * @return who caused the hit: the attacker for melee, the shooter for projectiles, or the projectile
     * itself when it has no shooter
     */
    Entity getAttacker();

    /**
     * @return the entity that hit the victim: the attacker for melee, the projectile otherwise
     */
    Entity getSource();

    KnockbackType getType();

    /**
     * @return the profile that applies to this hit (the victim's effective profile)
     */
    KnockbackProfile getProfile();

    /**
     * @return the victim's velocity before this knockback
     */
    Vector getVelocity();

    /**
     * @return horizontal unit vector (y = 0) pointing from the attacker's position to the victim. When the victim is
     * the attacker (their own projectile) it is, with {@link KnockbackProfile#isLinearSelfHits() linear self hits},
     * where they faced when they fired an arrow or else the projectile's direction; otherwise a random one like
     * vanilla
     */
    Vector getDirection();

    /**
     * @return horizontal unit vector (y = 0) of the hit itself: where the attacker is looking for melee
     * hits, the projectile's travel direction for projectiles, {@link #getDirection()} otherwise
     */
    Vector getSourceDirection();

    /**
     * @return false when the victim's knockback resistance cancelled the base knockback of this hit
     * (vanilla then still applies the extra knockback)
     */
    boolean isBaseKnockback();

    /**
     * @return level of the attacker's Knockback enchantment for melee hits, of the arrow's Punch for
     * arrows, 0 otherwise
     */
    int getEnchantmentLevel();

    /**
     * @return whether the attacker was sprinting when the hit started (melee only)
     */
    boolean isAttackerSprinting();

    /**
     * @return whether the victim was on the ground, as reported by their client
     */
    boolean isVictimOnGround();

    /**
     * @return horizontal distance between attacker and victim, in blocks
     */
    double getDistance();

    // helpers

    /**
     * @return the horizontal multiplier from the profile's modifiers: on ground or in air, times the
     * sprinting modifier for melee hits from a sprinting attacker
     */
    default double getHorizontalModifier() {
        KnockbackProfile profile = this.getProfile();
        double modifier = this.isVictimOnGround() ? profile.getOnGroundHorizontal() : profile.getInAirHorizontal();
        if (this.getType() == KnockbackType.MELEE && this.isAttackerSprinting()) {
            modifier *= profile.getSprintingHorizontal();
        }
        return modifier;
    }

    /**
     * @return the vertical multiplier from the profile's modifiers, like {@link #getHorizontalModifier()}
     */
    default double getVerticalModifier() {
        KnockbackProfile profile = this.getProfile();
        double modifier = this.isVictimOnGround() ? profile.getOnGroundVertical() : profile.getInAirVertical();
        if (this.getType() == KnockbackType.MELEE && this.isAttackerSprinting()) {
            modifier *= profile.getSprintingVertical();
        }
        return modifier;
    }

    /**
     * @return extra knockback levels: for melee, {@code enchantmentLevel * enchantmentMultiplier + (sprinting ? 1 : 0)};
     * for arrows, the Punch level; 0 otherwise
     */
    default double getExtraLevels() {
        switch (this.getType()) {
            case MELEE:
                return this.getEnchantmentLevel() * this.getProfile().getEnchantmentMultiplier() + (this.isAttackerSprinting() ? 1 : 0);
            case ARROW:
                return this.getEnchantmentLevel();
            default:
                return 0.0D;
        }
    }
}
