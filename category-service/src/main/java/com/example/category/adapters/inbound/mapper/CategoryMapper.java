package com.example.category.adapters.inbound.mapper;

import com.example.category.adapters.inbound.dto.CategoryRequest;
import com.example.category.adapters.inbound.dto.CategoryResponse;
import com.example.category.domain.model.Category;

public final class CategoryMapper {

    private CategoryMapper() {
    }

    public static Category toDomain(CategoryRequest request) {
        Category c = new Category();
        c.setNombre(request.getNombre());
        c.setDescripcion(request.getDescripcion());
        c.setEstado(request.getEstado() != null ? request.getEstado() : "ACTIVO");
        return c;
    }

    public static CategoryResponse toResponse(Category domain) {
        return new CategoryResponse(
                domain.getId(),
                domain.getNombre(),
                domain.getDescripcion(),
                domain.getEstado()
        );
    }
}
