package org.zalando.riptide.opentelemetry.span;

import io.opentelemetry.api.baggage.Baggage;
import io.opentelemetry.api.trace.Span;
import org.zalando.riptide.RequestArguments;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import static org.zalando.riptide.opentelemetry.span.ExtensionAttributes.FLOW_ID;

@RequiredArgsConstructor
public class FlowIdSpanDecorator implements SpanDecorator {

    public static final String FLOW_ID_HEADER = "X-Flow-ID";

    private final boolean propagateFlowId;

    @Override
    public void onRequest(Span span, RequestArguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
