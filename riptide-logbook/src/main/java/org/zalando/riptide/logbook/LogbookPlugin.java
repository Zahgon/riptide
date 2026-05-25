package org.zalando.riptide.logbook;

import lombok.AllArgsConstructor;
import org.apiguardian.api.API;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.StreamingHttpOutputMessage;
import org.zalando.logbook.Logbook;
import org.zalando.logbook.Logbook.RequestWritingStage;
import org.zalando.logbook.Logbook.ResponseProcessingStage;
import org.zalando.riptide.Plugin;
import org.zalando.riptide.RequestArguments;
import org.zalando.riptide.RequestArguments.Entity;
import org.zalando.riptide.RequestExecution;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.zalando.fauxpas.FauxPas.throwingConsumer;

@API(status = EXPERIMENTAL)
@AllArgsConstructor
public final class LogbookPlugin implements Plugin {

    private final Logbook logbook;

    @Override
    public RequestExecution aroundNetwork(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @AllArgsConstructor
    private final class LogbookEntity implements Entity {

        private final Entity entity;

        private final RequestArguments arguments;

        private final Consumer<ResponseProcessingStage> next;

        LogbookEntity(final RequestArguments arguments, final Consumer<ResponseProcessingStage> next) {
            this(arguments.getEntity(), arguments, next);
        }

        @Override
        public void writeTo(final HttpOutputMessage message) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Process process(final HttpOutputMessage message) throws IOException {
            final LocalRequest request = new LocalRequest(arguments);
            final HttpHeaders headers = message.getHeaders();
            final RequestWritingStage writing = logbook.process(request);
            return new Process(request, headers, writing);
        }

        @Override
        public boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @AllArgsConstructor
        private final class Process implements Closeable {

            private final LocalRequest request;

            private final HttpHeaders headers;

            private final RequestWritingStage writing;

            void writeTo(final OutputStream stream) throws IOException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void close() throws IOException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
