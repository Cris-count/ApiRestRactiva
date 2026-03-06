package com.example.sweet.application.usecase;

import com.example.sweet.domain.model.Sweet;
import com.example.sweet.domain.port.SweetRepositoryPort;
import reactor.core.publisher.Mono;

public class UpdateSweetUseCase {

    private final SweetRepositoryPort repository;

    public UpdateSweetUseCase(SweetRepositoryPort repository) {
        this.repository = repository;
    }

    public Mono<Sweet> execute(Long id, Sweet sweet) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Dulce no encontrado con id: " + id)))
                .flatMap(existing -> {
                    sweet.setId(id);
                    sweet.setFechaCreacion(existing.getFechaCreacion());
                    if (sweet.getEstado() == null || sweet.getEstado().isBlank()) {
                        sweet.setEstado(existing.getEstado());
                    }
                    return repository.save(sweet);
                });
    }
}
