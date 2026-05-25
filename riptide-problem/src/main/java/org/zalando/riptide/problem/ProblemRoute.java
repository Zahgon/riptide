package org.zalando.riptide.problem;

import org.apiguardian.api.API;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.zalando.fauxpas.ThrowingConsumer;
import org.zalando.riptide.Navigators;
import org.zalando.riptide.Route;
import static org.apiguardian.api.API.Status.STABLE;
import static org.springframework.http.MediaType.parseMediaType;
import static org.zalando.riptide.Bindings.anyContentType;
import static org.zalando.riptide.Bindings.on;
import static org.zalando.riptide.Navigators.contentType;
import static org.zalando.riptide.NoRoute.noRoute;
import static org.zalando.riptide.Route.call;
import static org.zalando.riptide.RoutingTree.dispatch;

@API(status = STABLE)
public final class ProblemRoute {

    private static final MediaType PROBLEM = parseMediaType("application/problem+json");

    /**
     * @see <a href="http://zalando.github.io/restful-api-guidelines/#176">Zalando RESTful API Guidelines</a>
     */
    private static final MediaType X_DOT_PROBLEM = parseMediaType("application/x.problem+json");

    /**
     * Alternative spelling for {@link #X_DOT_PROBLEM}.
     */
    private static final MediaType X_DASH_PROBLEM = parseMediaType("application/x-problem+json");

    private static final ThrowingConsumer<ProblemDetail, ? extends Exception> PROBLEM_CONSUMER = problem -> {
        throw new ProblemResponseException(problem);
    };

    private static final Route PROPAGATE = problemHandling(PROBLEM_CONSUMER);

    private ProblemRoute() {
    }

    /**
     * Produces a {@link Route route} that dispatches on the {@link Navigators#contentType() content type} and
     * recognises {@code application/problem+json} as well as {@code application/x-problem+json} and
     * {@code application/x.problem+json} as {@link ProblemDetail problems}.
     *
     * @see #problemHandling(ThrowingConsumer)
     * @see ProblemResponseException
     * @return static route for handling problems by propagating them as exceptions
     */
    public static Route problemHandling() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Produces a {@link Route route} that dispatches on the {@link Navigators#contentType() content type} and
     * recognises {@code application/problem+json} as well as {@code application/x-problem+json} and
     * {@code application/x.problem+json} as {@link ProblemDetail problems} and handles them given the supplied consumer.
     *
     * @param consumer the exception handler
     * @return a route for handling problems dynamically
     */
    public static Route problemHandling(final ThrowingConsumer<ProblemDetail, ? extends Exception> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Produces a {@link Route route} that dispatches on the {@link Navigators#contentType() content type} and
     * recognises {@code application/problem+json} as well as {@code application/x-problem+json} and
     * {@code application/x.problem+json} as {@link ProblemDetail problems}.
     * The given fallback will be used if none of the mentioned content types matches.
     *
     * @param fallback the fallback route
     * @return a route for handling problems dynamically
     */
    public static Route problemHandling(final Route fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Produces a {@link Route route} that dispatches on the {@link Navigators#contentType() content type} and
     * recognises {@code application/problem+json} as well as {@code application/x-problem+json} and
     * {@code application/x.problem+json} as {@link ProblemDetail problems} and handles them given the supplied consumer.
     * The given fallback will be used if none of the mentioned content types matches.
     *
     * @param consumer the exception handler
     * @param fallback the fallback route
     * @return a route for handling problems dynamically
     */
    public static Route problemHandling(final ThrowingConsumer<ProblemDetail, ? extends Exception> consumer, final Route fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
