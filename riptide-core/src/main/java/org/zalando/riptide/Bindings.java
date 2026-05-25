package org.zalando.riptide;

import com.google.common.reflect.TypeToken;
import org.apiguardian.api.API;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import static org.apiguardian.api.API.Status.STABLE;

/**
 * Static factories that form entry points to create full {@link Binding bindings}.
 *
 * @see Binding
 */
@API(status = STABLE)
public final class Bindings {

    private Bindings() {
    }

    public static <A> PartialBinding<A> on(final A attribute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a wildcard condition for the given type. Note that this method is meant to be
     * used as a base for specialized factory methods, e.g. like {@link #anyStatus()}.
     *
     * @param type attribute type
     * @param <A>  generic attribute type
     * @return an any condition on the given attribute type
     * @see #any(TypeToken)
     * @see #anySeries()
     * @see #anyStatus()
     * @see #anyStatusCode()
     * @see #anyContentType()
     */
    public static <A> PartialBinding<A> any(final Class<A> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a wildcard condition for the given type. Note that this method is meant to be
     * used as a base for specialized factory methods, e.g. like {@link #anyStatus()}.
     *
     * @param type attribute type
     * @param <A> generic attribute type
     * @return an any condition on the given attribute type
     * @see #any(Class)
     * @see #anySeries()
     * @see #anyStatus()
     * @see #anyStatusCode()
     * @see #anyContentType()
     */
    public static <A> PartialBinding<A> any(@SuppressWarnings("UnusedParameters") final TypeToken<A> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PartialBinding<HttpStatus.Series> anySeries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PartialBinding<HttpStatus> anyStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PartialBinding<Integer> anyStatusCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PartialBinding<MediaType> anyContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
