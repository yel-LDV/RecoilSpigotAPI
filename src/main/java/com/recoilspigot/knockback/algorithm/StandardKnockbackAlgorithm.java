package com.recoilspigot.knockback.algorithm;

import com.recoilspigot.knockback.KnockbackAlgorithm;
import com.recoilspigot.knockback.KnockbackContext;
import com.recoilspigot.knockback.KnockbackProfile;
import com.recoilspigot.knockback.KnockbackType;
import org.bukkit.util.Vector;

/**
 * Single-step formula used by most PvP servers: base and extra knockback share one direction and the
 * vertical limit caps the total.
 * <pre>
 * dir = attacker → victim for melee and other causes, the projectile's travel direction for projectiles
 * H = (base ? horizontal(type) : 0) + levels * extraHorizontal(type)
 * V = (base ? vertical(type)   : 0) + (levels &gt; 0 ? extraVertical(type) : 0)
 * if base: v.x /= frictionHorizontal, v.y /= frictionVertical, v.z /= frictionHorizontal
 * v.x += dir.x * H * modH
 * v.y += V * modV
 * v.z += dir.z * H * modH
 * v.y = min(v.y, verticalLimit)
 * </pre>
 * Unlike vanilla, where the attacker looks doesn't change the direction of sprint knockback, and sprint
 * hits can't go higher than {@code verticalLimit}.
 */
public class StandardKnockbackAlgorithm implements KnockbackAlgorithm {
    public static final String NAME = "standard";

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public Vector calculate(KnockbackContext context) {
        return this.calculate(context, 1.0D);
    }

    /**
     * @param horizontalScale extra multiplier for the horizontal knockback, used by subclasses
     */
    protected Vector calculate(KnockbackContext context, double horizontalScale) {
        KnockbackProfile profile = context.getProfile();
        KnockbackType type = context.getType();
        Vector velocity = this.initialVelocity(context);
        Vector direction = type == KnockbackType.MELEE || type == KnockbackType.OTHER ? context.getDirection() : context.getSourceDirection();
        double levels = context.getExtraLevels();

        double horizontal = 0.0D;
        double vertical = 0.0D;
        if (context.isBaseKnockback()) {
            velocity.setX(velocity.getX() / profile.getFrictionHorizontal());
            velocity.setY(velocity.getY() / profile.getFrictionVertical());
            velocity.setZ(velocity.getZ() / profile.getFrictionHorizontal());
            horizontal += profile.getHorizontal(type);
            vertical += profile.getVertical(type);
        }
        if (levels > 0.0D) {
            horizontal += levels * profile.getExtraHorizontal(type);
            vertical += profile.getExtraVertical(type);
        }

        horizontal *= context.getHorizontalModifier() * horizontalScale;
        velocity.setX(velocity.getX() + direction.getX() * horizontal);
        velocity.setY(velocity.getY() + vertical * context.getVerticalModifier());
        velocity.setZ(velocity.getZ() + direction.getZ() * horizontal);
        if (velocity.getY() > profile.getVerticalLimit()) {
            velocity.setY(profile.getVerticalLimit());
        }
        return velocity;
    }

    /**
     * @return the velocity the knockback is added to
     */
    protected Vector initialVelocity(KnockbackContext context) {
        return context.getVelocity();
    }
}
