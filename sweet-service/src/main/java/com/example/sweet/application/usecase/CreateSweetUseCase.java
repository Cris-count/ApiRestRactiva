package com.example.sweet.application.usecase;

import com.example.sweet.domain.model.Sweet;
import com.example.sweet.domain.port.SweetRepositoryPort;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

public class CreateSweetUseCase {

    private final SweetRepositoryPort repository;

    public CreateSweetUseCase(SweetRepositoryPort repository) {
        this.repository = repository;
    }

    public Mono<Sweet> execute(Sweet sweet) {
        if (sweet.getEstado() == null || sweet.getEstado().isBlank()) {
            sweet.setEstado("ACTIVO");
        }
        sweet.setFechaCreacion(LocalDateTime.now());
        return repository.save(sweet);
    }
}
