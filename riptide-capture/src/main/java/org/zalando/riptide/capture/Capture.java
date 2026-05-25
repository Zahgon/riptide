package org.zalando.riptide.capture;

import org.apiguardian.api.API;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.fauxpas.ThrowingConsumer;
import javax.annotation.Nullable;
import java.util.function.Function;
import static org.apiguardian.api.API.Status.STABLE;

@API(status = STABLE)
public interface Capture<T> extends ThrowingConsumer<T, RuntimeException>, Function<ClientHttpResponse, T> {

    void capture(@Nullable T result) throws IllegalStateException;

    T retrieve() throws CaptureException;

    @Override
    default void tryAccept(@Nullable final T result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default T apply(final ClientHttpResponse response) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> Capture<T> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
