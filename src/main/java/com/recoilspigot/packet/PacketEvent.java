package com.recoilspigot.packet;

import org.apache.commons.lang.Validate;
import org.bukkit.entity.Player;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A play packet going to or coming from a player, given to {@link PacketHandler}s.
 * <p>
 * Its fields can be read and written by type and position with {@link #read(Class, int)} and
 * {@link #write(Class, int, Object)}, like ProtocolLib's structure modifiers: {@code read(int.class, 0)} is the first
 * {@code int} field of the packet class (inherited fields come after the class's own). Which fields a packet has is
 * the server's 1.8 implementation; the protocol documentation (wiki.vg, protocol 47) lists them in the same order in
 * almost every packet. {@link #getPacket()} gives the packet object itself for anything else.
 * <p>
 * An event is only valid during the handler call that received it; don't keep it.
 */
public final class PacketEvent {
    private static final ConcurrentHashMap<Class<?>, List<Field>> FIELDS = new ConcurrentHashMap<>();

    private final Player player;
    private final PacketType type;
    private final Object packet;
    private boolean cancelled;

    /**
     * Created by the server.
     *
     * @param player the player that sends or receives the packet
     * @param type   the type of the packet
     * @param packet the packet
     */
    public PacketEvent(Player player, PacketType type, Object packet) {
        this.player = player;
        this.type = type;
        this.packet = packet;
    }

    /**
     * @return the player that sends ({@link PacketType.Direction#INBOUND}) or receives the packet
     */
    public Player getPlayer() {
        return this.player;
    }

    /**
     * @return the type of the packet
     */
    public PacketType getType() {
        return this.type;
    }

    /**
     * @return whether the client sends the packet or the server
     */
    public PacketType.Direction getDirection() {
        return this.type.getDirection();
    }

    /**
     * The packet object of the server implementation (a {@code net.minecraft.server} class). Its package changes
     * between server versions; prefer {@link #read(Class, int)} and {@link #write(Class, int, Object)}.
     *
     * @return the packet
     */
    public Object getPacket() {
        return this.packet;
    }

    /**
     * @return whether the packet will be dropped
     */
    public boolean isCancelled() {
        return this.cancelled;
    }

    /**
     * Drops the packet (or keeps it, if a previous handler cancelled it). Other handlers are still called.
     *
     * @param cancelled whether to drop the packet
     */
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    /**
     * Reads a field of the packet.
     *
     * @param type  the declared type of the field, e.g. {@code int.class}, {@code String.class}; primitives and their
     *              wrappers are different types
     * @param index which field of that type, 0 for the first one
     * @param <T>   the field type
     * @return the value of the field
     * @throws IndexOutOfBoundsException if the packet has no such field
     */
    @SuppressWarnings("unchecked")
    public <T> T read(Class<T> type, int index) {
        try {
            return (T) field(type, index).get(this.packet);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    /**
     * Writes a field of the packet. Outbound packets must be changed before any other player receives them: the
     * same packet object is often sent to several players (movement, metadata...), so a change made for one player
     * reaches everyone that gets it afterwards. Copy the values you need instead when that matters.
     *
     * @param type  the declared type of the field
     * @param index which field of that type, 0 for the first one
     * @param value the new value
     * @param <T>   the field type
     * @throws IndexOutOfBoundsException if the packet has no such field
     */
    public <T> void write(Class<T> type, int index, T value) {
        if (type.isPrimitive()) {
            Validate.notNull(value, "Primitive fields can't be set to null");
        }
        try {
            field(type, index).set(this.packet, value);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    /**
     * @param type the declared type of the fields
     * @return how many fields of that type the packet has
     */
    public int count(Class<?> type) {
        int count = 0;
        for (Field field : fields(this.packet.getClass())) {
            if (field.getType() == type) {
                count++;
            }
        }
        return count;
    }

    private Field field(Class<?> type, int index) {
        int seen = 0;
        for (Field field : fields(this.packet.getClass())) {
            if (field.getType() == type && seen++ == index) {
                return field;
            }
        }
        throw new IndexOutOfBoundsException(this.type + " has " + seen + " field(s) of type " + type.getName() + ", no index " + index);
    }

    private static List<Field> fields(Class<?> packetClass) {
        List<Field> fields = FIELDS.get(packetClass);
        if (fields == null) {
            fields = new ArrayList<>();
            for (Class<?> c = packetClass; c != null && c != Object.class; c = c.getSuperclass()) {
                for (Field field : c.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        fields.add(field);
                    }
                }
            }
            FIELDS.putIfAbsent(packetClass, fields);
        }
        return fields;
    }
}
