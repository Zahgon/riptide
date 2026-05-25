package org.zalando.riptide;

import com.google.common.collect.ForwardingObject;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpResponse;
import java.io.IOException;
import java.io.InputStream;

abstract class ForwardingClientHttpResponse extends ForwardingObject implements ClientHttpResponse {

    @Override
    protected abstract ClientHttpResponse delegate();

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpStatusCode getStatusCode() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getStatusText() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getBody() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HttpHeaders getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
