package org.zalando.riptide;

import lombok.AllArgsConstructor;
import java.util.Collection;
import java.util.Objects;
import java.util.function.BiFunction;

@AllArgsConstructor
final class CompositePlugin implements Plugin {

    private final Collection<Plugin> plugins;

    @Override
    public RequestExecution aroundAsync(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RequestExecution aroundDispatch(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RequestExecution aroundSerialization(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RequestExecution aroundNetwork(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RequestExecution combine(final RequestExecution execution, final BiFunction<Plugin, RequestExecution, RequestExecution> combiner) {
        RequestExecution result = execution;
        for (final Plugin plugin : plugins) {
            result = apply(plugin, result, combiner);
        }
        return result;
    }

    private RequestExecution apply(final Plugin plugin, final RequestExecution before, final BiFunction<Plugin, RequestExecution, RequestExecution> combiner) {
        final RequestExecution after = combiner.apply(plugin, before);
        if (Objects.equals(before, after)) {
            return after;
        }
        return new GuardedRequestExecution(after);
    }
}
