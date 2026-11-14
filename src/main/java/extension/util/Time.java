package extension.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static java.time.format.DateTimeFormatter.ofPattern;

/**
 * The {@code Time} enum.
 */
public enum Time {;

    /**
     * The {@code YYYY_MM_DD} constant.
     */
    public static final DateTimeFormatter YYYY_MM_DD = ofPattern("yyyy-MM-dd")
            .withLocale(Locale.getDefault())
            .withZone(ZoneId.systemDefault());
    /**
     * The {@code YYYY_MM_DD_HH_MM_SS} constant.
     */
    public static final DateTimeFormatter YYYY_MM_DD_HH_MM_SS = ofPattern("yyyy-MM-dd HH:mm:ss")
            .withLocale(Locale.getDefault())
            .withZone(ZoneId.systemDefault());
    /**
     * Returns the result of {@code now}.
     *
     * @param format the format
     * @return the result
     */
    public static String now(final DateTimeFormatter format) {
        return format.format(Instant.now());
    }

}
