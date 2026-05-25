package org.zalando.riptide.opentracing.span;

import com.google.common.collect.Lists;
import io.opentracing.Span;
import lombok.AllArgsConstructor;
import org.apiguardian.api.API;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.riptide.RequestArguments;
import static lombok.AccessLevel.PRIVATE;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.zalando.fauxpas.FauxPas.throwingConsumer;

@API(status = EXPERIMENTAL)
@AllArgsConstructor(access = PRIVATE)
public final class CompositeSpanDecorator implements SpanDecorator {

    private final Iterable<SpanDecorator> decorators;

    @Override
    public void onRequest(final Span span, final RequestArguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onResponse(final Span span, final RequestArguments arguments, final ClientHttpResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onError(final Span span, final RequestArguments arguments, final Throwable error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SpanDecorator composite(final SpanDecorator decorator, final SpanDecorator... decorators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SpanDecorator composite(final Iterable<SpanDecorator> decorators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
