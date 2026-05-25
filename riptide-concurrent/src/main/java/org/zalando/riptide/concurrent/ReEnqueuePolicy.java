package org.zalando.riptide.concurrent;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import static lombok.AccessLevel.PACKAGE;

@AllArgsConstructor
final class ReEnqueuePolicy implements RejectedExecutionHandler {

    // visible for testing
    @Getter(PACKAGE)
    private final RejectedExecutionHandler handler;

    @Override
    public void rejectedExecution(final Runnable task, final ThreadPoolExecutor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
