package org.zalando.riptide.chaos;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apiguardian.api.API;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.riptide.RequestExecution;
import javax.annotation.Nonnull;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.zalando.fauxpas.FauxPas.throwingFunction;
import static org.zalando.riptide.chaos.EmptyInputStream.EMPTY;

@API(status = EXPERIMENTAL)
@AllArgsConstructor
@Slf4j
public final class ErrorResponseInjection implements FailureInjection {

    private final Probability probability;

    private final List<HttpStatus> statuses;

    @Override
    public RequestExecution inject(final RequestExecution execution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClientHttpResponse injectIfNecessary(final ClientHttpResponse response) throws IOException {
        final HttpStatusCode statusCode = response.getStatusCode();
        if (statusCode.isError()) {
            // only inject error response if not failed already
            return response;
        }
        try (response) {
            final HttpStatus status = choose();
            log.debug("Injecting '{}' error response", status);
            return new ErrorClientHttpResponse(status);
        }
    }

    private HttpStatus choose() {
        return statuses.get(ThreadLocalRandom.current().nextInt(statuses.size()));
    }

    private record ErrorClientHttpResponse(HttpStatus status) implements ClientHttpResponse {

        @Nonnull
        @Override
        public HttpStatus getStatusCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public String getStatusText() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public HttpHeaders getHeaders() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nonnull
        @Override
        public InputStream getBody() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
