package com.recoilspigot.packet;

import java.util.HashMap;
import java.util.Map;

/**
 * The play packets of Minecraft 1.8 (protocol 47), as seen by a {@link PacketHandler}.
 * <p>
 * {@code IN_} packets are sent by the client, {@code OUT_} packets by the server. The id is the packet id in the
 * protocol; the class name is the simple name of the server class, which {@link PacketEvent#getPacket()} returns an
 * instance of (its package depends on the server version, so compare types, not classes).
 */
public enum PacketType {
    /** Server to client, id 0x00 ({@code PacketPlayOutKeepAlive}). */
    OUT_KEEP_ALIVE(Direction.OUTBOUND, 0x00, "PacketPlayOutKeepAlive"),
    /** Server to client, id 0x01 ({@code PacketPlayOutLogin}). */
    OUT_LOGIN(Direction.OUTBOUND, 0x01, "PacketPlayOutLogin"),
    /** Server to client, id 0x02 ({@code PacketPlayOutChat}). */
    OUT_CHAT(Direction.OUTBOUND, 0x02, "PacketPlayOutChat"),
    /** Server to client, id 0x03 ({@code PacketPlayOutUpdateTime}). */
    OUT_UPDATE_TIME(Direction.OUTBOUND, 0x03, "PacketPlayOutUpdateTime"),
    /** Server to client, id 0x04 ({@code PacketPlayOutEntityEquipment}). */
    OUT_ENTITY_EQUIPMENT(Direction.OUTBOUND, 0x04, "PacketPlayOutEntityEquipment"),
    /** Server to client, id 0x05 ({@code PacketPlayOutSpawnPosition}). */
    OUT_SPAWN_POSITION(Direction.OUTBOUND, 0x05, "PacketPlayOutSpawnPosition"),
    /** Server to client, id 0x06 ({@code PacketPlayOutUpdateHealth}). */
    OUT_UPDATE_HEALTH(Direction.OUTBOUND, 0x06, "PacketPlayOutUpdateHealth"),
    /** Server to client, id 0x07 ({@code PacketPlayOutRespawn}). */
    OUT_RESPAWN(Direction.OUTBOUND, 0x07, "PacketPlayOutRespawn"),
    /** Server to client, id 0x08 ({@code PacketPlayOutPosition}). */
    OUT_POSITION(Direction.OUTBOUND, 0x08, "PacketPlayOutPosition"),
    /** Server to client, id 0x09 ({@code PacketPlayOutHeldItemSlot}). */
    OUT_HELD_ITEM_SLOT(Direction.OUTBOUND, 0x09, "PacketPlayOutHeldItemSlot"),
    /** Server to client, id 0x0A ({@code PacketPlayOutBed}). */
    OUT_BED(Direction.OUTBOUND, 0x0A, "PacketPlayOutBed"),
    /** Server to client, id 0x0B ({@code PacketPlayOutAnimation}). */
    OUT_ANIMATION(Direction.OUTBOUND, 0x0B, "PacketPlayOutAnimation"),
    /** Server to client, id 0x0C ({@code PacketPlayOutNamedEntitySpawn}). */
    OUT_NAMED_ENTITY_SPAWN(Direction.OUTBOUND, 0x0C, "PacketPlayOutNamedEntitySpawn"),
    /** Server to client, id 0x0D ({@code PacketPlayOutCollect}). */
    OUT_COLLECT(Direction.OUTBOUND, 0x0D, "PacketPlayOutCollect"),
    /** Server to client, id 0x0E ({@code PacketPlayOutSpawnEntity}). */
    OUT_SPAWN_ENTITY(Direction.OUTBOUND, 0x0E, "PacketPlayOutSpawnEntity"),
    /** Server to client, id 0x0F ({@code PacketPlayOutSpawnEntityLiving}). */
    OUT_SPAWN_ENTITY_LIVING(Direction.OUTBOUND, 0x0F, "PacketPlayOutSpawnEntityLiving"),
    /** Server to client, id 0x10 ({@code PacketPlayOutSpawnEntityPainting}). */
    OUT_SPAWN_ENTITY_PAINTING(Direction.OUTBOUND, 0x10, "PacketPlayOutSpawnEntityPainting"),
    /** Server to client, id 0x11 ({@code PacketPlayOutSpawnEntityExperienceOrb}). */
    OUT_SPAWN_ENTITY_EXPERIENCE_ORB(Direction.OUTBOUND, 0x11, "PacketPlayOutSpawnEntityExperienceOrb"),
    /** Server to client, id 0x12 ({@code PacketPlayOutEntityVelocity}). */
    OUT_ENTITY_VELOCITY(Direction.OUTBOUND, 0x12, "PacketPlayOutEntityVelocity"),
    /** Server to client, id 0x13 ({@code PacketPlayOutEntityDestroy}). */
    OUT_ENTITY_DESTROY(Direction.OUTBOUND, 0x13, "PacketPlayOutEntityDestroy"),
    /** Server to client, id 0x14 ({@code PacketPlayOutEntity}). */
    OUT_ENTITY(Direction.OUTBOUND, 0x14, "PacketPlayOutEntity"),
    /** Server to client, id 0x15 ({@code PacketPlayOutRelEntityMove}). */
    OUT_REL_ENTITY_MOVE(Direction.OUTBOUND, 0x15, "PacketPlayOutRelEntityMove"),
    /** Server to client, id 0x16 ({@code PacketPlayOutEntityLook}). */
    OUT_ENTITY_LOOK(Direction.OUTBOUND, 0x16, "PacketPlayOutEntityLook"),
    /** Server to client, id 0x17 ({@code PacketPlayOutRelEntityMoveLook}). */
    OUT_REL_ENTITY_MOVE_LOOK(Direction.OUTBOUND, 0x17, "PacketPlayOutRelEntityMoveLook"),
    /** Server to client, id 0x18 ({@code PacketPlayOutEntityTeleport}). */
    OUT_ENTITY_TELEPORT(Direction.OUTBOUND, 0x18, "PacketPlayOutEntityTeleport"),
    /** Server to client, id 0x19 ({@code PacketPlayOutEntityHeadRotation}). */
    OUT_ENTITY_HEAD_ROTATION(Direction.OUTBOUND, 0x19, "PacketPlayOutEntityHeadRotation"),
    /** Server to client, id 0x1A ({@code PacketPlayOutEntityStatus}). */
    OUT_ENTITY_STATUS(Direction.OUTBOUND, 0x1A, "PacketPlayOutEntityStatus"),
    /** Server to client, id 0x1B ({@code PacketPlayOutAttachEntity}). */
    OUT_ATTACH_ENTITY(Direction.OUTBOUND, 0x1B, "PacketPlayOutAttachEntity"),
    /** Server to client, id 0x1C ({@code PacketPlayOutEntityMetadata}). */
    OUT_ENTITY_METADATA(Direction.OUTBOUND, 0x1C, "PacketPlayOutEntityMetadata"),
    /** Server to client, id 0x1D ({@code PacketPlayOutEntityEffect}). */
    OUT_ENTITY_EFFECT(Direction.OUTBOUND, 0x1D, "PacketPlayOutEntityEffect"),
    /** Server to client, id 0x1E ({@code PacketPlayOutRemoveEntityEffect}). */
    OUT_REMOVE_ENTITY_EFFECT(Direction.OUTBOUND, 0x1E, "PacketPlayOutRemoveEntityEffect"),
    /** Server to client, id 0x1F ({@code PacketPlayOutExperience}). */
    OUT_EXPERIENCE(Direction.OUTBOUND, 0x1F, "PacketPlayOutExperience"),
    /** Server to client, id 0x20 ({@code PacketPlayOutUpdateAttributes}). */
    OUT_UPDATE_ATTRIBUTES(Direction.OUTBOUND, 0x20, "PacketPlayOutUpdateAttributes"),
    /** Server to client, id 0x21 ({@code PacketPlayOutMapChunk}). */
    OUT_MAP_CHUNK(Direction.OUTBOUND, 0x21, "PacketPlayOutMapChunk"),
    /** Server to client, id 0x22 ({@code PacketPlayOutMultiBlockChange}). */
    OUT_MULTI_BLOCK_CHANGE(Direction.OUTBOUND, 0x22, "PacketPlayOutMultiBlockChange"),
    /** Server to client, id 0x23 ({@code PacketPlayOutBlockChange}). */
    OUT_BLOCK_CHANGE(Direction.OUTBOUND, 0x23, "PacketPlayOutBlockChange"),
    /** Server to client, id 0x24 ({@code PacketPlayOutBlockAction}). */
    OUT_BLOCK_ACTION(Direction.OUTBOUND, 0x24, "PacketPlayOutBlockAction"),
    /** Server to client, id 0x25 ({@code PacketPlayOutBlockBreakAnimation}). */
    OUT_BLOCK_BREAK_ANIMATION(Direction.OUTBOUND, 0x25, "PacketPlayOutBlockBreakAnimation"),
    /** Server to client, id 0x26 ({@code PacketPlayOutMapChunkBulk}). */
    OUT_MAP_CHUNK_BULK(Direction.OUTBOUND, 0x26, "PacketPlayOutMapChunkBulk"),
    /** Server to client, id 0x27 ({@code PacketPlayOutExplosion}). */
    OUT_EXPLOSION(Direction.OUTBOUND, 0x27, "PacketPlayOutExplosion"),
    /** Server to client, id 0x28 ({@code PacketPlayOutWorldEvent}). */
    OUT_WORLD_EVENT(Direction.OUTBOUND, 0x28, "PacketPlayOutWorldEvent"),
    /** Server to client, id 0x29 ({@code PacketPlayOutNamedSoundEffect}). */
    OUT_NAMED_SOUND_EFFECT(Direction.OUTBOUND, 0x29, "PacketPlayOutNamedSoundEffect"),
    /** Server to client, id 0x2A ({@code PacketPlayOutWorldParticles}). */
    OUT_WORLD_PARTICLES(Direction.OUTBOUND, 0x2A, "PacketPlayOutWorldParticles"),
    /** Server to client, id 0x2B ({@code PacketPlayOutGameStateChange}). */
    OUT_GAME_STATE_CHANGE(Direction.OUTBOUND, 0x2B, "PacketPlayOutGameStateChange"),
    /** Server to client, id 0x2C ({@code PacketPlayOutSpawnEntityWeather}). */
    OUT_SPAWN_ENTITY_WEATHER(Direction.OUTBOUND, 0x2C, "PacketPlayOutSpawnEntityWeather"),
    /** Server to client, id 0x2D ({@code PacketPlayOutOpenWindow}). */
    OUT_OPEN_WINDOW(Direction.OUTBOUND, 0x2D, "PacketPlayOutOpenWindow"),
    /** Server to client, id 0x2E ({@code PacketPlayOutCloseWindow}). */
    OUT_CLOSE_WINDOW(Direction.OUTBOUND, 0x2E, "PacketPlayOutCloseWindow"),
    /** Server to client, id 0x2F ({@code PacketPlayOutSetSlot}). */
    OUT_SET_SLOT(Direction.OUTBOUND, 0x2F, "PacketPlayOutSetSlot"),
    /** Server to client, id 0x30 ({@code PacketPlayOutWindowItems}). */
    OUT_WINDOW_ITEMS(Direction.OUTBOUND, 0x30, "PacketPlayOutWindowItems"),
    /** Server to client, id 0x31 ({@code PacketPlayOutWindowData}). */
    OUT_WINDOW_DATA(Direction.OUTBOUND, 0x31, "PacketPlayOutWindowData"),
    /** Server to client, id 0x32 ({@code PacketPlayOutTransaction}). */
    OUT_TRANSACTION(Direction.OUTBOUND, 0x32, "PacketPlayOutTransaction"),
    /** Server to client, id 0x33 ({@code PacketPlayOutUpdateSign}). */
    OUT_UPDATE_SIGN(Direction.OUTBOUND, 0x33, "PacketPlayOutUpdateSign"),
    /** Server to client, id 0x34 ({@code PacketPlayOutMap}). */
    OUT_MAP(Direction.OUTBOUND, 0x34, "PacketPlayOutMap"),
    /** Server to client, id 0x35 ({@code PacketPlayOutTileEntityData}). */
    OUT_TILE_ENTITY_DATA(Direction.OUTBOUND, 0x35, "PacketPlayOutTileEntityData"),
    /** Server to client, id 0x36 ({@code PacketPlayOutOpenSignEditor}). */
    OUT_OPEN_SIGN_EDITOR(Direction.OUTBOUND, 0x36, "PacketPlayOutOpenSignEditor"),
    /** Server to client, id 0x37 ({@code PacketPlayOutStatistic}). */
    OUT_STATISTIC(Direction.OUTBOUND, 0x37, "PacketPlayOutStatistic"),
    /** Server to client, id 0x38 ({@code PacketPlayOutPlayerInfo}). */
    OUT_PLAYER_INFO(Direction.OUTBOUND, 0x38, "PacketPlayOutPlayerInfo"),
    /** Server to client, id 0x39 ({@code PacketPlayOutAbilities}). */
    OUT_ABILITIES(Direction.OUTBOUND, 0x39, "PacketPlayOutAbilities"),
    /** Server to client, id 0x3A ({@code PacketPlayOutTabComplete}). */
    OUT_TAB_COMPLETE(Direction.OUTBOUND, 0x3A, "PacketPlayOutTabComplete"),
    /** Server to client, id 0x3B ({@code PacketPlayOutScoreboardObjective}). */
    OUT_SCOREBOARD_OBJECTIVE(Direction.OUTBOUND, 0x3B, "PacketPlayOutScoreboardObjective"),
    /** Server to client, id 0x3C ({@code PacketPlayOutScoreboardScore}). */
    OUT_SCOREBOARD_SCORE(Direction.OUTBOUND, 0x3C, "PacketPlayOutScoreboardScore"),
    /** Server to client, id 0x3D ({@code PacketPlayOutScoreboardDisplayObjective}). */
    OUT_SCOREBOARD_DISPLAY_OBJECTIVE(Direction.OUTBOUND, 0x3D, "PacketPlayOutScoreboardDisplayObjective"),
    /** Server to client, id 0x3E ({@code PacketPlayOutScoreboardTeam}). */
    OUT_SCOREBOARD_TEAM(Direction.OUTBOUND, 0x3E, "PacketPlayOutScoreboardTeam"),
    /** Server to client, id 0x3F ({@code PacketPlayOutCustomPayload}). */
    OUT_CUSTOM_PAYLOAD(Direction.OUTBOUND, 0x3F, "PacketPlayOutCustomPayload"),
    /** Server to client, id 0x40 ({@code PacketPlayOutKickDisconnect}). */
    OUT_KICK_DISCONNECT(Direction.OUTBOUND, 0x40, "PacketPlayOutKickDisconnect"),
    /** Server to client, id 0x41 ({@code PacketPlayOutServerDifficulty}). */
    OUT_SERVER_DIFFICULTY(Direction.OUTBOUND, 0x41, "PacketPlayOutServerDifficulty"),
    /** Server to client, id 0x42 ({@code PacketPlayOutCombatEvent}). */
    OUT_COMBAT_EVENT(Direction.OUTBOUND, 0x42, "PacketPlayOutCombatEvent"),
    /** Server to client, id 0x43 ({@code PacketPlayOutCamera}). */
    OUT_CAMERA(Direction.OUTBOUND, 0x43, "PacketPlayOutCamera"),
    /** Server to client, id 0x44 ({@code PacketPlayOutWorldBorder}). */
    OUT_WORLD_BORDER(Direction.OUTBOUND, 0x44, "PacketPlayOutWorldBorder"),
    /** Server to client, id 0x45 ({@code PacketPlayOutTitle}). */
    OUT_TITLE(Direction.OUTBOUND, 0x45, "PacketPlayOutTitle"),
    /** Server to client, id 0x46 ({@code PacketPlayOutSetCompression}). */
    OUT_SET_COMPRESSION(Direction.OUTBOUND, 0x46, "PacketPlayOutSetCompression"),
    /** Server to client, id 0x47 ({@code PacketPlayOutPlayerListHeaderFooter}). */
    OUT_PLAYER_LIST_HEADER_FOOTER(Direction.OUTBOUND, 0x47, "PacketPlayOutPlayerListHeaderFooter"),
    /** Server to client, id 0x48 ({@code PacketPlayOutResourcePackSend}). */
    OUT_RESOURCE_PACK_SEND(Direction.OUTBOUND, 0x48, "PacketPlayOutResourcePackSend"),
    /** Server to client, id 0x49 ({@code PacketPlayOutUpdateEntityNBT}). */
    OUT_UPDATE_ENTITY_NBT(Direction.OUTBOUND, 0x49, "PacketPlayOutUpdateEntityNBT"),
    /** Client to server, id 0x00 ({@code PacketPlayInKeepAlive}). */
    IN_KEEP_ALIVE(Direction.INBOUND, 0x00, "PacketPlayInKeepAlive"),
    /** Client to server, id 0x01 ({@code PacketPlayInChat}). */
    IN_CHAT(Direction.INBOUND, 0x01, "PacketPlayInChat"),
    /** Client to server, id 0x02 ({@code PacketPlayInUseEntity}). */
    IN_USE_ENTITY(Direction.INBOUND, 0x02, "PacketPlayInUseEntity"),
    /** Client to server, id 0x03 ({@code PacketPlayInFlying}). */
    IN_FLYING(Direction.INBOUND, 0x03, "PacketPlayInFlying"),
    /** Client to server, id 0x04 ({@code PacketPlayInPosition}). */
    IN_POSITION(Direction.INBOUND, 0x04, "PacketPlayInPosition"),
    /** Client to server, id 0x05 ({@code PacketPlayInLook}). */
    IN_LOOK(Direction.INBOUND, 0x05, "PacketPlayInLook"),
    /** Client to server, id 0x06 ({@code PacketPlayInPositionLook}). */
    IN_POSITION_LOOK(Direction.INBOUND, 0x06, "PacketPlayInPositionLook"),
    /** Client to server, id 0x07 ({@code PacketPlayInBlockDig}). */
    IN_BLOCK_DIG(Direction.INBOUND, 0x07, "PacketPlayInBlockDig"),
    /** Client to server, id 0x08 ({@code PacketPlayInBlockPlace}). */
    IN_BLOCK_PLACE(Direction.INBOUND, 0x08, "PacketPlayInBlockPlace"),
    /** Client to server, id 0x09 ({@code PacketPlayInHeldItemSlot}). */
    IN_HELD_ITEM_SLOT(Direction.INBOUND, 0x09, "PacketPlayInHeldItemSlot"),
    /** Client to server, id 0x0A ({@code PacketPlayInArmAnimation}). */
    IN_ARM_ANIMATION(Direction.INBOUND, 0x0A, "PacketPlayInArmAnimation"),
    /** Client to server, id 0x0B ({@code PacketPlayInEntityAction}). */
    IN_ENTITY_ACTION(Direction.INBOUND, 0x0B, "PacketPlayInEntityAction"),
    /** Client to server, id 0x0C ({@code PacketPlayInSteerVehicle}). */
    IN_STEER_VEHICLE(Direction.INBOUND, 0x0C, "PacketPlayInSteerVehicle"),
    /** Client to server, id 0x0D ({@code PacketPlayInCloseWindow}). */
    IN_CLOSE_WINDOW(Direction.INBOUND, 0x0D, "PacketPlayInCloseWindow"),
    /** Client to server, id 0x0E ({@code PacketPlayInWindowClick}). */
    IN_WINDOW_CLICK(Direction.INBOUND, 0x0E, "PacketPlayInWindowClick"),
    /** Client to server, id 0x0F ({@code PacketPlayInTransaction}). */
    IN_TRANSACTION(Direction.INBOUND, 0x0F, "PacketPlayInTransaction"),
    /** Client to server, id 0x10 ({@code PacketPlayInSetCreativeSlot}). */
    IN_SET_CREATIVE_SLOT(Direction.INBOUND, 0x10, "PacketPlayInSetCreativeSlot"),
    /** Client to server, id 0x11 ({@code PacketPlayInEnchantItem}). */
    IN_ENCHANT_ITEM(Direction.INBOUND, 0x11, "PacketPlayInEnchantItem"),
    /** Client to server, id 0x12 ({@code PacketPlayInUpdateSign}). */
    IN_UPDATE_SIGN(Direction.INBOUND, 0x12, "PacketPlayInUpdateSign"),
    /** Client to server, id 0x13 ({@code PacketPlayInAbilities}). */
    IN_ABILITIES(Direction.INBOUND, 0x13, "PacketPlayInAbilities"),
    /** Client to server, id 0x14 ({@code PacketPlayInTabComplete}). */
    IN_TAB_COMPLETE(Direction.INBOUND, 0x14, "PacketPlayInTabComplete"),
    /** Client to server, id 0x15 ({@code PacketPlayInSettings}). */
    IN_SETTINGS(Direction.INBOUND, 0x15, "PacketPlayInSettings"),
    /** Client to server, id 0x16 ({@code PacketPlayInClientCommand}). */
    IN_CLIENT_COMMAND(Direction.INBOUND, 0x16, "PacketPlayInClientCommand"),
    /** Client to server, id 0x17 ({@code PacketPlayInCustomPayload}). */
    IN_CUSTOM_PAYLOAD(Direction.INBOUND, 0x17, "PacketPlayInCustomPayload"),
    /** Client to server, id 0x18 ({@code PacketPlayInSpectate}). */
    IN_SPECTATE(Direction.INBOUND, 0x18, "PacketPlayInSpectate"),
    /** Client to server, id 0x19 ({@code PacketPlayInResourcePackStatus}). */
    IN_RESOURCE_PACK_STATUS(Direction.INBOUND, 0x19, "PacketPlayInResourcePackStatus");

    /**
     * Who sends a packet.
     */
    public enum Direction {
        /** Sent by the client, received by the server. */
        INBOUND,
        /** Sent by the server to the client. */
        OUTBOUND
    }

    private static final Map<String, PacketType> BY_CLASS_NAME = new HashMap<>();

    static {
        for (PacketType type : values()) {
            BY_CLASS_NAME.put(type.className, type);
        }
    }

    private final Direction direction;
    private final int id;
    private final String className;

    PacketType(Direction direction, int id, String className) {
        this.direction = direction;
        this.id = id;
        this.className = className;
    }

    /**
     * @return whether the client or the server sends this packet
     */
    public Direction getDirection() {
        return this.direction;
    }

    /**
     * @return the packet id in the 1.8 protocol
     */
    public int getId() {
        return this.id;
    }

    /**
     * @return the simple name of the server class of this packet, e.g. {@code PacketPlayOutEntityVelocity}
     */
    public String getClassName() {
        return this.className;
    }

    /**
     * @param simpleClassName the simple name of a packet class, e.g. {@code PacketPlayInChat}
     * @return the type of that packet, or null if it isn't a play packet
     */
    public static PacketType fromClassName(String simpleClassName) {
        return BY_CLASS_NAME.get(simpleClassName);
    }
}
