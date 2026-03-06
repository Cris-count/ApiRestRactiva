package com.example.category.domain.port;

import com.example.category.domain.model.Category;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CategoryRepositoryPort {

    Mono<Category> save(Category category);

    Mono<Category> findById(Long id);

    Flux<Category> findAll();

    Mono<Void> deleteById(Long id);
}
