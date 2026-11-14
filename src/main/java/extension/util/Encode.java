package extension.util;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.HexFormat;

import static java.lang.Character.digit;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.time.format.DateTimeFormatter.ofPattern;

/**
 * The {@code Encode} enum.
 */
public enum Encode {;

    /**
     * Returns the result of {@code encodeUrl}.
     *
     * @param value the value
     * @return the result
     */
    public static String encodeUrl(final String value) {
        return value != null ? URLEncoder.encode(value, UTF_8) : "";
    }
    /**
     * Returns the result of {@code decodeUrl}.
     *
     * @param value the value
     * @return the result
     */
    public static String decodeUrl(final String value) {
        return value != null ? URLDecoder.decode(value, UTF_8) : "";
    }

    /**
     * Returns the result of {@code encodeBase64}.
     *
     * @param value the value
     * @param charset the charset
     * @return the result
     */
    public static String encodeBase64(final String value, final Charset charset) {
        return encodeBase64(value.getBytes(charset));
    }
    /**
     * Returns the result of {@code encodeBase64}.
     *
     * @param value the value
     * @return the result
     */
    public static String encodeBase64(final byte[] value) {
        return Base64.getEncoder().encodeToString(value);
    }
    /**
     * Returns the result of {@code decodeBase64}.
     *
     * @param value the value
     * @param charset the charset
     * @return the result
     */
    public static String decodeBase64(final String value, final Charset charset) {
        return new String(decodeBase64(value), charset);
    }
    /**
     * Returns the result of {@code decodeBase64}.
     *
     * @param value the value
     * @return the result
     */
    public static byte[] decodeBase64(final String value) {
        return Base64.getDecoder().decode(value);
    }

    /**
     * Returns the result of {@code encodeBase64Url}.
     *
     * @param value the value
     * @return the result
     */
    public static String encodeBase64Url(final byte[] value) {
        return Base64.getUrlEncoder().encodeToString(value);
    }
    /**
     * Returns the result of {@code decodeBase64Url}.
     *
     * @param text the text
     * @return the result
     */
    public static byte[] decodeBase64Url(final String text) {
        return Base64.getUrlDecoder().decode(text);
    }

    /**
     * Returns the result of {@code encodeHex}.
     *
     * @param bytes the bytes
     * @return the result
     */
    public static String encodeHex(final byte[] bytes) {
        return HexFormat.of().formatHex(bytes);
    }
    /**
     * Returns the result of {@code decodeHex}.
     *
     * @param hex the hex
     * @return the result
     */
    public static byte[] decodeHex(final String hex) {
        return HexFormat.of().parseHex(hex);
    }
    /**
     * Returns the result of {@code decodeHex}.
     *
     * @param hex the hex
     * @return the result
     */
    public static byte[] decodeHex(final char[] hex) {
        return HexFormat.of().parseHex(hex, 0, hex.length);
    }

}