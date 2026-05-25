package org.zalando.riptide.httpclient;

import lombok.AllArgsConstructor;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpUriRequest;
import org.apache.hc.core5.function.Supplier;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.HttpResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.StreamingHttpOutputMessage;
import org.springframework.http.client.ClientHttpRequest;
import org.springframework.http.client.ClientHttpResponse;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import static org.springframework.http.HttpHeaders.CONTENT_ENCODING;

@AllArgsConstructor
final class StreamingApacheClientHttpRequest implements ClientHttpRequest, StreamingHttpOutputMessage {

    private final HttpHeaders headers = new HttpHeaders();

    private final HttpClient client;

    private final HttpUriRequest request;

    @Override
    @Nonnull
    public HttpMethod getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public URI getURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public Map<String, Object> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public HttpHeaders getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nonnull
    @Override
    public OutputStream getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBody(final Body body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public ClientHttpResponse execute() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @AllArgsConstructor
    private class StreamingHttpEntity implements HttpEntity {

        private final Body body;

        @Override
        public boolean isRepeatable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isChunked() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Set<String> getTrailerNames() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long getContentLength() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public String getContentType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public String getContentEncoding() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public InputStream getContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void writeTo(final OutputStream stream) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isStreaming() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Supplier<List<? extends Header>> getTrailers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
