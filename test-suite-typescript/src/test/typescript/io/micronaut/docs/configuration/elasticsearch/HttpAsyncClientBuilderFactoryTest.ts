import type { ApplicationContext } from "java:io.micronaut.context";
import { Property } from "java:io.micronaut.context.annotation";
import { DefaultElasticsearchConfigurationProperties } from "java:io.micronaut.elasticsearch";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { HttpAsyncClientBuilder } from "java:org.apache.http.impl.nio.client";
import { Assertions, Test } from "java:org.junit.jupiter.api";

@Property({ name: "spec.name", value: "HttpAsyncClientBuilderFactoryTest" })
@MicronautTest({ startApplication: false })
export class HttpAsyncClientBuilderFactoryTest {

    @Inject
    private context!: ApplicationContext;

    @Test
    testBuilderIsReplaced(): void {
        const factory = this.context.getBeanDefinition(HttpAsyncClientBuilder).getDeclaringType().get();
        Assertions.assertEquals("HttpAsyncClientBuilderFactory", factory.getSimpleName());
        Assertions.assertSame(this.context.getBean(HttpAsyncClientBuilder),
            this.context.getBean(DefaultElasticsearchConfigurationProperties).getHttpAsyncClientBuilder());
    }
}
