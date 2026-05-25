package org.zalando.riptide;

import com.google.common.collect.ImmutableList;
import lombok.AllArgsConstructor;
import lombok.With;
import org.organicdesign.fp.collections.ImList;
import org.organicdesign.fp.collections.PersistentVector;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.client.RestTemplate;
import org.zalando.riptide.Http.ConfigurationStage;
import org.zalando.riptide.Http.ExecutorStage;
import org.zalando.riptide.Http.FinalStage;
import org.zalando.riptide.Http.RequestFactoryStage;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import static com.google.common.base.MoreObjects.firstNonNull;
import static com.google.common.base.Preconditions.checkArgument;
import static lombok.AccessLevel.PRIVATE;
import static org.zalando.riptide.Plugin.composite;

@With(PRIVATE)
@AllArgsConstructor(access = PRIVATE)
final class DefaultHttpBuilder implements ExecutorStage, RequestFactoryStage, ConfigurationStage, FinalStage {

    private static class Converters {

        private static final ImmutableList<HttpMessageConverter<?>> DEFAULT = ImmutableList.copyOf(new RestTemplate().getMessageConverters());

        private Converters() {
        }
    }

    private static class Plugins {

        private static final ImmutableList<Plugin> DEFAULT = ImmutableList.copyOf(ServiceLoader.load(Plugin.class));

        private Plugins() {
        }
    }

    private static final UrlResolution DEFAULT_RESOLUTION = UrlResolution.RFC;

    private final Executor executor;

    private final IO io;

    private final ImList<HttpMessageConverter<?>> converters;

    private final Supplier<URI> baseUrl;

    private final UrlResolution resolution;

    private final ImList<Plugin> plugins;

    DefaultHttpBuilder() {
        this(null, null, PersistentVector.empty(), () -> null, DEFAULT_RESOLUTION, PersistentVector.empty());
    }

    @Override
    public RequestFactoryStage executor(final Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage requestFactory(final ClientHttpRequestFactory factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage defaultConverters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage converters(@Nonnull final Iterable<HttpMessageConverter<?>> converters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage converter(final HttpMessageConverter<?> converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage baseUrl(@Nullable final String baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage baseUrl(@Nullable final URI baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage baseUrl(final Supplier<URI> baseUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private URI checkAbsoluteBaseUrl(@Nullable final URI baseUrl) {
        checkArgument(baseUrl == null || baseUrl.isAbsolute(), "Base URL is not absolute");
        return baseUrl;
    }

    @Override
    public ConfigurationStage urlResolution(@Nullable final UrlResolution resolution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage defaultPlugins() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage plugins(final Iterable<Plugin> plugins) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationStage plugin(final Plugin plugin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Http build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<HttpMessageConverter<?>> converters() {
        return converters.isEmpty() ? Converters.DEFAULT : converters;
    }

    private List<Plugin> plugins() {
        return plugins.isEmpty() ? Plugins.DEFAULT : plugins;
    }
}
