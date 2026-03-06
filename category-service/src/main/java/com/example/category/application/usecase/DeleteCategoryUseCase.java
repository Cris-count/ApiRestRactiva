package com.example.category.application.usecase;

import com.example.category.domain.port.CategoryRepositoryPort;
import reactor.core.publisher.Mono;

public class DeleteCategoryUseCase {

    private final CategoryRepositoryPort repository;

    public DeleteCategoryUseCase(CategoryRepositoryPort repository) {
        this.repository = repository;
    }

    public Mono<Void> execute(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Categoría no encontrada con id: " + id)))
                .flatMap(c -> repository.deleteById(id));
    }
}
