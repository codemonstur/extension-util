package extension.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static java.nio.file.Files.newOutputStream;

/**
 * The {@code IO} enum.
 */
public enum IO {;

    /**
     * Returns the result of {@code loadResource}.
     *
     * @param resource the resource
     * @param charset the charset
     * @return the result
     * @throws IOException if the operation fails
     */
    public static String loadResource(final String resource, final Charset charset) throws IOException {
        return new String(loadResource(resource), charset);
    }

    /**
     * Returns the result of {@code loadResource}.
     *
     * @param resource the resource
     * @return the result
     * @throws IOException if the operation fails
     */
    public static byte[] loadResource(final String resource) throws IOException {
        try (final var in = IO.class.getResourceAsStream(resource)) {
            if (in == null) throw new FileNotFoundException("Resource " + resource + " does not exist.");
            return in.readAllBytes();
        }
    }

    /**
     * Returns the result of {@code writeReturningSha256}.
     *
     * @param in the in
     * @param file the file
     * @return the result
     * @throws IOException if the operation fails
     * @throws NoSuchAlgorithmException if the operation fails
     */
    public static byte[] writeReturningSha256(final InputStream in, final Path file) throws IOException, NoSuchAlgorithmException {
        return writeReturningHash(in, file, MessageDigest.getInstance("SHA-256"));
    }
    /**
     * Returns the result of {@code writeReturningHash}.
     *
     * @param in the in
     * @param file the file
     * @param digest the digest
     * @return the result
     * @throws IOException if the operation fails
     */
    public static byte[] writeReturningHash(final InputStream in, final Path file, final MessageDigest digest) throws IOException {
        try (final var out = newOutputStream(file)) {
            final var buffer = new byte[2048];
            for (int read; (read = in.read(buffer)) != -1;) {
                out.write(buffer, 0, read);
                digest.update(buffer, 0, read);
            }
        }
        return digest.digest();
    }

    /**
     * Performs the {@code writeZipEntry} operation.
     *
     * @param fileName the file name
     * @param bytes the bytes
     * @param out the out
     * @throws IOException if the operation fails
     */
    public static void writeZipEntry(final String fileName, final byte[] bytes, final ZipOutputStream out) throws IOException {
        out.putNextEntry(new ZipEntry(fileName));
        out.write(bytes);
        out.closeEntry();
    }

}
