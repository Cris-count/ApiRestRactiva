package com.example.sweet.adapters.outbound.repository;

import com.example.sweet.domain.model.Sweet;
import com.example.sweet.domain.port.SweetRepositoryPort;
import com.example.sweet.infrastructure.entity.SweetEntity;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class SweetRepositoryAdapter implements SweetRepositoryPort {

    private final SweetR2dbcRepository repository;

    public SweetRepositoryAdapter(SweetR2dbcRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Sweet> save(Sweet sweet) {
        SweetEntity entity = toEntity(sweet);
        return repository.save(entity).map(this::toDomain);
    }

    @Override
    public Mono<Sweet> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Flux<Sweet> findAll() {
        return repository.findAll().map(this::toDomain);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }

    private SweetEntity toEntity(Sweet domain) {
        SweetEntity e = new SweetEntity();
        e.setId(domain.getId());
        e.setNombre(domain.getNombre());
        e.setPrecio(domain.getPrecio());
        e.setMarca(domain.getMarca());
        e.setDescripcion(domain.getDescripcion());
        e.setCategoriaId(domain.getCategoriaId());
        e.setEstado(domain.getEstado() != null ? domain.getEstado() : "ACTIVO");
        e.setFechaCreacion(domain.getFechaCreacion());
        return e;
    }

    private Sweet toDomain(SweetEntity entity) {
        Sweet s = new Sweet();
        s.setId(entity.getId());
        s.setNombre(entity.getNombre());
        s.setPrecio(entity.getPrecio());
        s.setMarca(entity.getMarca());
        s.setDescripcion(entity.getDescripcion());
        s.setCategoriaId(entity.getCategoriaId());
        s.setEstado(entity.getEstado());
        s.setFechaCreacion(entity.getFechaCreacion());
        return s;
    }
}
