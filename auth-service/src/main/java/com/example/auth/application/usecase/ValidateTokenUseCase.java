package com.example.auth.application.usecase;

import com.example.auth.domain.port.TokenPort;
import reactor.core.publisher.Mono;

public class ValidateTokenUseCase {

    private final TokenPort tokenPort;

    public ValidateTokenUseCase(TokenPort tokenPort) {
        this.tokenPort = tokenPort;
    }

    public Mono<Boolean> execute(String token) {
        return tokenPort.validateToken(token);
    }
}
