package com.example.category.application.usecase;

import com.example.category.domain.model.Category;
import com.example.category.domain.port.CategoryRepositoryPort;
import reactor.core.publisher.Mono;

public class GetCategoryByIdUseCase {

    private final CategoryRepositoryPort repository;

    public GetCategoryByIdUseCase(CategoryRepositoryPort repository) {
        this.repository = repository;
    }

    public Mono<Category> execute(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Categoría no encontrada con id: " + id)));
    }
}
