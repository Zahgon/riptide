package org.zalando.riptide;

import com.google.common.reflect.TypeParameter;
import com.google.common.reflect.TypeToken;
import org.apiguardian.api.API;
import org.springframework.http.ResponseEntity;
import java.util.List;
import static org.apiguardian.api.API.Status.STABLE;

@API(status = STABLE)
public final class Types {

    private Types() {
    }

    public static <T> TypeToken<List<T>> listOf(final Class<T> entityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("serial")
    public static <T> TypeToken<List<T>> listOf(final TypeToken<T> entityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> TypeToken<ResponseEntity<T>> responseEntityOf(final Class<T> entityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> TypeToken<ResponseEntity<T>> responseEntityOf(final TypeToken<T> entityType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
