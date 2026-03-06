package com.example.sweet.application.usecase;

import com.example.sweet.domain.model.Sweet;
import com.example.sweet.domain.port.SweetRepositoryPort;
import reactor.core.publisher.Mono;

public class GetSweetByIdUseCase {

    private final SweetRepositoryPort repository;

    public GetSweetByIdUseCase(SweetRepositoryPort repository) {
        this.repository = repository;
    }

    public Mono<Sweet> execute(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Dulce no encontrado con id: " + id)));
    }
}
