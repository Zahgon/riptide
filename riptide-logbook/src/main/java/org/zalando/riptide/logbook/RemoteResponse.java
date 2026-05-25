package org.zalando.riptide.logbook;

import com.google.common.io.ByteStreams;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.logbook.HttpResponse;
import org.zalando.logbook.Origin;
import org.zalando.riptide.CharsetExtractor;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import static org.zalando.fauxpas.FauxPas.throwingFunction;
import static org.zalando.fauxpas.FauxPas.throwingUnaryOperator;

@AllArgsConstructor
final class RemoteResponse implements HttpResponse {

    private static final CharsetExtractor EXTRACTOR = new CharsetExtractor();

    private final AtomicReference<State> state = new AtomicReference<>(new Unbuffered());

    private final ClientHttpResponse response;

    private interface State {

        default State with() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default State without() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default State buffer() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default InputStream getBody(final InputStream original) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default byte[] getBufferedBody() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final class Unbuffered implements State {

        @Override
        public State with() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public State buffer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final class Offering implements State {

        @Override
        public State without() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public State buffer() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @AllArgsConstructor
    private final class Buffering implements State {

        private byte[] body;

        private Buffering() throws IOException {
            this(ByteStreams.toByteArray(response.getBody()));
        }

        @Override
        public State without() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public InputStream getBody(final InputStream original) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public byte[] getBufferedBody() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @AllArgsConstructor
    private final class Ignoring implements State {

        private final byte[] body;

        @Override
        public State with() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class Passing implements State {
    }

    @Override
    public HttpResponse withBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpResponse withoutBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Origin getOrigin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getProtocolVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public org.zalando.logbook.HttpHeaders getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    @Override
    public String getContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Charset getCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ClientHttpResponse asClientHttpResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final class ClientHttpResponseAdapter implements ClientHttpResponse {

        @Nonnull
        @Override
        public HttpStatusCode getStatusCode() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public String getStatusText() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public InputStream getBody() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public HttpHeaders getHeaders() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
