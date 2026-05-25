package org.zalando.riptide.stream;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

final class StreamFilter extends FilterInputStream {

    private static final int JSON_SEQUENCE_RECORD_SEPARATOR = 30;

    final int size;

    protected StreamFilter(final InputStream in) {
        this(in, 8192);
    }

    protected StreamFilter(final InputStream in, final int size) {
        super(in);
        this.size = size;
    }

    private boolean filtered(final byte read) {
        return read == JSON_SEQUENCE_RECORD_SEPARATOR;
    }

    @Override
    public int read() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long skip(final long n) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
