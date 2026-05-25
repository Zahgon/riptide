package org.zalando.riptide.opentracing.span;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import io.opentracing.Span;
import lombok.AllArgsConstructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static lombok.AccessLevel.PRIVATE;

@AllArgsConstructor(access = PRIVATE)
final class HttpSpanLogger implements HttpSpanOperator {

    private final HeaderExtractor extractor = new HeaderExtractor();

    private final Map<String, List<String>> logs;

    @Override
    public void apply(final Span span, final Map<String, List<String>> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static HttpSpanLogger logging(final String log, final String name, final String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static HttpSpanLogger logging(final Map<String, List<String>> logs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
