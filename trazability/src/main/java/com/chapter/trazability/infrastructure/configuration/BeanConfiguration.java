package com.chapter.trazability.infrastructure.configuration;

import com.chapter.trazability.domain.api.ITrazabilityServicePort;
import com.chapter.trazability.domain.spi.ITrazabilityPersistencePort;
import com.chapter.trazability.domain.usecase.TrazabilityUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final ITrazabilityPersistencePort persistencePort;

    @Bean
    public ITrazabilityServicePort traceabilityServicePort() {
        return new TrazabilityUseCase(persistencePort);
    }
}
