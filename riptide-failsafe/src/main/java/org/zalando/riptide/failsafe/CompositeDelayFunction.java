package org.zalando.riptide.failsafe;

import dev.failsafe.ExecutionContext;
import dev.failsafe.function.ContextualSupplier;
import lombok.AllArgsConstructor;
import org.apiguardian.api.API;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
@AllArgsConstructor
public final class CompositeDelayFunction<R> implements ContextualSupplier<R, Duration> {

    private final Collection<ContextualSupplier<R, Duration>> functions;

    @Override
    public Duration get(final ExecutionContext<R> context) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <R, X extends Throwable> ContextualSupplier<R, Duration> composite(final ContextualSupplier<R, Duration>... functions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
