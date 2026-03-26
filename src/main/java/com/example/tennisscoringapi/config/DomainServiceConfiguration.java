package com.example.tennisscoringapi.config;

import com.example.tennisscoringapi.domain.service.port.GameManagementService;
import com.example.tennisscoringapi.domain.service.GameManagementServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for domain services.
 */
@Configuration
public class DomainServiceConfiguration {

    @Bean
    public GameManagementService gameManagement() {
        return new GameManagementServiceImpl();
    }
}
