package io.micronaut.docs.configuration.elasticsearch

import io.micronaut.context.ApplicationContext
import io.micronaut.elasticsearch.DefaultElasticsearchConfigurationProperties
import org.apache.http.impl.nio.client.HttpAsyncClientBuilder
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Test

import java.util
import scala.util.Using

class HttpAsyncClientBuilderFactoryTest:

  @Test
  def testBuilderIsReplaced(): Unit =
    Using.resource(ApplicationContext.run(util.Map.of("spec.name", "HttpAsyncClientBuilderFactoryTest"))): context =>
      assertEquals(
        classOf[HttpAsyncClientBuilderFactory],
        context.getBeanDefinition(classOf[HttpAsyncClientBuilder]).getDeclaringType.orElse(null)
      )
      assertSame(
        context.getBean(classOf[HttpAsyncClientBuilder]),
        context.getBean(classOf[DefaultElasticsearchConfigurationProperties]).getHttpAsyncClientBuilder
      )
