package com.ticket.management.configurations;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class SwaggerConfigTest {

    @Autowired
    private OpenAPI customOpenAPI;

    @Test
    public void customOpenAPI_ShouldReturnExpectedAPIConfig() {
        // Verify that the OpenAPI bean is not null
        assertThat(customOpenAPI).isNotNull();

        // Check metadata for the API
        Info info = customOpenAPI.getInfo();
        assertThat(info).isNotNull();
        assertThat(info.getTitle()).isEqualTo("Events Ticketing API");
        assertThat(info.getVersion()).isEqualTo("1.0");
        assertThat(info.getDescription()).isEqualTo("API documentation");
    }
}