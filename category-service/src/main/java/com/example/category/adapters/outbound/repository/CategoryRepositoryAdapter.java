package com.example.category.adapters.outbound.repository;

import com.example.category.domain.model.Category;
import com.example.category.domain.port.CategoryRepositoryPort;
import com.example.category.infrastructure.entity.CategoryEntity;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class CategoryRepositoryAdapter implements CategoryRepositoryPort {

    private final CategoryR2dbcRepository repository;

    public CategoryRepositoryAdapter(CategoryR2dbcRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Category> save(Category category) {
        CategoryEntity entity = toEntity(category);
        return repository.save(entity)
                .map(this::toDomain);
    }

    @Override
    public Mono<Category> findById(Long id) {
        return repository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public Flux<Category> findAll() {
        return repository.findAll()
                .map(this::toDomain);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }

    private CategoryEntity toEntity(Category domain) {
        CategoryEntity e = new CategoryEntity();
        e.setId(domain.getId());
        e.setNombre(domain.getNombre());
        e.setDescripcion(domain.getDescripcion());
        e.setEstado(domain.getEstado() != null ? domain.getEstado() : "ACTIVO");
        return e;
    }

    private Category toDomain(CategoryEntity entity) {
        return new Category(entity.getId(), entity.getNombre(), entity.getDescripcion(), entity.getEstado());
    }
}
