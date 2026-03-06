package com.example.category.application.usecase;

import com.example.category.domain.model.Category;
import com.example.category.domain.port.CategoryRepositoryPort;
import reactor.core.publisher.Mono;

public class UpdateCategoryUseCase {

    private final CategoryRepositoryPort repository;

    public UpdateCategoryUseCase(CategoryRepositoryPort repository) {
        this.repository = repository;
    }

    public Mono<Category> execute(Long id, Category category) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Categoría no encontrada con id: " + id)))
                .flatMap(existing -> {
                    category.setId(id);
                    if (category.getEstado() == null || category.getEstado().isBlank()) {
                        category.setEstado(existing.getEstado());
                    }
                    return repository.save(category);
                });
    }
}
