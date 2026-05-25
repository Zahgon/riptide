package org.zalando.riptide.failsafe;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.time.Duration;
import java.util.Collection;
import java.util.Objects;

@Slf4j
@AllArgsConstructor
final class CompositeDelayParser implements DelayParser {

    private final Collection<DelayParser> parsers;

    @Override
    public Duration parse(final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
