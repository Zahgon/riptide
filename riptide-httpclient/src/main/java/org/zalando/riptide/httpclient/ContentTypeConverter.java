package org.zalando.riptide.httpclient;

import org.apache.hc.core5.http.ContentType;
import org.springframework.http.MediaType;

public class ContentTypeConverter {

    private ContentTypeConverter() {
    }

    public static ContentType toContentType(MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
