package com.recoilspigot.knockback;

/**
 * A named set of knockback values, stored in {@code knockback/<name>.yml}.
 * <p>
 * Changes made through the setters apply to the next hit immediately; call {@link #save()} to keep them
 * after a restart. Profiles are created and obtained through the {@link KnockbackManager}; this interface
 * is not meant to be implemented by plugins.
 * <p>
 * All values are in blocks per tick (Minecraft velocity units). Modifiers are multipliers where 1.0 means
 * "no change". The exact use of each value depends on the profile's {@link #getAlgorithm() algorithm}; the
 * built-in algorithms document their formulas.
 */
public interface KnockbackProfile {

    /**
     * @return the name of this profile, also the name of its file
     */
    String getName();

    /**
     * @return the name of the {@link KnockbackAlgorithm} used by this profile
     */
    String getAlgorithm();

    /**
     * @param algorithm name of a registered {@link KnockbackAlgorithm}
     * @throws IllegalArgumentException if no algorithm with that name is registered
     */
    void setAlgorithm(String algorithm);

    // base

    /** Base horizontal knockback of a melee hit (vanilla 0.4). */
    double getHorizontal();

    void setHorizontal(double horizontal);

    /** Base vertical knockback of a melee hit (vanilla 0.4). */
    double getVertical();

    void setVertical(double vertical);

    /** Maximum upward velocity after the knockback (vanilla 0.4). */
    double getVerticalLimit();

    void setVerticalLimit(double verticalLimit);

    /** The victim's horizontal velocity is divided by this before knockback is added (vanilla 2.0). Must be positive. */
    double getFrictionHorizontal();

    void setFrictionHorizontal(double frictionHorizontal);

    /** The victim's vertical velocity is divided by this before knockback is added (vanilla 2.0). Must be positive. */
    double getFrictionVertical();

    void setFrictionVertical(double frictionVertical);

    /** Horizontal knockback added per extra level (sprinting and the Knockback enchantment, vanilla 0.5). */
    double getExtraHorizontal();

    void setExtraHorizontal(double extraHorizontal);

    /** Vertical knockback added once when there is at least one extra level (vanilla 0.1). */
    double getExtraVertical();

    void setExtraVertical(double extraVertical);

    // modifiers

    /** Horizontal multiplier when the victim is on the ground. */
    double getOnGroundHorizontal();

    void setOnGroundHorizontal(double onGroundHorizontal);

    /** Vertical multiplier when the victim is on the ground. */
    double getOnGroundVertical();

    void setOnGroundVertical(double onGroundVertical);

    /** Horizontal multiplier when the victim is in the air. */
    double getInAirHorizontal();

    void setInAirHorizontal(double inAirHorizontal);

    /** Vertical multiplier when the victim is in the air. */
    double getInAirVertical();

    void setInAirVertical(double inAirVertical);

    /** Horizontal multiplier for melee hits from a sprinting attacker. */
    double getSprintingHorizontal();

    void setSprintingHorizontal(double sprintingHorizontal);

    /** Vertical multiplier for melee hits from a sprinting attacker. */
    double getSprintingVertical();

    void setSprintingVertical(double sprintingVertical);

    /** Extra levels granted per level of the Knockback enchantment (vanilla 1.0; 0 ignores the enchantment). */
    double getEnchantmentMultiplier();

    void setEnchantmentMultiplier(double enchantmentMultiplier);

    // projectiles

    /** Base horizontal knockback of a fishing rod hook (vanilla 0.4). */
    double getRodHorizontal();

    void setRodHorizontal(double rodHorizontal);

    /** Base vertical knockback of a fishing rod hook (vanilla 0.4). */
    double getRodVertical();

    void setRodVertical(double rodVertical);

    /** Base horizontal knockback of an arrow (vanilla 0.4). */
    double getBowHorizontal();

    void setBowHorizontal(double bowHorizontal);

    /** Base vertical knockback of an arrow (vanilla 0.4). */
    double getBowVertical();

    void setBowVertical(double bowVertical);

    /** Horizontal knockback added per Punch level (vanilla 0.6). */
    double getPunchHorizontal();

    void setPunchHorizontal(double punchHorizontal);

    /** Vertical knockback added once for arrows with Punch (vanilla 0.1). */
    double getPunchVertical();

    void setPunchVertical(double punchVertical);

    /** Base horizontal knockback of a snowball (vanilla 0.4). */
    double getSnowballHorizontal();

    void setSnowballHorizontal(double snowballHorizontal);

    /** Base vertical knockback of a snowball (vanilla 0.4). */
    double getSnowballVertical();

    void setSnowballVertical(double snowballVertical);

    /** Base horizontal knockback of an egg (vanilla 0.4). */
    double getEggHorizontal();

    void setEggHorizontal(double eggHorizontal);

    /** Base vertical knockback of an egg (vanilla 0.4). */
    double getEggVertical();

    void setEggVertical(double eggVertical);

    // range reduction (advanced algorithm)

    /** Horizontal distance, in blocks, from which melee knockback starts being reduced. */
    double getRangeReductionStart();

    void setRangeReductionStart(double rangeReductionStart);

    /** Fraction of the horizontal knockback removed per block beyond the start (0 disables the reduction). */
    double getRangeReductionFactor();

    void setRangeReductionFactor(double rangeReductionFactor);

    /** Largest fraction of the horizontal knockback the range reduction may remove (0 to 1). */
    double getRangeReductionMaximum();

    void setRangeReductionMaximum(double rangeReductionMaximum);

    // hit delay

    /**
     * Ticks a player stays invulnerable after taking damage (vanilla 20; hits during the second half only deal
     * the extra damage, without knockback). -1 keeps the player's own value
     * ({@link org.bukkit.entity.LivingEntity#getMaximumNoDamageTicks()}), so plugins that set it still work.
     */
    int getHitDelay();

    /**
     * @param hitDelay invulnerability ticks after damage, or -1 to keep the player's own value
     */
    void setHitDelay(int hitDelay);

    /**
     * Ticks a player stays invulnerable after being hit by an arrow. -1 (the default) uses {@link #getHitDelay()} like
     * every other hit. Hits are always compared with the window the last hit actually applied, so a second hit during
     * the second half of an arrow's window only deals the extra damage, whatever the melee hit delay is.
     *
     * @return the invulnerability ticks after an arrow hit, or -1 to use the hit delay
     */
    int getArrowHitDelay();

    /**
     * @param arrowHitDelay invulnerability ticks after an arrow hit, or -1 to use the hit delay
     * @throws IllegalArgumentException if less than -1
     * @see #getArrowHitDelay()
     */
    void setArrowHitDelay(int arrowHitDelay);

    // self hits

    /**
     * Whether a player hit by their own projectile (bow boosting with Punch, a snowball or egg thrown upwards) is
     * pushed straight: along the direction they faced when they fired an arrow, or else along the projectile's flight.
     * The shooter and the victim are at the same place, so there is no direction from one to the other: vanilla picks
     * a random one for the base knockback, which pushes the player sideways. False (vanilla) by default.
     *
     * @return whether self hits use the projectile's direction
     */
    boolean isLinearSelfHits();

    /**
     * @param linearSelfHits whether self hits use the projectile's direction
     * @see #isLinearSelfHits()
     */
    void setLinearSelfHits(boolean linearSelfHits);

    // projectile direction

    /**
     * Whether the base knockback of projectile hits on others (arrows, fishing rod hooks, snowballs, eggs) goes along
     * the projectile's flight, like the Punch knockback, instead of from wherever the shooter stands when it lands to
     * the victim, as in vanilla. With vanilla's direction, a shooter who moves after firing knocks the victim
     * sideways. False (vanilla) by default; the standard and advanced algorithms always use the projectile's flight.
     *
     * @return whether projectile hits push along the projectile's flight
     */
    boolean isProjectileFlightDirection();

    /**
     * @param projectileFlightDirection whether projectile hits push along the projectile's flight
     * @see #isProjectileFlightDirection()
     */
    void setProjectileFlightDirection(boolean projectileFlightDirection);

    // height difference limit

    /**
     * How many blocks the victim's feet may be above the attacker's before hits stop lifting them: past that, the
     * upward velocity of the knockback is multiplied by {@link #getHeightDifferenceVertical()}. Keeps combos from
     * carrying the victim higher and higher. Applied after the algorithm, to every hit except self hits. 0 disables
     * it (vanilla, the default).
     *
     * @return the height difference limit in blocks, or 0 if disabled
     */
    double getHeightDifferenceLimit();

    /**
     * @param heightDifferenceLimit the limit in blocks, 0 to disable it
     * @throws IllegalArgumentException if negative
     * @see #getHeightDifferenceLimit()
     */
    void setHeightDifferenceLimit(double heightDifferenceLimit);

    /**
     * Multiplier for the upward velocity of a hit when the victim is more than {@link #getHeightDifferenceLimit()}
     * blocks above the attacker: 0 (the default) means the hit doesn't lift them at all, 1 means no change. The
     * horizontal knockback is not affected.
     *
     * @return the multiplier
     */
    double getHeightDifferenceVertical();

    /**
     * @param heightDifferenceVertical the multiplier, at least 0
     * @throws IllegalArgumentException if negative
     * @see #getHeightDifferenceVertical()
     */
    void setHeightDifferenceVertical(double heightDifferenceVertical);

    /**
     * Writes this profile to its file.
     */
    void save();

    // helpers for algorithms

    /**
     * @return the base horizontal knockback for the given cause
     */
    default double getHorizontal(KnockbackType type) {
        switch (type) {
            case FISHING_ROD:
                return this.getRodHorizontal();
            case ARROW:
                return this.getBowHorizontal();
            case SNOWBALL:
                return this.getSnowballHorizontal();
            case EGG:
                return this.getEggHorizontal();
            default:
                return this.getHorizontal();
        }
    }

    /**
     * @return the base vertical knockback for the given cause
     */
    default double getVertical(KnockbackType type) {
        switch (type) {
            case FISHING_ROD:
                return this.getRodVertical();
            case ARROW:
                return this.getBowVertical();
            case SNOWBALL:
                return this.getSnowballVertical();
            case EGG:
                return this.getEggVertical();
            default:
                return this.getVertical();
        }
    }

    /**
     * @return the horizontal knockback per extra level for the given cause (sprint/enchantment for melee,
     * Punch for arrows, none otherwise)
     */
    default double getExtraHorizontal(KnockbackType type) {
        switch (type) {
            case MELEE:
                return this.getExtraHorizontal();
            case ARROW:
                return this.getPunchHorizontal();
            default:
                return 0.0D;
        }
    }

    /**
     * @return the vertical knockback added when there are extra levels, for the given cause
     */
    default double getExtraVertical(KnockbackType type) {
        switch (type) {
            case MELEE:
                return this.getExtraVertical();
            case ARROW:
                return this.getPunchVertical();
            default:
                return 0.0D;
        }
    }
}
