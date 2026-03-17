package com.myproject.spring.smartpark.config;

import jakarta.validation.constraints.Min;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "parking.overstay")
@Data
public class OverstayPropertiesConfig {

    @Min(1)
    private int minutes;

    private boolean enabled;
}
