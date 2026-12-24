package io.micronaut.docs.configuration.elasticsearch;

import io.micronaut.context.ApplicationContext;
import io.micronaut.elasticsearch.DefaultElasticsearchConfigurationProperties;
import org.apache.http.impl.nio.client.HttpAsyncClientBuilder;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class HttpAsyncClientBuilderFactoryTest {

    @Test
    void testBuilderIsReplaced() {
        try (var context = ApplicationContext.run(Map.of("spec.name", "HttpAsyncClientBuilderFactoryTest"))) {
            assertEquals(HttpAsyncClientBuilderFactory.class,
                context.getBeanDefinition(HttpAsyncClientBuilder.class).getDeclaringType().orElse(null));
            assertSame(context.getBean(HttpAsyncClientBuilder.class),
                context.getBean(DefaultElasticsearchConfigurationProperties.class).getHttpAsyncClientBuilder());
        }
    }
}
