package io.micronaut.docs.configuration.elasticsearch;

import io.micronaut.context.ApplicationContext;
import io.micronaut.context.ApplicationContextConfigurer;
import io.micronaut.context.annotation.ContextConfigurer;
import io.micronaut.context.env.Environment;
import io.micronaut.context.env.PropertySource;
import io.micronaut.elasticsearch.ElasticSearch;

import java.util.Map;

/**
 * Supplies the address of the Elasticsearch test container to the tests run with the
 * {@value #ELASTICSEARCH_ENVIRONMENT} environment, like the {@code TestPropertyProvider} of the Java, Groovy and Scala
 * tests does.
 * <p>
 * The configurer is written in Java because Micronaut Test calls {@code TestPropertyProvider} before the application
 * context, and with it the event loops of TypeScript, exists, so a TypeScript test class cannot supply the container
 * properties. It uses the {@link #configure(ApplicationContext)} callback because the {@link io.micronaut.context.ApplicationContextBuilder}
 * is configured before {@code @MicronautTest} selects the environments, so the environment can only be checked on the
 * built context.
 */
@ContextConfigurer
public class ElasticsearchTestConfigurer implements ApplicationContextConfigurer {

    public static final String ELASTICSEARCH_ENVIRONMENT = "elasticsearch";

    @Override
    public void configure(ApplicationContext applicationContext) {
        Environment environment = applicationContext.getEnvironment();
        if (environment.getActiveNames().contains(ELASTICSEARCH_ENVIRONMENT)) {
            environment.addPropertySource(PropertySource.of(ELASTICSEARCH_ENVIRONMENT, Map.copyOf(ElasticSearch.getProperties())));
        }
    }
}
