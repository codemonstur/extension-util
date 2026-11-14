package extension.util;

import java.util.List;

/**
 * The {@code Chance} enum.
 */
public enum Chance {;

    /**
     * Returns the result of {@code randomCharFrom}.
     *
     * @param array the array
     * @return the result
     */
    public static char randomCharFrom(final char[] array) {
        return array[(int)(Math.random()*array.length)];
    }
    /**
     * Returns the result of {@code randomItemFrom}.
     *
     * @param <T> the type parameter
     * @param list the list
     * @return the result
     */
    public static <T> T randomItemFrom(final List<T> list) {
        return list.get((int)(Math.random()*list.size()));
    }
    /**
     * Returns the result of {@code randomItemFrom}.
     *
     * @param <T> the type parameter
     * @param option the option
     * @param options the options
     * @return the result
     */
    @SafeVarargs
    public static <T> T randomItemFrom(final T option, final T... options) {
        final int index = (int)(Math.random()*(options.length+1));
        return index == 0 ? option : options[index-1];
    }

}
