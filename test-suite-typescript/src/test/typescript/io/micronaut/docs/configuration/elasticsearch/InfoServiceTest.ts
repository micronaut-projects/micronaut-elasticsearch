import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { InfoService } from "./InfoService";

// The address of the Elasticsearch container is supplied by ElasticsearchTestConfigurer for the "elasticsearch"
// environment
@MicronautTest({ environments: ["elasticsearch"], startApplication: false })
export class InfoServiceTest {

    @Inject
    private infoService!: InfoService;

    @Test
    async testInfo(): Promise<void> {
        const info = await this.infoService.info();

        Assertions.assertEquals("docker-cluster", info.clusterName());
    }
}
