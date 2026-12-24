import { ElasticsearchAsyncClient } from "java:co.elastic.clients.elasticsearch";
import type { InfoResponse } from "java:co.elastic.clients.elasticsearch.core";
import { Singleton } from "java:jakarta.inject";

@Singleton
export class InfoService {

    constructor(private readonly client: ElasticsearchAsyncClient) {
    }

    async info(): Promise<InfoResponse> {
        // tag::query[]
        const response: InfoResponse =
            await this.client.info(); // <1>
        // end::query[]
        return response;
    }
}
