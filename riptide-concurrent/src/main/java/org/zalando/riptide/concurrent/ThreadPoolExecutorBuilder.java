package org.zalando.riptide.concurrent;

import lombok.AllArgsConstructor;
import lombok.With;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.Build;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.ElasticSize;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.FixedSize;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.KeepAliveTime;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.PreStart;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.QueueFirst;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.RejectedExecutions;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.ScaleFirst;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.Start;
import org.zalando.riptide.concurrent.ThreadPoolExecutors.Threads;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;
import java.util.concurrent.TimeUnit;
import java.util.function.UnaryOperator;
import static java.util.concurrent.Executors.defaultThreadFactory;
import static java.util.function.UnaryOperator.identity;
import static lombok.AccessLevel.PRIVATE;

@With(PRIVATE)
@AllArgsConstructor
final class ThreadPoolExecutorBuilder implements Start, FixedSize, ElasticSize, KeepAliveTime, QueueFirst, ScaleFirst, Threads, PreStart, RejectedExecutions, Build {

    private final Integer corePoolSize;

    private final Integer maximumPoolSize;

    private final Long keepAliveTime;

    private final TimeUnit unit;

    private final boolean allowCoreThreadTimeOut;

    private final BlockingQueue<Runnable> queue;

    private final ThreadFactory threadFactory;

    private final boolean preStart;

    private final RejectedExecutionHandler handler;

    private final UnaryOperator<BlockingQueue<Runnable>> queueProcessor;

    private final UnaryOperator<RejectedExecutionHandler> handlerProcessor;

    public ThreadPoolExecutorBuilder() {
        this(null, null, null, null, false, null, defaultThreadFactory(), false, new AbortPolicy(), identity(), identity());
    }

    @Override
    public FixedSize fixedSize(final int poolSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ElasticSize elasticSize(final int corePoolSize, final int maximumPoolSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadPoolExecutorBuilder withoutQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadPoolExecutorBuilder boundedQueue(final int queueSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadPoolExecutorBuilder unboundedQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadPoolExecutorBuilder keepAlive(final long time, final TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueueFirst queueFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScaleFirst scaleFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadPoolExecutorBuilder threadFactory(final ThreadFactory threadFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadPoolExecutorBuilder preStartThreads(final boolean preStartThreads) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadPoolExecutorBuilder handler(final RejectedExecutionHandler handler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ThreadPoolExecutor build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
