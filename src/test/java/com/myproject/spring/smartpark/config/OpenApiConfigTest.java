package com.myproject.spring.smartpark.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class OpenApiConfigTest {

    @Autowired
    private OpenApiConfig openApiConfig;

    @Test
    void apiInfo_shouldCreateOpenAPIBean() {
        var openAPI = openApiConfig.apiInfo();

        assertNotNull(openAPI);
        assertNotNull(openAPI.getInfo());
        assertEquals("Parking Management API", openAPI.getInfo().getTitle());
        assertEquals("1.0.0", openAPI.getInfo().getVersion());
        assertEquals("Jhoman Manalansan", openAPI.getInfo().getContact().getName());
    }
}
