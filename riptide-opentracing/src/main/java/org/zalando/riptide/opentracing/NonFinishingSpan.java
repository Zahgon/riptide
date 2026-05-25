package org.zalando.riptide.opentracing;

import io.opentracing.Span;
import lombok.AllArgsConstructor;

@AllArgsConstructor
final class NonFinishingSpan extends ForwardingSpan {

    private final Span span;

    @Override
    protected Span delegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void finish(final long finishMicros) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
