package org.zalando.riptide.logbook;

import lombok.AllArgsConstructor;
import java.io.IOException;
import java.io.OutputStream;
import static org.zalando.fauxpas.TryWith.tryWith;

@AllArgsConstructor
final class TeeOutputStream extends OutputStream {

    private final OutputStream original;

    private final OutputStream branch;

    @Override
    public void write(final byte[] b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(final int b) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
