package org.zalando.riptide.opentelemetry.span;

import io.opentelemetry.api.trace.Span;
import lombok.AllArgsConstructor;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.riptide.RequestArguments;
import java.io.IOException;
import java.util.Arrays;
import static lombok.AccessLevel.PRIVATE;
import static org.zalando.fauxpas.FauxPas.throwingConsumer;

@AllArgsConstructor(access = PRIVATE)
public class CompositeSpanDecorator implements SpanDecorator {

    private final Iterable<SpanDecorator> decorators;

    @Override
    public void onRequest(Span span, RequestArguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onResponse(Span span, RequestArguments arguments, ClientHttpResponse response) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onError(Span span, RequestArguments arguments, Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SpanDecorator composite(final SpanDecorator... decorators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
