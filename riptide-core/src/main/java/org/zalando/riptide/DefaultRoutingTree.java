package org.zalando.riptide;

import org.springframework.http.client.ClientHttpResponse;
import javax.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import static java.util.Collections.unmodifiableMap;
import static java.util.stream.Collectors.toMap;

final class DefaultRoutingTree<A> implements RoutingTree<A> {

    private final Navigator<A> navigator;

    private final Map<A, Route> routes;

    private final Route wildcard;

    DefaultRoutingTree(final Navigator<A> navigator, final List<Binding<A>> bindings) {
        this(navigator, map(bindings));
    }

    private DefaultRoutingTree(final Navigator<A> navigator, final Map<A, Route> routes) {
        this(navigator, unmodifiableMap(routes), routes.remove(null));
    }

    private DefaultRoutingTree(final Navigator<A> navigator, final Map<A, Route> routes, @Nullable final Route wildcard) {
        this.navigator = navigator;
        this.routes = routes;
        this.wildcard = wildcard;
    }

    private static <A> Map<A, Route> map(final List<Binding<A>> bindings) {
        return bindings.stream().collect(toMap(Binding::getAttribute, Binding::getRoute, (u, v) -> {
            throw new IllegalArgumentException(String.format("Duplicate key %s", u));
        }, LinkedHashMap::new));
    }

    @Override
    public Navigator<A> getNavigator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<A> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Route> get(final A attribute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Route> getWildcard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void execute(final ClientHttpResponse response, final MessageReader reader) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void executeWildcard(final ClientHttpResponse response, final MessageReader reader) throws Exception {
        if (wildcard == null) {
            throw new NoWildcardException();
        }
        wildcard.execute(response, reader);
    }
}
