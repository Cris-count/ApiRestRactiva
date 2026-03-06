package com.example.sweet.application.usecase;

import com.example.sweet.domain.port.SweetRepositoryPort;
import reactor.core.publisher.Mono;

public class DeleteSweetUseCase {

    private final SweetRepositoryPort repository;

    public DeleteSweetUseCase(SweetRepositoryPort repository) {
        this.repository = repository;
    }

    public Mono<Void> execute(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Dulce no encontrado con id: " + id)))
                .flatMap(s -> repository.deleteById(id));
    }
}
