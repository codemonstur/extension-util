package extension.util;

import java.security.SecureRandom;
import java.util.Random;

import static extension.util.Encode.*;

/**
 * The {@code ByteArrayBuilder} class.
 */
public final class ByteArrayBuilder {

    /**
     * Returns the result of {@code newByteArray}.
     *
     * @return the result
     */
    public static ByteArrayBuilder newByteArray() {
        return new ByteArrayBuilder();
    }

    private Random random = new SecureRandom();
    private int length = 16;
    private int fill = 0;

    /**
     * Returns the result of {@code length}.
     *
     * @param length the length
     * @return the result
     */
    public ByteArrayBuilder length(final int length) {
        this.length = length;
        return this;
    }
    /**
     * Returns the result of {@code prng}.
     *
     * @param random the random
     * @return the result
     */
    public ByteArrayBuilder prng(final Random random) {
        this.random = random;
        return this;
    }
    /**
     * Returns the result of {@code fillWithZero}.
     *
     * @return the result
     */
    public ByteArrayBuilder fillWithZero() {
        this.fill = 0;
        return this;
    }
    /**
     * Returns the result of {@code fillRandom}.
     *
     * @return the result
     */
    public ByteArrayBuilder fillRandom() {
        this.fill = 1;
        return this;
    }

    /**
     * Returns the result of {@code build}.
     *
     * @return the result
     */
    public byte[] build() {
        final var bytes = new byte[length];
        if (fill == 1) random.nextBytes(bytes);
        return bytes;
    }
    /**
     * Returns the result of {@code hex}.
     *
     * @return the result
     */
    public String hex() {
        return encodeHex(build());
    }
    /**
     * Returns the result of {@code base64}.
     *
     * @return the result
     */
    public String base64() {
        return encodeBase64(build());
    }
    /**
     * Returns the result of {@code base64Url}.
     *
     * @return the result
     */
    public String base64Url() {
        return encodeBase64Url(build());
    }


    /**
     * Creates a new instance.
     */
    public ByteArrayBuilder() {
    }
}
