package com.recoilspigot.event.pearls;

/**
 * Why an ender pearl that had no safe landing can be resolved to a nearby spot the thrower could have reached
 * instead of being refunded.
 *
 * @see PlayerEnderPearlResolveEvent
 */
public enum PearlResolveContext {
    /**
     * The pearl flew through an open fence gate: the thrower can be placed in the gateway and walk out.
     */
    OPEN_GATE,


    /**
     * The landing was inside a stair, slab or step: the thrower can stand on top of it.
     *
     * @deprecated no longer emitted: leniency only moves horizontally at the landing height and never resolves
     * stairs or slabs. Kept for binary compatibility.
     */
    @Deprecated
    LEDGE_STEP,

    /**
     * The landing was under a low ceiling: the thrower can stand on the floor below it.
     *
     * @deprecated no longer emitted: leniency only moves horizontally at the landing height and never resolves
     * low ceilings. Kept for binary compatibility.
     */
    @Deprecated
    LOW_CEILING_GAP,

    /**
     * The pearl flew through a gap that only its own hitbox fits through, and there is room for the thrower
     * in the same part of the flight: the thrower can be placed there instead of being refunded.
     */
    GAP
}
