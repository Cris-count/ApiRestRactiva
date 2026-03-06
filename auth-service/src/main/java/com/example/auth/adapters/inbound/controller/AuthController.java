package com.example.auth.adapters.inbound.controller;

import com.example.auth.application.usecase.LoginUseCase;
import com.example.auth.application.usecase.RegisterUseCase;
import com.example.auth.application.usecase.ValidateTokenUseCase;
import com.example.auth.adapters.inbound.dto.LoginRequest;
import com.example.auth.adapters.inbound.dto.LoginResponse;
import com.example.auth.adapters.inbound.dto.RegisterRequest;
import com.example.auth.adapters.inbound.dto.RegisterResponse;
import com.example.auth.infrastructure.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;
    private final RegisterUseCase registerUseCase;
    private final ValidateTokenUseCase validateTokenUseCase;

    public AuthController(LoginUseCase loginUseCase, RegisterUseCase registerUseCase, ValidateTokenUseCase validateTokenUseCase) {
        this.loginUseCase = loginUseCase;
        this.registerUseCase = registerUseCase;
        this.validateTokenUseCase = validateTokenUseCase;
    }

    @PostMapping("/register")
    public Mono<ResponseEntity<ApiResponse<RegisterResponse>>> register(@Valid @RequestBody RegisterRequest request) {
        return registerUseCase.execute(request.getUsername(), request.getPassword(), request.getRole())
                .map(user -> ResponseEntity.status(HttpStatus.CREATED)
                        .body(ApiResponse.success(new RegisterResponse(user.getId(), user.getUsername(),
                                user.getRoles().stream().findFirst().map(Enum::name).orElse("USER")))))
                .onErrorResume(IllegalArgumentException.class, e ->
                        Mono.just(ResponseEntity.status(HttpStatus.CONFLICT)
                                .body(ApiResponse.error(409, e.getMessage()))));
    }

    @PostMapping("/login")
    public Mono<ResponseEntity<ApiResponse<LoginResponse>>> login(@Valid @RequestBody LoginRequest request) {
        return loginUseCase.execute(request.getUsername(), request.getPassword())
                .map(token -> ResponseEntity.ok(
                        ApiResponse.success(new LoginResponse(token, request.getUsername()))))
                .onErrorResume(IllegalArgumentException.class, e ->
                        Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                .body(ApiResponse.error(401, e.getMessage()))));
    }

    @PostMapping("/validate")
    public Mono<ResponseEntity<ApiResponse<Map<String, Boolean>>>> validate(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader != null && authHeader.startsWith("Bearer ") ? authHeader.substring(7) : "";
        return validateTokenUseCase.execute(token)
                .map(valid -> ResponseEntity.ok(
                        ApiResponse.success(Map.of("valid", valid))))
                .onErrorReturn(ResponseEntity.ok(ApiResponse.success(Map.of("valid", false))));
    }
}
