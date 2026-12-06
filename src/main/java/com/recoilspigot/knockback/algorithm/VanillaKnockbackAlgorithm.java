package com.recoilspigot.knockback.algorithm;

import com.recoilspigot.knockback.KnockbackAlgorithm;
import com.recoilspigot.knockback.KnockbackContext;
import com.recoilspigot.knockback.KnockbackProfile;
import com.recoilspigot.knockback.KnockbackType;
import org.bukkit.util.Vector;

/**
 * The 1.8 formula, with every constant taken from the profile. With the default values it gives the same
 * velocity as vanilla. Two steps, in the vanilla order:
 * <pre>
 * 1. base (skipped when knockback resistance cancels it)
 *    v.x = v.x / frictionHorizontal + dir.x * horizontal(type) * modH
 *    v.y = v.y / frictionVertical   + vertical(type) * modV
 *    v.z = v.z / frictionHorizontal + dir.z * horizontal(type) * modH
 *    v.y = min(v.y, verticalLimit)
 * 2. extra, if levels &gt; 0 (added after the limit, so sprint hits can exceed it)
 *    v.x += hit.x * levels * extraHorizontal(type) * modH
 *    v.y += extraVertical(type) * modV
 *    v.z += hit.z * levels * extraHorizontal(type) * modH
 * </pre>
 * {@code dir} points from the attacker (or shooter) to the victim, {@code hit} is where the attacker looks
 * (melee) or where the arrow travels (Punch). {@code modH}/{@code modV} are
 * {@link KnockbackContext#getHorizontalModifier()}/{@link KnockbackContext#getVerticalModifier()} and
 * {@code levels} is {@link KnockbackContext#getExtraLevels()}.
 */
public class VanillaKnockbackAlgorithm implements KnockbackAlgorithm {
    public static final String NAME = "vanilla";

    @Override
    public String getName() {
        return NAME;
    }

    @Override
    public Vector calculate(KnockbackContext context) {
        KnockbackProfile profile = context.getProfile();
        KnockbackType type = context.getType();
        Vector velocity = context.getVelocity();
        double horizontalModifier = context.getHorizontalModifier();
        double verticalModifier = context.getVerticalModifier();

        if (context.isBaseKnockback()) {
            Vector direction = context.getDirection();
            double horizontal = profile.getHorizontal(type) * horizontalModifier;
            velocity.setX(velocity.getX() / profile.getFrictionHorizontal() + direction.getX() * horizontal);
            velocity.setY(velocity.getY() / profile.getFrictionVertical() + profile.getVertical(type) * verticalModifier);
            velocity.setZ(velocity.getZ() / profile.getFrictionHorizontal() + direction.getZ() * horizontal);
            if (velocity.getY() > profile.getVerticalLimit()) {
                velocity.setY(profile.getVerticalLimit());
            }
        }

        double levels = context.getExtraLevels();
        if (levels > 0.0D) {
            Vector hit = context.getSourceDirection();
            double extra = levels * profile.getExtraHorizontal(type) * horizontalModifier;
            velocity.setX(velocity.getX() + hit.getX() * extra);
            velocity.setY(velocity.getY() + profile.getExtraVertical(type) * verticalModifier);
            velocity.setZ(velocity.getZ() + hit.getZ() * extra);
        }
        return velocity;
    }
}
