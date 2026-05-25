package org.zalando.riptide.opentracing;

import io.opentracing.Span;
import io.opentracing.Tracer;
import lombok.AllArgsConstructor;
import org.apiguardian.api.API;
import org.zalando.riptide.RequestArguments;
import java.util.Optional;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

/**
 * @see OpenTracingPlugin#SPAN
 */
@API(status = EXPERIMENTAL)
@AllArgsConstructor
public final class ExplicitSpanLifecycle implements Lifecycle {

    @Override
    public Optional<Span> start(final Tracer tracer, final RequestArguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
