package com.example.tennisscoringapi.config;

import com.example.tennisscoringapi.domain.service.port.GameManagementService;
import com.example.tennisscoringapi.domain.service.GameManagementServiceImpl;
import com.example.tennisscoringapi.domain.service.port.ScoreManagementService;
import com.example.tennisscoringapi.domain.service.ScoreManagementServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for domain services.
 */
@Configuration
public class DomainServiceConfiguration {

    @Bean
    public ScoreManagementService tennisScoreCalculator() {
        return new ScoreManagementServiceImpl();
    }

    @Bean
    public GameManagementService gameManagement(ScoreManagementService scoreCalculator) {
        return new GameManagementServiceImpl(scoreCalculator);
    }
}
