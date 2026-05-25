package org.zalando.riptide.failsafe;

import dev.failsafe.function.ContextualSupplier;
import org.apiguardian.api.API;
import java.util.Arrays;
import java.util.Collection;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
@FunctionalInterface
public interface TaskDecorator {

    <T, R> ContextualSupplier<T, R> decorate(ContextualSupplier<T, R> supplier);

    static TaskDecorator identity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TaskDecorator composite(final TaskDecorator... decorators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TaskDecorator composite(final Collection<TaskDecorator> decorators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
