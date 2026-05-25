package org.zalando.riptide;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.client.RestClientException;
import javax.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import static java.lang.String.format;

@AllArgsConstructor
final class DefaultMessageWriter implements MessageWriter {

    private final List<HttpMessageConverter<?>> converters;

    @Override
    public void write(final HttpOutputMessage request, final RequestArguments arguments) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // guarded by HttpMessageConverter#canWrite
    @SuppressWarnings("unchecked")
    private <T> HttpMessageConverter<T> cast(final HttpMessageConverter<?> converter) {
        return (HttpMessageConverter<T>) converter;
    }

    private RestClientException fail(final Class<?> type, @Nullable final MediaType contentType) {
        final String message = format("Could not write request: no suitable HttpMessageConverter found for request type [%s]", type.getName());
        if (contentType == null) {
            return new RestClientException(message);
        } else {
            return new RestClientException(format("%s and content type [%s]", message, contentType));
        }
    }
}
