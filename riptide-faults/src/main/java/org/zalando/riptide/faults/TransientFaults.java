package org.zalando.riptide.faults;

import org.apiguardian.api.API;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.UnknownHostException;
import java.util.function.Predicate;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.zalando.riptide.faults.ClassificationStrategy.causalChain;
import static org.zalando.riptide.faults.TransientFaults.Rules.transientConnectionFaultRules;
import static org.zalando.riptide.faults.TransientFaults.Rules.transientFaultRules;
import static org.zalando.riptide.faults.TransientFaults.Rules.transientSocketFaultRules;

@API(status = EXPERIMENTAL)
public final class TransientFaults {

    private TransientFaults() {
        // nothing to do
    }

    public static Predicate<Throwable> transientSocketFaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Predicate<Throwable> transientSocketFaults(final ClassificationStrategy strategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Predicate<Throwable> transientConnectionFaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Predicate<Throwable> transientConnectionFaults(final ClassificationStrategy strategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Predicate<Throwable> combine(final ClassificationStrategy strategy, final Predicate<Throwable> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Predicate<Throwable> transientFaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Predicate<Throwable> transientFaults(final ClassificationStrategy strategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Rules {

        private Rules() {
            // nothing to do
        }

        public static Rule<Throwable> transientSocketFaultRules() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Rule<Throwable> transientConnectionFaultRules() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Rule<Throwable> transientFaultRules() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
