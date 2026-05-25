package org.zalando.riptide;

import com.google.common.reflect.TypeToken;
import org.apiguardian.api.API;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.fauxpas.ThrowingConsumer;
import org.zalando.fauxpas.ThrowingRunnable;
import javax.annotation.Nullable;
import static org.apiguardian.api.API.Status.STABLE;

/**
 * A partial {@link Binding binding} that already has an attribute associated but is missing a {@link Route route}.
 * The functionality provided by this class is just syntactic sugar. Clients could use
 * {@link Binding#create(Object, Route)} directly.
 *
 * @see Binding#create(Object, Route)
 * @param <A> generic attribute.
 */
@API(status = STABLE)
public final class PartialBinding<A> {

    private final A attribute;

    PartialBinding(@Nullable final A attribute) {
        this.attribute = attribute;
    }

    public Binding<A> call(final ThrowingRunnable<? extends Exception> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Binding<A> call(final ThrowingConsumer<ClientHttpResponse, ? extends Exception> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <I> Binding<A> call(final Class<I> type, final ThrowingConsumer<I, ? extends Exception> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <I> Binding<A> call(final TypeToken<I> type, final ThrowingConsumer<I, ? extends Exception> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final <B> Binding<A> dispatch(final Navigator<B> navigator, final Binding<B>... bindings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Binding<A> call(final Route route) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
