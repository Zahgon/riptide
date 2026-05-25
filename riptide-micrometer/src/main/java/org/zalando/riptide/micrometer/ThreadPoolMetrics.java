package org.zalando.riptide.micrometer;

import com.google.common.collect.ImmutableList;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.binder.MeterBinder;
import lombok.AllArgsConstructor;
import org.apiguardian.api.API;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.function.Supplier;
import static com.google.common.collect.ImmutableList.copyOf;
import static io.micrometer.core.instrument.binder.BaseUnits.TASKS;
import static io.micrometer.core.instrument.binder.BaseUnits.THREADS;
import static lombok.AccessLevel.PRIVATE;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
@AllArgsConstructor(access = PRIVATE)
public final class ThreadPoolMetrics implements MeterBinder {

    private final ThreadPoolExecutor executor;

    private final String metricName;

    private final ImmutableList<Tag> defaultTags;

    public ThreadPoolMetrics(final ThreadPoolExecutor executor) {
        this(executor, "http.client.threads", ImmutableList.of());
    }

    public ThreadPoolMetrics withMetricName(final String metricName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThreadPoolMetrics withDefaultTags(final Tag... defaultTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThreadPoolMetrics withDefaultTags(final Iterable<Tag> defaultTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bindTo(final MeterRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Gauge.Builder<Supplier<Number>> gauge(final String name, final Supplier<Number> supplier) {
        return Gauge.builder(metricName + "." + name, supplier).tags(defaultTags);
    }
}
