package io.micronaut.docs.configuration.elasticsearch

import io.micronaut.context.ApplicationContext
import io.micronaut.elasticsearch.DefaultElasticsearchConfigurationProperties
import org.apache.http.impl.nio.client.HttpAsyncClientBuilder
import spock.lang.AutoCleanup
import spock.lang.Specification

class HttpAsyncClientBuilderFactorySpec extends Specification {

    @AutoCleanup
    ApplicationContext context = ApplicationContext.run("spec.name": "HttpAsyncClientBuilderFactorySpec")

    void "the HttpAsyncClientBuilder bean is replaced"() {
        expect:
        context.getBeanDefinition(HttpAsyncClientBuilder).declaringType.get() == HttpAsyncClientBuilderFactory
        context.getBean(DefaultElasticsearchConfigurationProperties).httpAsyncClientBuilder.is(context.getBean(HttpAsyncClientBuilder))
    }
}
