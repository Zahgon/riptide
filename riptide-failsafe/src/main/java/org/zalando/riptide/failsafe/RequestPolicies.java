package org.zalando.riptide.failsafe;

import dev.failsafe.Policy;
import dev.failsafe.RetryPolicy;
import org.apiguardian.api.API;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.riptide.RequestArguments;
import org.zalando.riptide.idempotency.IdempotencyPredicate;
import java.util.function.Predicate;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
public final class RequestPolicies {

    private RequestPolicies() {
    }

    public static RequestPolicy of(final Policy<ClientHttpResponse> policy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RequestPolicy of(final Policy<ClientHttpResponse> policy, final Predicate<RequestArguments> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RequestPolicy of(final RequestPolicy policy, final Predicate<RequestArguments> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
