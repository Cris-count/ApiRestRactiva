package com.example.category.adapters.outbound.repository;

import com.example.category.infrastructure.entity.CategoryEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface CategoryR2dbcRepository extends R2dbcRepository<CategoryEntity, Long> {
}
