package org.zalando.riptide.faults;

import lombok.AllArgsConstructor;
import lombok.With;
import org.apiguardian.api.API;
import java.util.function.Predicate;
import static lombok.AccessLevel.PRIVATE;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.zalando.riptide.faults.Predicates.alwaysFalse;
import static org.zalando.riptide.faults.Predicates.alwaysTrue;

@API(status = EXPERIMENTAL)
@AllArgsConstructor(staticName = "of")
public final class Rule<T> implements Predicate<T> {

    @With(PRIVATE)
    private final Predicate<T> include;

    @With(PRIVATE)
    private final Predicate<T> exclude;

    @Override
    public boolean test(final T input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Rule<T> of() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Rule<T> of(final Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Rule<T> include(final Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Rule<T> exclude(final Predicate<T> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
