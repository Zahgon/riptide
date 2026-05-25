package org.zalando.riptide.autoconfigure;

import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.hc.core5.util.TimeValue;
import org.apache.hc.core5.util.Timeout;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

@AllArgsConstructor(staticName = "of")
@Getter
final class TimeSpan {

    private static final Pattern PATTERN = Pattern.compile("(\\d+) (\\w+)");

    private static final Map<String, TimeUnit> UNIT_NAMES = Arrays.stream(TimeUnit.values()).collect(toMap(TimeSpan::toName, identity()));

    private static final BiMap<TimeUnit, ChronoUnit> UNIT_MAPPING = ImmutableBiMap.<TimeUnit, ChronoUnit>builder().put(TimeUnit.NANOSECONDS, ChronoUnit.NANOS).put(TimeUnit.MICROSECONDS, ChronoUnit.MICROS).put(TimeUnit.MILLISECONDS, ChronoUnit.MILLIS).put(TimeUnit.SECONDS, ChronoUnit.SECONDS).put(TimeUnit.MINUTES, ChronoUnit.MINUTES).put(TimeUnit.HOURS, ChronoUnit.HOURS).put(TimeUnit.DAYS, ChronoUnit.DAYS).build();

    private final long amount;

    private final TimeUnit unit;

    @SuppressWarnings("unused")
    public TimeSpan(final String value) {
        this(TimeSpan.valueOf(value));
    }

    private TimeSpan(final TimeSpan span) {
        this(span.amount, span.unit);
    }

    long to(final TimeUnit targetUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Duration toDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TimeValue toTimeValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Timeout toTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void applyTo(final BiConsumer<Long, TimeUnit> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void applyTo(final Consumer<Duration> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TimeSpan valueOf(final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static TimeUnit fromName(final String name) {
        return parse(name.toLowerCase(Locale.ROOT));
    }

    private static TimeUnit parse(final String name) {
        final TimeUnit unit = UNIT_NAMES.get(name.endsWith("s") ? name : name + "s");
        if (unit == null) {
            throw new IllegalArgumentException("Unknown time unit: [" + name + "]");
        }
        return unit;
    }

    private static String toName(final TimeUnit unit) {
        return unit.name().toLowerCase(Locale.ROOT);
    }
}
