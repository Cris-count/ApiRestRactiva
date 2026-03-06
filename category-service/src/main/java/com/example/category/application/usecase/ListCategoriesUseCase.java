package com.example.category.application.usecase;

import com.example.category.domain.model.Category;
import com.example.category.domain.port.CategoryRepositoryPort;
import reactor.core.publisher.Flux;

public class ListCategoriesUseCase {

    private final CategoryRepositoryPort repository;

    public ListCategoriesUseCase(CategoryRepositoryPort repository) {
        this.repository = repository;
    }

    public Flux<Category> execute() {
        return repository.findAll();
    }
}
