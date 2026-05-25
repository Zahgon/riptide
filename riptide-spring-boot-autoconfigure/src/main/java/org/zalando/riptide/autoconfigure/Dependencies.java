package org.zalando.riptide.autoconfigure;

import java.util.Optional;
import java.util.function.Supplier;
import static org.springframework.util.ClassUtils.getDefaultClassLoader;
import static org.springframework.util.ClassUtils.isPresent;

final class Dependencies {

    private Dependencies() {
    }

    static void ifPresent(final String name, final Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Optional<T> ifPresent(final String name, final Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
