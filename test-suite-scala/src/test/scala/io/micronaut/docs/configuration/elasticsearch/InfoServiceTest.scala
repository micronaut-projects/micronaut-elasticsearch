package io.micronaut.docs.configuration.elasticsearch

import io.micronaut.elasticsearch.ElasticSearch
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance

import java.util

@MicronautTest(startApplication = false)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class InfoServiceTest extends TestPropertyProvider:

  override def getProperties: util.Map[String, String] = ElasticSearch.getProperties

  @Test
  def testInfo(infoService: InfoService): Unit =
    assertEquals("docker-cluster", infoService.info().clusterName())
