package com.example.sweet.domain.port;

import com.example.sweet.domain.model.Sweet;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface SweetRepositoryPort {

    Mono<Sweet> save(Sweet sweet);

    Mono<Sweet> findById(Long id);

    Flux<Sweet> findAll();

    Mono<Void> deleteById(Long id);
}
