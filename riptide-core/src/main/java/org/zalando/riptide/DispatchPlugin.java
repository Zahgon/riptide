package org.zalando.riptide;

import lombok.AllArgsConstructor;
import static org.zalando.fauxpas.FauxPas.throwingFunction;

@AllArgsConstructor
final class DispatchPlugin implements Plugin {

    private final MessageReader reader;

    @Override
    public RequestExecution aroundDispatch(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
