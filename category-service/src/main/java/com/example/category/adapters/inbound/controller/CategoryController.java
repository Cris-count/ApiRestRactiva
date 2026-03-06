package com.example.category.adapters.inbound.controller;

import com.example.category.application.usecase.*;
import com.example.category.adapters.inbound.dto.CategoryRequest;
import com.example.category.adapters.inbound.dto.CategoryResponse;
import com.example.category.adapters.inbound.mapper.CategoryMapper;
import com.example.category.domain.model.Category;
import com.example.category.infrastructure.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CreateCategoryUseCase createCategoryUseCase;
    private final GetCategoryByIdUseCase getCategoryByIdUseCase;
    private final ListCategoriesUseCase listCategoriesUseCase;
    private final UpdateCategoryUseCase updateCategoryUseCase;
    private final DeleteCategoryUseCase deleteCategoryUseCase;

    public CategoryController(CreateCategoryUseCase createCategoryUseCase,
                              GetCategoryByIdUseCase getCategoryByIdUseCase,
                              ListCategoriesUseCase listCategoriesUseCase,
                              UpdateCategoryUseCase updateCategoryUseCase,
                              DeleteCategoryUseCase deleteCategoryUseCase) {
        this.createCategoryUseCase = createCategoryUseCase;
        this.getCategoryByIdUseCase = getCategoryByIdUseCase;
        this.listCategoriesUseCase = listCategoriesUseCase;
        this.updateCategoryUseCase = updateCategoryUseCase;
        this.deleteCategoryUseCase = deleteCategoryUseCase;
    }

    @PostMapping
    public Mono<ResponseEntity<ApiResponse<CategoryResponse>>> create(@Valid @RequestBody CategoryRequest request) {
        Category category = CategoryMapper.toDomain(request);
        return createCategoryUseCase.execute(category)
                .map(c -> ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(CategoryMapper.toResponse(c))));
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<ApiResponse<CategoryResponse>>> getById(@PathVariable Long id) {
        return getCategoryByIdUseCase.execute(id)
                .map(c -> ResponseEntity.ok(ApiResponse.success(CategoryMapper.toResponse(c))));
    }

    @GetMapping
    public Mono<ResponseEntity<ApiResponse<List<CategoryResponse>>>> list() {
        return listCategoriesUseCase.execute()
                .map(CategoryMapper::toResponse)
                .collectList()
                .map(list -> ResponseEntity.ok(ApiResponse.success(list)));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<ApiResponse<CategoryResponse>>> update(@PathVariable Long id,
                                                                      @Valid @RequestBody CategoryRequest request) {
        Category category = CategoryMapper.toDomain(request);
        return updateCategoryUseCase.execute(id, category)
                .map(c -> ResponseEntity.ok(ApiResponse.success(CategoryMapper.toResponse(c))));
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<ApiResponse<Void>>> delete(@PathVariable Long id) {
        return deleteCategoryUseCase.execute(id)
                .then(Mono.fromCallable(() -> ResponseEntity.ok(ApiResponse.success(null))));
    }
}
