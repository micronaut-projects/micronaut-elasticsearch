package io.micronaut.docs.configuration.elasticsearch

import co.elastic.clients.elasticsearch.ElasticsearchClient
import co.elastic.clients.elasticsearch.core.InfoResponse
import jakarta.inject.Singleton

@Singleton
class InfoService(client: ElasticsearchClient):

  def info(): InfoResponse =
    // tag::query[]
    val response =
      client.info() // <1>
    // end::query[]
    response
