package com.example.sweet.infrastructure.config;

import com.example.sweet.application.usecase.*;
import com.example.sweet.domain.port.SweetRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public CreateSweetUseCase createSweetUseCase(SweetRepositoryPort repository) {
        return new CreateSweetUseCase(repository);
    }

    @Bean
    public GetSweetByIdUseCase getSweetByIdUseCase(SweetRepositoryPort repository) {
        return new GetSweetByIdUseCase(repository);
    }

    @Bean
    public ListSweetsUseCase listSweetsUseCase(SweetRepositoryPort repository) {
        return new ListSweetsUseCase(repository);
    }

    @Bean
    public UpdateSweetUseCase updateSweetUseCase(SweetRepositoryPort repository) {
        return new UpdateSweetUseCase(repository);
    }

    @Bean
    public DeleteSweetUseCase deleteSweetUseCase(SweetRepositoryPort repository) {
        return new DeleteSweetUseCase(repository);
    }
}
