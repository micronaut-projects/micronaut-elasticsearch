// tag::class[]
import { Factory, Replaces } from "java:io.micronaut.context.annotation";
// end::class[]
import { Requires } from "java:io.micronaut.context.annotation";
// tag::class[]
import { Singleton } from "java:jakarta.inject";
import { AuthScope, UsernamePasswordCredentials } from "java:org.apache.http.auth";
import { BasicCredentialsProvider } from "java:org.apache.http.impl.client";
import { HttpAsyncClientBuilder } from "java:org.apache.http.impl.nio.client";

// end::class[]
@Requires({ property: "spec.name", value: "HttpAsyncClientBuilderFactoryTest" })
// tag::class[]
@Factory
export class HttpAsyncClientBuilderFactory {

    @Replaces(HttpAsyncClientBuilder)
    @Singleton
    builder(): HttpAsyncClientBuilder {
        const credentialsProvider = new BasicCredentialsProvider();
        credentialsProvider.setCredentials(AuthScope.ANY,
            new UsernamePasswordCredentials("user", "password"));

        return HttpAsyncClientBuilder.create()
            .setDefaultCredentialsProvider(credentialsProvider);
    }
}
// end::class[]
