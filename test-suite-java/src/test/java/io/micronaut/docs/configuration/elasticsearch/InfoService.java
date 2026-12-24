package io.micronaut.docs.configuration.elasticsearch;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.InfoResponse;
import jakarta.inject.Singleton;

import java.io.IOException;

@Singleton
class InfoService {

    private final ElasticsearchClient client;

    InfoService(ElasticsearchClient client) {
        this.client = client;
    }

    InfoResponse info() throws IOException {
        // tag::query[]
        InfoResponse response =
                client.info(); // <1>
        // end::query[]
        return response;
    }
}
