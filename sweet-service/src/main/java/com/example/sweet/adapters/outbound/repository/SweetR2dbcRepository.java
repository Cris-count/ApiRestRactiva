package com.example.sweet.adapters.outbound.repository;

import com.example.sweet.infrastructure.entity.SweetEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;

public interface SweetR2dbcRepository extends R2dbcRepository<SweetEntity, Long> {
}
