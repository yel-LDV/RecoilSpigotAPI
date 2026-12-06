package com.recoilspigot.knockback.algorithm;

import com.recoilspigot.knockback.KnockbackContext;
import com.recoilspigot.knockback.KnockbackProfile;
import com.recoilspigot.knockback.KnockbackType;
import org.bukkit.util.Vector;

/**
 * {@link StandardKnockbackAlgorithm} with two additions:
 * <pre>
 * 1. range reduction, melee only:
 *    if rangeReductionFactor &gt; 0 and distance &gt; rangeReductionStart:
 *        H *= 1 - min((distance - rangeReductionStart) * rangeReductionFactor, rangeReductionMaximum)
 * 2. clean vertical start: when the victim is on the ground, a downward vertical velocity is treated as 0
 *    before friction. The server keeps applying gravity to grounded players, so vanilla effectively
 *    starts from about -0.078 and every ground hit is slightly lower than {@code vertical}; here the
 *    height of a ground hit is exactly {@code vertical * modV} (up to {@code verticalLimit}).
 * </pre>
 */
public class AdvancedKnockbackAlgorithm extends StandardKnockbackAlgorithm {
    public static final String NAME = "advanced";

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public Vector calculate(KnockbackContext context) {
        KnockbackProfile profile = context.getProfile();
        double scale = 1.0D;
        if (context.getType() == KnockbackType.MELEE && profile.getRangeReductionFactor() > 0.0D && context.getDistance() > profile.getRangeReductionStart()) {
            double reduction = (context.getDistance() - profile.getRangeReductionStart()) * profile.getRangeReductionFactor();
            scale = 1.0D - Math.max(0.0D, Math.min(reduction, profile.getRangeReductionMaximum()));
        }
        return this.calculate(context, scale);
    }

    @Override
    protected Vector initialVelocity(KnockbackContext context) {
        Vector velocity = context.getVelocity();
        if (context.isVictimOnGround() && velocity.getY() < 0.0D) {
            velocity.setY(0.0D);
        }
        return velocity;
    }
}
