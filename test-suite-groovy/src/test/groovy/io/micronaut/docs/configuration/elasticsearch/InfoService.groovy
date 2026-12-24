package io.micronaut.docs.configuration.elasticsearch

import co.elastic.clients.elasticsearch.ElasticsearchClient
import co.elastic.clients.elasticsearch.core.InfoResponse
import jakarta.inject.Singleton

@Singleton
class InfoService {

    private final ElasticsearchClient client

    InfoService(ElasticsearchClient client) {
        this.client = client
    }

    InfoResponse info() {
        // tag::query[]
        InfoResponse response =
                client.info() // <1>
        // end::query[]
        response
    }
}
