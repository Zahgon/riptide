package org.zalando.riptide.failsafe;

import dev.failsafe.function.ContextualSupplier;
import lombok.AllArgsConstructor;
import java.util.Collection;

@AllArgsConstructor
final class CompositeTaskDecorator implements TaskDecorator {

    private final Collection<TaskDecorator> decorators;

    @Override
    public <T, R> ContextualSupplier<T, R> decorate(final ContextualSupplier<T, R> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
