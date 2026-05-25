package org.zalando.riptide;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpOutputMessage;
import org.zalando.riptide.RequestArguments.Entity;
import java.io.IOException;

@AllArgsConstructor
final class SerializationPlugin implements Plugin {

    private final MessageWriter writer;

    @Override
    public RequestExecution aroundSerialization(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @AllArgsConstructor
    private class SerializingEntity implements Entity {

        private final RequestArguments arguments;

        @Override
        public void writeTo(final HttpOutputMessage message) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
