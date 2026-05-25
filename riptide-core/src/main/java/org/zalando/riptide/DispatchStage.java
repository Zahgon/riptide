package org.zalando.riptide;

import org.apiguardian.api.API;
import org.springframework.http.client.ClientHttpResponse;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import static java.util.Arrays.asList;
import static org.apiguardian.api.API.Status.STABLE;

@API(status = STABLE)
public abstract class DispatchStage {

    @SafeVarargs
    public final <A> CompletableFuture<ClientHttpResponse> dispatch(final Navigator<A> selector, final Binding<A>... bindings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <A> CompletableFuture<ClientHttpResponse> dispatch(final Navigator<A> selector, final List<Binding<A>> bindings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final <A> CompletableFuture<ClientHttpResponse> dispatch(final RoutingTree<A> tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract CompletableFuture<ClientHttpResponse> call(Route route);
}
