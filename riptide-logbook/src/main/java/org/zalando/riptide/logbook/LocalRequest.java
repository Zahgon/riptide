package org.zalando.riptide.logbook;

import com.google.common.collect.Iterables;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.zalando.logbook.HttpHeaders;
import org.zalando.logbook.HttpRequest;
import org.zalando.logbook.Origin;
import org.zalando.riptide.CharsetExtractor;
import org.zalando.riptide.RequestArguments;
import org.zalando.riptide.RequestArguments.Entity;
import javax.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import static java.util.Collections.emptyList;
import static org.zalando.fauxpas.FauxPas.throwingUnaryOperator;

// TODO remove Entity interface here
@AllArgsConstructor
final class LocalRequest implements HttpRequest {

    private static final CharsetExtractor EXTRACTOR = new CharsetExtractor();

    private final AtomicReference<State> state = new AtomicReference<>(new Unbuffered());

    private final RequestArguments arguments;

    private interface State {

        default State with() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default State without() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default State buffer(final Entity entity, final HttpOutputMessage message) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default byte[] getBody() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class Unbuffered implements State {

        @Override
        public State with() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public State buffer(final Entity entity, final HttpOutputMessage message) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class Offering implements State {

        @Override
        public State without() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public State buffer(final Entity entity, final HttpOutputMessage message) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @AllArgsConstructor
    private static final class Buffering implements State {

        private final byte[] body;

        @Override
        public State without() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public byte[] getBody() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @AllArgsConstructor
    private static final class Ignoring implements State {

        private final byte[] body;

        @Override
        public State with() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class Passing implements State {
    }

    @Override
    public HttpRequest withBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpRequest withoutBody() {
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
    public String getRemote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getScheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Integer> getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpHeaders getHeaders() {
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

    void writeTo(final Entity entity, final HttpOutputMessage message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
