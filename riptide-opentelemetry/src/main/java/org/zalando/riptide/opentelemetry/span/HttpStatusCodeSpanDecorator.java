package org.zalando.riptide.opentelemetry.span;

import io.opentelemetry.api.trace.Span;
import io.opentelemetry.semconv.incubating.HttpIncubatingAttributes;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.riptide.HttpResponseException;
import org.zalando.riptide.RequestArguments;
import java.io.IOException;

public class HttpStatusCodeSpanDecorator implements SpanDecorator {

    @Override
    public void onError(Span span, RequestArguments arguments, Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onResponse(Span span, RequestArguments arguments, ClientHttpResponse response) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setStatusCode(Span span, int statusCode) {
        span.setAttribute(HttpIncubatingAttributes.HTTP_STATUS_CODE, statusCode);
    }
}
