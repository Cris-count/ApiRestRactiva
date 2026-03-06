package com.example.sweet.adapters.inbound.mapper;

import com.example.sweet.adapters.inbound.dto.SweetRequest;
import com.example.sweet.adapters.inbound.dto.SweetResponse;
import com.example.sweet.domain.model.Sweet;

public final class SweetMapper {

    private SweetMapper() {}

    public static Sweet toDomain(SweetRequest request) {
        Sweet s = new Sweet();
        s.setNombre(request.getNombre());
        s.setPrecio(request.getPrecio());
        s.setMarca(request.getMarca());
        s.setDescripcion(request.getDescripcion());
        s.setCategoriaId(request.getCategoriaId());
        s.setEstado(request.getEstado() != null ? request.getEstado() : "ACTIVO");
        return s;
    }

    public static SweetResponse toResponse(Sweet domain) {
        SweetResponse r = new SweetResponse();
        r.setId(domain.getId());
        r.setNombre(domain.getNombre());
        r.setPrecio(domain.getPrecio());
        r.setMarca(domain.getMarca());
        r.setDescripcion(domain.getDescripcion());
        r.setCategoriaId(domain.getCategoriaId());
        r.setEstado(domain.getEstado());
        r.setFechaCreacion(domain.getFechaCreacion());
        return r;
    }
}
