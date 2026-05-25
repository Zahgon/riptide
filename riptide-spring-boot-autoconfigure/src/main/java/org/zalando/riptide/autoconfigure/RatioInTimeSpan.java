package org.zalando.riptide.autoconfigure;

import lombok.Getter;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Getter
final class RatioInTimeSpan {

    private static final Pattern PATTERN = Pattern.compile("(?<ratio>.*)? in (?<timespan>.*)?");

    private final Ratio ratio;

    private final TimeSpan timeSpan;

    // used by SnakeYAML
    @SuppressWarnings("unused")
    public RatioInTimeSpan(String value) {
        this(RatioInTimeSpan.valueOf(value));
    }

    private RatioInTimeSpan(Ratio ratio, TimeSpan timeSpan) {
        this.ratio = ratio;
        this.timeSpan = timeSpan;
    }

    private RatioInTimeSpan(RatioInTimeSpan ratioInTimeSpan) {
        this(ratioInTimeSpan.ratio, ratioInTimeSpan.timeSpan);
    }

    void applyTo(RatioInTimeSpanConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RatioInTimeSpan valueOf(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface RatioInTimeSpanConsumer {

        void accept(int amount, int total, Duration duration);
    }
}
