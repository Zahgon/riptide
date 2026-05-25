package org.zalando.riptide.failsafe;

import dev.failsafe.event.ExecutionAttemptedEvent;
import org.apiguardian.api.API;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.riptide.RequestArguments;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
public interface RetryListener {

    RetryListener DEFAULT = new RetryListener() {
    };

    default void onRetry(final RequestArguments arguments, final ExecutionAttemptedEvent<ClientHttpResponse> event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
