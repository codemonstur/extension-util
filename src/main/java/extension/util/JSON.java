package extension.util;

import java.io.Reader;
import java.lang.reflect.Type;
import java.text.StringCharacterIterator;

import static java.lang.String.format;
import static java.text.CharacterIterator.DONE;

/**
 * The {@code JSON} enum.
 */
public enum JSON {;

    /**
     * Returns the result of {@code jsonId}.
     *
     * @param id the id
     * @return the result
     */
    public static String jsonId(final long id) {
        return format("{\"id\":%d}", id);
    }
    /**
     * Returns the result of {@code jsonId}.
     *
     * @param id the id
     * @return the result
     */
    public static String jsonId(final int id) {
        return format("{\"id\":%d}", id);
    }
    /**
     * Returns the result of {@code jsonId}.
     *
     * @param id the id
     * @return the result
     */
    public static String jsonId(final String id) {
        return format("{\"id\":\"%s\"}", escapeJson(id));
    }

    /**
     * The {@code JsonSerializer} interface.
     */
    public interface JsonSerializer {
        /**
         * Returns the result of {@code toJson}.
         *
         * @param o the o
         * @return the result
         */
        String toJson(Object o);
        /**
         * Returns the result of {@code fromJson}.
         *
         * @param <T> the type parameter
         * @param json the json
         * @param clazz the clazz
         * @return the result
         */
        <T> T fromJson(String json, Class<T> clazz);
        /**
         * Returns the result of {@code fromJson}.
         *
         * @param <T> the type parameter
         * @param json the json
         * @param type the type
         * @return the result
         */
        <T> T fromJson(String json, Type type);
        /**
         * Returns the result of {@code fromJson}.
         *
         * @param <T> the type parameter
         * @param json the json
         * @param clazz the clazz
         * @return the result
         */
        <T> T fromJson(Reader json, Class<T> clazz);

        /**
         * Returns the result of {@code safeToJson}.
         *
         * @param o the o
         * @param defaultValue the default value
         * @return the result
         */
        default String safeToJson(final Object o, final String defaultValue) {
            return o == null ? defaultValue : toJson(o);
        }
        /**
         * Returns the result of {@code safeFromJson}.
         *
         * @param <T> the type parameter
         * @param json the json
         * @param clazz the clazz
         * @return the result
         */
        default <T> T safeFromJson(final String json, final Class<T> clazz) {
            return json == null ? null : fromJson(json, clazz);
        }
        /**
         * Returns the result of {@code validateJson}.
         *
         * @param json the json
         * @param clazz the clazz
         * @return the result
         */
        default String validateJson(final String json, final Class<?> clazz) {
            return toJson(fromJson(json, clazz));
        }
    }

    /**
     * Returns the result of {@code escapeJson}.
     *
     * @param input the input
     * @return the result
     */
    public static String escapeJson(final String input) {
        if (input == null) return "";

        final var ret = new StringBuilder();
        final var iterator = new StringCharacterIterator(input);
        for (char c = iterator.current(); c != DONE; c = iterator.next()) {
            ret.append(switch (c) {
                case '\"' -> "\\\"";
                case '\t' -> "\\t";
                case '\f' -> "\\f";
                case '\n' -> "\\n";
                case '\r' -> "\\r";
                case '\\' -> "\\\\";
                case '/' -> "\\/";
                case '\b' -> "\\b";
                default -> c;
            });
        }

        return ret.toString();
    }

}
