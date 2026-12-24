package io.micronaut.docs.configuration.elasticsearch

// tag::class[]
import io.micronaut.context.annotation.Factory
import io.micronaut.context.annotation.Replaces
// end::class[]
import io.micronaut.context.annotation.Requires
// tag::class[]
import jakarta.inject.Singleton
import org.apache.http.auth.AuthScope
import org.apache.http.auth.UsernamePasswordCredentials
import org.apache.http.impl.client.BasicCredentialsProvider
import org.apache.http.impl.nio.client.HttpAsyncClientBuilder

// end::class[]
@Requires(property = "spec.name", value = "HttpAsyncClientBuilderFactoryTest")
// tag::class[]
@Factory
class HttpAsyncClientBuilderFactory:

  @Replaces(classOf[HttpAsyncClientBuilder])
  @Singleton
  def builder(): HttpAsyncClientBuilder =
    val credentialsProvider = BasicCredentialsProvider()
    credentialsProvider.setCredentials(AuthScope.ANY, UsernamePasswordCredentials("user", "password"))

    HttpAsyncClientBuilder.create()
      .setDefaultCredentialsProvider(credentialsProvider)
// end::class[]
