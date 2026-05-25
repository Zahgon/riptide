package org.zalando.riptide.chaos;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apiguardian.api.API;
import org.zalando.riptide.RequestExecution;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
@AllArgsConstructor
@Slf4j
public final class LatencyInjection implements FailureInjection {

    private final Sleeper sleepy = new Sleeper();

    private final Probability probability;

    private final Clock clock;

    private final Duration delay;

    @Override
    public RequestExecution inject(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
