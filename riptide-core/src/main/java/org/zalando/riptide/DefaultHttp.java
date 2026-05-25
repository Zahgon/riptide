package org.zalando.riptide;

import org.springframework.http.HttpMethod;
import java.net.URI;
import java.util.Arrays;
import java.util.function.Supplier;
import static java.util.Objects.requireNonNull;

final class DefaultHttp implements Http {

    private final RequestExecution network;

    private final Supplier<URI> baseUrl;

    private final RequestArguments arguments;

    private final Plugin plugin;

    DefaultHttp(final IO io, final Supplier<URI> baseUrl, final UrlResolution resolution, final Plugin plugin) {
        this.network = new GuardedRequestExecution(io);
        this.baseUrl = requireNonNull(baseUrl, "base url provider");
        this.arguments = RequestArguments.create().withUrlResolution(resolution);
        this.plugin = plugin;
    }

    @Override
    public final AttributeStage get(final String uriTemplate, final Object... urlVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage get(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage head(final String uriTemplate, final Object... urlVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage head(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage head() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage post(final String uriTemplate, final Object... urlVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage post(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage post() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage put(final String uriTemplate, final Object... urlVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage put(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage put() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage patch(final String uriTemplate, final Object... urlVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage patch(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage patch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage delete(final String uriTemplate, final Object... urlVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage delete(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage delete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage options(final String uriTemplate, final Object... urlVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage options(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage options() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage trace(final String uriTemplate, final Object... urlVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage trace(final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final AttributeStage trace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AttributeStage execute(final HttpMethod method, final String uriTemplate, final Object... uriVariables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AttributeStage execute(final HttpMethod method, final URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AttributeStage execute(final HttpMethod method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private AttributeStage execute(final RequestArguments arguments) {
        return new Requester(network, arguments, plugin);
    }
}
