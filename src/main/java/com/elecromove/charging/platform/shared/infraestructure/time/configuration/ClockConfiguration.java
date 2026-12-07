package com.elecromove.charging.platform.shared.infraestructure.time.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

@Configuration
public class ClockConfiguration {
    public static final ZoneId BUSINESS_ZONE = ZoneId.of("America/Lima");
    @Bean
    public Clock clock() {
        return Clock.system(BUSINESS_ZONE);
    }
}