package org.zalando.riptide.opentelemetry.span;

import io.opentelemetry.api.trace.Span;
import org.zalando.riptide.RequestArguments;
import javax.annotation.Nullable;
import static java.util.Objects.nonNull;
import static org.zalando.riptide.opentelemetry.span.ExtensionAttributes.HTTP_PATH;

public class HttpPathSpanDecorator implements SpanDecorator {

    @Override
    public void onRequest(Span span, RequestArguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
