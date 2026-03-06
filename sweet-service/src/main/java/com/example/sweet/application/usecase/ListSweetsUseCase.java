package com.example.sweet.application.usecase;

import com.example.sweet.domain.model.Sweet;
import com.example.sweet.domain.port.SweetRepositoryPort;
import reactor.core.publisher.Flux;

public class ListSweetsUseCase {

    private final SweetRepositoryPort repository;

    public ListSweetsUseCase(SweetRepositoryPort repository) {
        this.repository = repository;
    }

    public Flux<Sweet> execute() {
        return repository.findAll();
    }
}
