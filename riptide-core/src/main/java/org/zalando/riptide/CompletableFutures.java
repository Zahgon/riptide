package org.zalando.riptide;

import org.apiguardian.api.API;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import static java.util.Objects.nonNull;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
public final class CompletableFutures {

    private CompletableFutures() {
    }

    public static <T> CompletableFuture<T> exceptionallyCompletedFuture(final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> BiConsumer<T, Throwable> forwardTo(final CompletableFuture<T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
