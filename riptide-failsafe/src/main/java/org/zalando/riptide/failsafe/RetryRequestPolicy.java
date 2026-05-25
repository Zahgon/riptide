package org.zalando.riptide.failsafe;

import com.google.common.annotations.VisibleForTesting;
import dev.failsafe.Policy;
import dev.failsafe.RetryPolicy;
import dev.failsafe.event.EventListener;
import dev.failsafe.event.ExecutionAttemptedEvent;
import lombok.AllArgsConstructor;
import org.apiguardian.api.API;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.riptide.RequestArguments;
import org.zalando.riptide.idempotency.IdempotencyPredicate;
import java.util.function.Predicate;
import static lombok.AccessLevel.PRIVATE;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
@AllArgsConstructor(access = PRIVATE)
public final class RetryRequestPolicy implements RequestPolicy {

    private final RetryPolicy<ClientHttpResponse> policy;

    private final Predicate<RequestArguments> predicate;

    private final RetryListener listener;

    public RetryRequestPolicy(final RetryPolicy<ClientHttpResponse> policy) {
        this(policy, new IdempotencyPredicate(), RetryListener.DEFAULT);
    }

    public RetryRequestPolicy withPredicate(final Predicate<RequestArguments> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RetryRequestPolicy withListener(final RetryListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean applies(final RequestArguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Policy<ClientHttpResponse> prepare(final RequestArguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @AllArgsConstructor
    static final class RetryListenerAdapter implements EventListener<ExecutionAttemptedEvent<ClientHttpResponse>> {

        private final RetryListener listener;

        private final RequestArguments arguments;

        @Override
        public void accept(final ExecutionAttemptedEvent<ClientHttpResponse> event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
