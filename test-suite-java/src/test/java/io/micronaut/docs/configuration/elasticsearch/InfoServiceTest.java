package io.micronaut.docs.configuration.elasticsearch;

import io.micronaut.elasticsearch.ElasticSearch;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.micronaut.test.support.TestPropertyProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.IOException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@MicronautTest(startApplication = false)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class InfoServiceTest implements TestPropertyProvider {

    @Override
    public Map<String, String> getProperties() {
        return ElasticSearch.getProperties();
    }

    @Test
    void testInfo(InfoService infoService) throws IOException {
        assertEquals("docker-cluster", infoService.info().clusterName());
    }
}
