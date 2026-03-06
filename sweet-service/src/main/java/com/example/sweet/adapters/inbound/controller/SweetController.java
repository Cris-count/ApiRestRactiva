package com.example.sweet.adapters.inbound.controller;

import com.example.sweet.application.usecase.*;
import com.example.sweet.adapters.inbound.dto.SweetRequest;
import com.example.sweet.adapters.inbound.dto.SweetResponse;
import com.example.sweet.adapters.inbound.mapper.SweetMapper;
import com.example.sweet.domain.model.Sweet;
import com.example.sweet.infrastructure.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/sweets")
public class SweetController {

    private final CreateSweetUseCase createSweetUseCase;
    private final GetSweetByIdUseCase getSweetByIdUseCase;
    private final ListSweetsUseCase listSweetsUseCase;
    private final UpdateSweetUseCase updateSweetUseCase;
    private final DeleteSweetUseCase deleteSweetUseCase;

    public SweetController(CreateSweetUseCase createSweetUseCase,
                           GetSweetByIdUseCase getSweetByIdUseCase,
                           ListSweetsUseCase listSweetsUseCase,
                           UpdateSweetUseCase updateSweetUseCase,
                           DeleteSweetUseCase deleteSweetUseCase) {
        this.createSweetUseCase = createSweetUseCase;
        this.getSweetByIdUseCase = getSweetByIdUseCase;
        this.listSweetsUseCase = listSweetsUseCase;
        this.updateSweetUseCase = updateSweetUseCase;
        this.deleteSweetUseCase = deleteSweetUseCase;
    }

    @PostMapping
    public Mono<ResponseEntity<ApiResponse<SweetResponse>>> create(@Valid @RequestBody SweetRequest request) {
        Sweet sweet = SweetMapper.toDomain(request);
        return createSweetUseCase.execute(sweet)
                .map(s -> ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(SweetMapper.toResponse(s))));
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<ApiResponse<SweetResponse>>> getById(@PathVariable Long id) {
        return getSweetByIdUseCase.execute(id)
                .map(s -> ResponseEntity.ok(ApiResponse.success(SweetMapper.toResponse(s))));
    }

    @GetMapping
    public Mono<ResponseEntity<ApiResponse<List<SweetResponse>>>> list() {
        return listSweetsUseCase.execute()
                .map(SweetMapper::toResponse)
                .collectList()
                .map(list -> ResponseEntity.ok(ApiResponse.success(list)));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<ApiResponse<SweetResponse>>> update(@PathVariable Long id,
                                                                    @Valid @RequestBody SweetRequest request) {
        Sweet sweet = SweetMapper.toDomain(request);
        return updateSweetUseCase.execute(id, sweet)
                .map(s -> ResponseEntity.ok(ApiResponse.success(SweetMapper.toResponse(s))));
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<ApiResponse<Void>>> delete(@PathVariable Long id) {
        return deleteSweetUseCase.execute(id)
                .then(Mono.fromCallable(() -> ResponseEntity.ok(ApiResponse.success(null))));
    }
}
