package com.example.auth.domain.port;

import com.example.auth.domain.model.User;
import reactor.core.publisher.Mono;

public interface TokenPort {

    Mono<String> generateToken(User user);

    Mono<Boolean> validateToken(String token);
}
