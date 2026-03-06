package com.example.category.application.usecase;

import com.example.category.domain.model.Category;
import com.example.category.domain.port.CategoryRepositoryPort;
import reactor.core.publisher.Mono;

public class CreateCategoryUseCase {

    private final CategoryRepositoryPort repository;

    public CreateCategoryUseCase(CategoryRepositoryPort repository) {
        this.repository = repository;
    }

    public Mono<Category> execute(Category category) {
        if (category.getEstado() == null || category.getEstado().isBlank()) {
            category.setEstado("ACTIVO");
        }
        return repository.save(category);
    }
}
