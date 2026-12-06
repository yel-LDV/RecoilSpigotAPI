package com.recoilspigot.settings;

import java.util.List;
import java.util.Set;

/**
 * Reads and changes every RecoilSpigot option of {@code recoilspigot.yml} at runtime. Get it with
 * {@link com.recoilspigot.RecoilSpigot#getSettingsManager()}.
 * <p>
 * Options are addressed by their path in the file, with the sections separated by dots, e.g.
 * {@code "pearls.preciseLanding"}, {@code "instantRespawn.worlds"} or
 * {@code "performance.tickLimiter.entityMaxMillis"}; {@link #getKeys()} lists all of them. Per-world options (the
 * {@code worlds} section) have their own methods and paths relative to the world, e.g. {@code "knockbackProfile"};
 * the world name {@code "default"} addresses the defaults of every world without a section of its own.
 * <p>
 * Values are {@link Boolean}, {@link Integer}, {@link Long}, {@link Double}, {@link String} or a {@link List} of
 * strings, as given by {@link #getType(String)}. Changes apply right away, except {@code spark.install}, which is
 * only used on startup, and are kept in memory until {@link #save()} writes them to the file; {@link #reload()} or
 * {@code /reload} discards unsaved changes.
 * <p>
 * Reading is allowed on any thread. Changing, saving and reloading is only allowed on the main thread.
 */
public interface SettingsManager {

    /**
     * @return the paths of every global option, in the order of the file
     */
    Set<String> getKeys();

    /**
     * @return the paths of every per-world option, relative to the world's section
     */
    Set<String> getWorldKeys();

    /**
     * @param path the option path
     * @return whether a global option has that path
     */
    boolean contains(String path);

    /**
     * @param path the option path
     * @return the type of the option's values: {@code Boolean}, {@code Integer}, {@code Long}, {@code Double},
     *         {@code String} or {@code List} (of strings)
     * @throws IllegalArgumentException if there is no option with that path
     */
    Class<?> getType(String path);

    /**
     * @param path the option path
     * @return the option's current value; a list value is a copy
     * @throws IllegalArgumentException if there is no option with that path
     */
    Object get(String path);

    /**
     * @param path the option path
     * @param type the expected type of the value
     * @param <T>  the expected type of the value
     * @return the option's current value
     * @throws IllegalArgumentException if there is no option with that path, or its values aren't of that type
     */
    <T> T get(String path, Class<T> type);

    /**
     * @param path the path of a true/false option
     * @return its current value
     * @throws IllegalArgumentException if there is no such option
     */
    boolean getBoolean(String path);

    /**
     * @param path the path of an integer option
     * @return its current value
     * @throws IllegalArgumentException if there is no such option
     */
    int getInt(String path);

    /**
     * @param path the path of an integer or long option
     * @return its current value
     * @throws IllegalArgumentException if there is no such option
     */
    long getLong(String path);

    /**
     * @param path the path of a numeric option
     * @return its current value
     * @throws IllegalArgumentException if there is no such option
     */
    double getDouble(String path);

    /**
     * @param path the path of a text option
     * @return its current value
     * @throws IllegalArgumentException if there is no such option
     */
    String getString(String path);

    /**
     * @param path the path of a list option
     * @return a copy of its current value
     * @throws IllegalArgumentException if there is no such option
     */
    List<String> getStringList(String path);

    /**
     * Changes an option. The value is converted to the option's type when that loses nothing: any number to a
     * {@code Double}, whole numbers to an {@code Integer} or {@code Long}, text such as {@code "true"} or
     * {@code "0.5"} to the matching type, and any collection to a list of strings.
     *
     * @param path  the option path
     * @param value the new value
     * @throws IllegalArgumentException if there is no option with that path or the value can't be converted to its
     *                                  type
     * @throws IllegalStateException    if not called on the main thread
     */
    void set(String path, Object value);

    /**
     * @return the names of the worlds with their own section, without {@code "default"}
     */
    Set<String> getConfiguredWorlds();

    /**
     * @param world the world name, or {@code "default"}
     * @param path  the per-world option path
     * @return the option's value for that world: its own section's, or else the default's
     * @throws IllegalArgumentException if there is no per-world option with that path
     */
    Object getWorld(String world, String path);

    /**
     * Changes a per-world option. A world without a section of its own gets one, starting from the defaults.
     *
     * @param world the world name, or {@code "default"} to change the default of every world without a section
     * @param path  the per-world option path
     * @param value the new value, converted like {@link #set(String, Object)}
     * @throws IllegalArgumentException if there is no per-world option with that path or the value can't be
     *                                  converted to its type
     * @throws IllegalStateException    if not called on the main thread
     */
    void setWorld(String world, String path, Object value);

    /**
     * Writes the current values, including changes made through this API, to {@code recoilspigot.yml}.
     *
     * @throws IllegalStateException if not called on the main thread, or the file can't be written
     */
    void save();

    /**
     * Loads {@code recoilspigot.yml} again, discarding changes that weren't saved.
     *
     * @throws IllegalStateException if not called on the main thread, or the file can't be read
     */
    void reload();
}
