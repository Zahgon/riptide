package org.zalando.riptide.failsafe;

import org.apiguardian.api.API;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
public interface CircuitBreakerListener {

    CircuitBreakerListener DEFAULT = new CircuitBreakerListener() {
    };

    default void onOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onHalfOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onClose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
