package org.zalando.riptide.faults;

import java.util.List;
import java.util.function.Predicate;
import static com.google.common.base.Throwables.getCausalChain;
import static com.google.common.base.Throwables.getRootCause;

public interface ClassificationStrategy {

    boolean test(Throwable throwable, Predicate<Throwable> predicate);

    static ClassificationStrategy self() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClassificationStrategy causalChain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClassificationStrategy rootCause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
