package org.zalando.riptide.autoconfigure;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.BeanReference;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.springframework.beans.factory.support.AbstractBeanDefinition;
import org.springframework.beans.factory.support.AutowireCandidateQualifier;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.ManagedList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import static org.zalando.riptide.autoconfigure.Name.name;

@AllArgsConstructor
@Slf4j
final class Registry {

    private final BeanDefinitionRegistry registry;

    String registerIfAbsent(final String id, final Class<?> suffix, final Supplier<BeanDefinitionBuilder> factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String registerIfAbsent(final Name name, final Supplier<BeanDefinitionBuilder> factory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<BeanReference> findRef(final String id, final Class<?>... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<String> find(final String id, final Class<?>... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<String> find(final Name name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BeanReference ref(final String beanName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> List<T> list(final T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
