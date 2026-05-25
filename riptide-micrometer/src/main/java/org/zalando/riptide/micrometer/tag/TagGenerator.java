package org.zalando.riptide.micrometer.tag;

import com.google.common.collect.Lists;
import io.micrometer.core.instrument.Tag;
import org.apiguardian.api.API;
import org.springframework.http.client.ClientHttpResponse;
import org.zalando.riptide.RequestArguments;
import javax.annotation.CheckReturnValue;
import java.io.IOException;
import java.util.Collections;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;

@API(status = EXPERIMENTAL)
public interface TagGenerator {

    @CheckReturnValue
    default Iterable<Tag> onRequest(final RequestArguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CheckReturnValue
    default Iterable<Tag> onResponse(final RequestArguments arguments, final ClientHttpResponse response) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CheckReturnValue
    default Iterable<Tag> onError(final RequestArguments arguments, final Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TagGenerator composite(final TagGenerator generator, final TagGenerator... generators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TagGenerator composite(final Iterable<TagGenerator> generators) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
