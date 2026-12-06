package com.recoilspigot.event.pearls;

/**
 * What to do with a pearl that has a resolved landing.
 *
 * @see PlayerEnderPearlResolveEvent
 */
public enum PearlResolveAction {
    /**
     * Teleport the thrower to the resolved landing.
     */
    RESOLVE,

    /**
     * Do not resolve it: refund the pearl as if there was no resolved landing.
     */
    REFUND
}
